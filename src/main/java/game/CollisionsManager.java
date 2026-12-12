package game;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class CollisionsManager {

    private static final float EYE_HEIGHT = 1.5f;   // eye above feet
    private static final float BODY_HEIGHT = 1.8f;
    private static final float RADIUS = 0.3f;       // half the player's width
    private static final float EPS = 0.001f;        // float tolerance so standing on a surface is not "inside" it

    // cubes on the whole-number grid (floor, walls), centered on integers
    private final Set<Long> blocks = new HashSet<>();

    // everything else (models with hand-made hitboxes)
    private final List<Hitbox> boxes = new ArrayList<>();

    private static int cell(float v) {
        return Math.round(v);
    }

    private static long key(int x, int y, int z) {
        return ((long) (x & 0x1FFFFF) << 42) | ((long) (y & 0x1FFFFF) << 21) | (long) (z & 0x1FFFFF);
    }

    // ---- grid blocks ----

    public void occupy(float x, float y, float z) {
        blocks.add(key(cell(x), cell(y), cell(z)));
    }

    public void free(float x, float y, float z) {
        blocks.remove(key(cell(x), cell(y), cell(z)));
    }

    public boolean isSolid(float x, float y, float z) {
        return blocks.contains(key(cell(x), cell(y), cell(z)));
    }

    // ---- custom boxes ----

    public void addBox(Hitbox box) {
        if (box != null) boxes.add(box);
    }

    public void removeBox(Hitbox box) {
        boxes.remove(box);
    }

    // ---- the check ----

    /** x, y, z is the camera (eye) position. True if the whole body fits there. */
    public boolean canStandAt(float x, float y, float z) {
        Hitbox body = playerBox(x, y, z);
        return !hitsBlocks(body) && !hitsBoxes(body);
    }

    private Hitbox playerBox(float x, float y, float z) {
        float feet = y - EYE_HEIGHT;
        return new Hitbox(x - RADIUS, feet, z - RADIUS,
                x + RADIUS, feet + BODY_HEIGHT, z + RADIUS);
    }

    /** a cube at integer c covers c - 0.5 to c + 0.5, so find every cell the body overlaps */
    private boolean hitsBlocks(Hitbox b) {
        int x0 = (int) Math.floor(b.min.x + 0.5f + EPS);
        int x1 = (int) Math.ceil(b.max.x + 0.5f - EPS) - 1;
        int y0 = (int) Math.floor(b.min.y + 0.5f + EPS);
        int y1 = (int) Math.ceil(b.max.y + 0.5f - EPS) - 1;
        int z0 = (int) Math.floor(b.min.z + 0.5f + EPS);
        int z1 = (int) Math.ceil(b.max.z + 0.5f - EPS) - 1;

        for (int x = x0; x <= x1; x++) {
            for (int y = y0; y <= y1; y++) {
                for (int z = z0; z <= z1; z++) {
                    if (blocks.contains(key(x, y, z))) return true;
                }
            }
        }
        return false;
    }

    private boolean hitsBoxes(Hitbox body) {
        for (Hitbox b : boxes) {
            if (b.intersects(body)) return true;
        }
        return false;
    }
}