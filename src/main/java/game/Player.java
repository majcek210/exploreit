package game;


import engine.core.Engine;
import engine.core.Input;
import engine.graphics.Camera;
import org.joml.Vector3f;

import static org.lwjgl.glfw.GLFW.*;

public class Player {

    private Camera cam;
    private CollisionsManager collisionsManager;

    private static final float SPEED = 4f;
    private static final float FLY_SPEED = 6f;

    //gravity
    private static final float GRAVITY = 25f;
    private static final float MAX_FALL = 40f;
    private float velY = 0f;

    private static final float MAX_Y = -250f;

    private final float DOUBLE_TAP_TIME = 0.3f;
    private final float MAX_STEP = 0.05f;


    private boolean onGround = false;
    private boolean flying = false;
    private boolean spaceWasDown = false;
    private float sinceLastTap = 999f;
    private static final float JUMP_SPEED = 8f;




    public Player(Engine engine, CollisionsManager collisionsManager) {
        //players spawns on 0, 2, 0 by normal and is ~ 2 blocks big
        this.cam = engine.getScene().getCamera();
        this.collisionsManager = collisionsManager;

        this.cam.position.y = 2;

    }

    public void proccessMovement(Input input, float dt) {

        dt = Math.min(dt, 0.05f); // for lag

        boolean spaceDown = input.isDown(GLFW_KEY_SPACE);
        boolean spacePressed = spaceDown && !spaceWasDown;

        spaceWasDown = spaceDown;
        sinceLastTap += dt;

        if (spacePressed) {
            if (sinceLastTap < DOUBLE_TAP_TIME) {
                flying = !flying;
                velY = 0f;
                sinceLastTap = 999f;
            } else {
                sinceLastTap = 0f;
                if (!flying && onGround) velY = JUMP_SPEED;
            }
        }


        float step = SPEED * dt;
        float forward = 0, right = 0;


        if (input.isDown(GLFW_KEY_W)) forward += step;
        if (input.isDown(GLFW_KEY_S)) forward -= step;
        if (input.isDown(GLFW_KEY_D)) right += step;
        if (input.isDown(GLFW_KEY_A)) right -= step;

        float sin = (float) Math.sin(cam.yaw);
        float cos = (float) Math.cos(cam.yaw);
        float dx = forward * sin + right * cos;
        float dz = -forward * cos + right * sin;

        Vector3f p = cam.position;

       if (canStandAt(p.x + dx, p.y, p.z)) p.x += dx;
       if (canStandAt(p.x, p.y, p.z + dz)) p.z += dz;

        float dy;
        if (flying) {
            float v = 0f;
            if (spaceDown) v+= FLY_SPEED;
            if (input.isDown(GLFW_KEY_LEFT_SHIFT)) {
                v -= FLY_SPEED;
            }
            dy = v * dt;
        } else {
            velY -= GRAVITY * dt;
            if (velY < -MAX_FALL) {
                velY = - MAX_FALL;
            }
            dy = velY * dt;
        }

        moveY(dy);
        cam.rotate(input.mouseDX() * 0.002f, input.mouseDY() * 0.002f);
    }

    private void moveY(float dy) {
        Vector3f p = cam.position;
        int slices = Math.max(1, (int) Math.ceil(Math.abs(dy) / MAX_STEP));
        float s = dy / slices;

        for (int i = 0; i < slices; i++) {
            if (canStandAt(p.x, p.y + s, p.z)) {
                p.y += s;
                if (p.y < MAX_Y) {
                    p.x = 0;
                    p.z = 0;
                    p.y = 10;

                }
            } else {
                if (s < 0) onGround = true;
                velY = 0f;
                return;
            }
        }
        onGround = false;
    }

    private boolean canStandAt(float x, float y, float z) {
        return collisionsManager.canStandAt(x,y,z);
    }


}
