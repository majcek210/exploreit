package game;


import engine.core.Engine;
import engine.core.Input;
import engine.graphics.Camera;
import org.joml.Vector3f;

import static org.lwjgl.glfw.GLFW.*;

public class Player {

    private Camera cam;
    private CollisionsManager collisionsManager;

    private float posX;
    private float posY;
    private float posZ;

    private static final float SPEED = 4f;


    public Player(Engine engine, CollisionsManager collisionsManager) {
        //players spawns on 0, 2, 0 by normal and is ~ 2 blocks big
        this.cam = engine.getScene().getCamera();
        this.collisionsManager = collisionsManager;

        posX = cam.position.x;
        posY = 2;
        posZ = cam.position.z;

        this.cam.position.y = 2;

    }

    public void proccessMovement(Input input, float dt) {
        float step = SPEED * dt;
        float forward = 0, right = 0, up = 0;
        if (input.isDown(GLFW_KEY_W)) forward += step;
        if (input.isDown(GLFW_KEY_S)) forward -= step;
        if (input.isDown(GLFW_KEY_D)) right += step;
        if (input.isDown(GLFW_KEY_A)) right -= step;
        if (input.isDown(GLFW_KEY_SPACE)) up += step;
        if (input.isDown(GLFW_KEY_LEFT_SHIFT)) up -= step;

        // same math as Camera.move, but only computes the offset
        float sin = (float) Math.sin(cam.yaw);
        float cos = (float) Math.cos(cam.yaw);
        float dx = forward * sin + right * cos;
        float dz = -forward * cos + right * sin;
        float dy = up;


        Vector3f p = cam.position;
        if (canStandAt(p.x + dx, p.y, p.z)) p.x += dx;
        if (canStandAt(p.x, p.y + dy, p.z)) p.y += dy;
        if (canStandAt(p.x, p.y, p.z + dz)) p.z += dz;

        cam.rotate(input.mouseDX() * 0.002f, input.mouseDY() * 0.002f);
    }

    private boolean canStandAt(float x, float y, float z) {
        return collisionsManager.canCollide(x,y,z);
    }


}
