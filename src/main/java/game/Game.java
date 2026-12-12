package game;

import engine.core.Engine;
import engine.core.GameLogic;
import engine.core.Input;
import engine.graphics.Camera;
import engine.graphics.Mesh;
import engine.graphics.Primitives;
import engine.graphics.Texture;
import engine.io.ObjLoader;
import engine.scene.Entity;
import engine.scene.Scene;

import java.util.ArrayList;
import java.util.List;

import static org.lwjgl.glfw.GLFW.*;

public class Game implements GameLogic {
    private Engine engine;
    private Scene scene;

    private Mesh dirt, pickaxe, rocks, lamp;
    private Texture dirtTexture, pickaxeTexture, lampTexture, rocksTexture;


    private float time;


    public void init(Engine engine) {
        this.engine = engine;
        this.scene = engine.getScene();

        //entities;
        dirt = Primitives.cube();

        pickaxe = ObjLoader.load("assets/models/pickaxe.obj");
        pickaxeTexture = new Texture("assets/textures/pickaxe.png");
        pickaxeEntity = new Entity(pickaxe, pickaxeTexture);



    }

    public void input(Input input, float dt) {
        Camera camera = scene.getCamera();

        float speed = 4f * dt;
        float forward = 0, right = 0, up = 0;
        if (input.isDown(GLFW_KEY_W)) forward += speed;
        if (input.isDown(GLFW_KEY_S)) forward -= speed;
        if (input.isDown(GLFW_KEY_D)) right += speed;
        if (input.isDown(GLFW_KEY_A)) right -= speed;
        if (input.isDown(GLFW_KEY_SPACE)) up += speed;
        if (input.isDown(GLFW_KEY_LEFT_SHIFT)) up -= speed;
        camera.move(forward, right, up);
        camera.rotate(input.mouseDX() * 0.002f, input.mouseDY() * 0.002f);

        if (input.isDown(GLFW_KEY_ESCAPE)) engine.stop();
    }

    public void update(float dt) {
        time += dt;
    }

    public void cleanup() {

    }

}