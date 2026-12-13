package game;

import engine.core.Engine;
import engine.core.GameLogic;
import engine.core.Input;
import engine.graphics.Camera;
import engine.graphics.Mesh;
import engine.graphics.Primitives;
import engine.graphics.Texture;
import engine.scene.Scene;


import static org.lwjgl.glfw.GLFW.*;

public class Game implements GameLogic {
    private Engine engine;
    private GameMap gameMap;
    private Scene scene;


    private Mesh dirt, pickaxe, rocks, lamp;
    private Texture dirtTexture, pickaxeTexture, lampTexture, rocksTexture;

    private Player player;


    private float time;


    public void init(Engine engine) {
        this.engine = engine;
        this.gameMap = new GameMap(engine.getScene());

        this.scene = gameMap.getScene();
        this.player = new Player(engine, gameMap.getcollisionsManager());

        //entities;
        dirt = Primitives.cube();

        GameEntity pickaxe = new GameEntity("pickaxe", "assets/models/pickaxe.obj", "assets/textures/pickaxe.png");
        Music musicPlayer = new Music();

        musicPlayer.play("assets/sound/background.wav");
        pickaxe.getEntity().pos.set(0,0, -2);
        scene.add(pickaxe.getEntity());

    }

    public void input(Input input, float dt) {


        player.proccessMovement(input, dt);

        if (input.isDown(GLFW_KEY_ESCAPE)) engine.stop();
    }

    public void update(float dt) {
        time += dt;
    }

    public void cleanup() {

    }

}