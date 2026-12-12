package game;

import engine.graphics.Mesh;
import engine.graphics.Texture;
import engine.io.ObjLoader;
import engine.scene.Entity;

public class GameEntity {
    private final String name;

    private final String meshPath;
    private final String texturePath;

    private final Mesh mesh;
    private final Texture texture;
    private final Entity entity;

    private Hitbox localHitbox;


    public GameEntity (String name, String meshPath, String texturePath) {
        this.name = name;
        this.meshPath = meshPath;
        this.texturePath = texturePath;

        this.mesh = ObjLoader.load(meshPath);
        this.texture = new Texture(texturePath);

        this.entity = new Entity(mesh, texture);
    }

    public String getName() { return name; }

    public String getMeshPath() { return meshPath; }
    public String getTexturePath() { return texturePath; }

    public Texture getTexture() { return texture; }
    public Mesh getMesh() { return mesh; }
    public Entity getEntity() { return entity; }

    public void setHitbox(float minX, float minY, float minZ, float maxX, float maxY, float maxZ) {
        localHitbox = new Hitbox(minX, minY, minZ, maxX, maxY, maxZ);
    }

    public Hitbox getWorldHitbox() {
        if (localHitbox == null) return null;
        return localHitbox.toWorld(entity.pos, entity.scale);
    }


}
