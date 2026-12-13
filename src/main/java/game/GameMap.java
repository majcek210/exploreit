package game;

import engine.graphics.Mesh;
import engine.graphics.Texture;
import engine.scene.Entity;
import engine.scene.Scene;
import engine.graphics.Primitives;
import engine.io.ObjLoader;

public class GameMap {
    private Mesh cube;
    private Texture dirtTexture;
    private Texture stoneTexture;
    private Scene scene;
    private CollisionsManager collisionsManager;



    public GameMap(Scene sceneArg) {
        this.scene = sceneArg;

        this.cube = Primitives.cube();
        this.dirtTexture = new Texture("assets/textures/dirt.png");
        this.stoneTexture = new Texture("assets/textures/stone.png");
        this.collisionsManager = new CollisionsManager();

        //floor

            //dirt layer
        for (int x = -5; x < 5; x++) {
            for (int z = -5; z < 5; z++) {
                Entity dirtBlock = new Entity(cube, dirtTexture);
                dirtBlock.pos.set(x, 0,z);
                collisionsManager.occupy(x,0,z);
                scene.add(dirtBlock);
            }
        }

            //stone layer
        for (int x = -8; x < 8; x++) {
            for (int z = -8; z < 8; z++) {
                Entity dirtBlock = new Entity(cube, stoneTexture);
                dirtBlock.pos.set(x, -1,z);
                collisionsManager.occupy(x,-1,z);
                scene.add(dirtBlock);
            }
        }

        // lamps
        Mesh lampModel = ObjLoader.load("assets/models/lamp.obj");
        Texture lampTexture = new Texture("assets/textures/lamp.png");

        Entity lamp1 = new Entity(lampModel, lampTexture);

        lamp1.pos.set(2, 1,2);


        scene.add(lamp1);

    }

    public Scene getScene() {
        return scene;
    }

    public CollisionsManager getcollisionsManager() {
        return collisionsManager;
    }
}
