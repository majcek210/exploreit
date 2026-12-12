package game;

import org.joml.Vector3f;

public class Hitbox {
    public final Vector3f min = new Vector3f();
    public final Vector3f max = new Vector3f();

    public Hitbox(float minX, float minY, float minZ, float maxX, float maxY, float maxZ) {
        min.set(minX, minY, minZ);
        max.set(maxX, maxY, maxZ);

    }

    public boolean intersects(Hitbox o) {
        return min.x < o.max.x && max.x > o.min.x
                && min.y < o.max.y && max.y > o.min.y
                && min.z < o.max.z && max.z > o.min.z;
    }

    public Hitbox toWorld(Vector3f pos, float scale) {
        return new Hitbox(pos.x + min.x * scale, pos.y + min.y * scale, pos.z + min.z * scale,
                pos.x + max.x * scale, pos.y + max.y * scale, pos.z + max.z * scale);
    }

}
