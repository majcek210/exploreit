package game;

import engine.core.Engine;
import engine.graphics.Mesh;
import engine.graphics.Texture;
import engine.scene.Entity;
import engine.scene.Scene;
import engine.graphics.Primitives;

public class GameMap {
    private Mesh cube;
    private Texture dirtTexture;
    private Scene scene;



    public GameMap(Scene sceneArg) {
        this.scene = sceneArg;

        this.cube = Primitives.cube();
        this.dirtTexture = new Texture("assets/textures/rocks.png");

        //floor
        for (int x = 0; x < 10; x++) {
            for (int z = 0; z < 10; z++) {
                Entity dirtBlock = new Entity(cube, dirtTexture);
                dirtBlock.pos.set(x, 0,z);
                scene.add(dirtBlock);
            }
        }
    }

    public Scene getScene() {
        return scene;
    }
}
