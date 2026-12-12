package game;

import java.util.HashSet;
import java.util.Set;

public class CollisionsManager {

    private static final float EYE_HEIGHT = 1.5f;   // eye above feet
    private static final float BODY_HEIGHT = 1.8f;
    private static final float RADIUS = 0.3f;       // half the player's width

    private final Set<Long> blocks = new HashSet<>();

    // blocks are centered on whole numbers; use Math.floor if your cubes start at the integer
    private static int cell(float v) {
        return Math.round(v);
    }

    private static long key(int x, int y, int z) {
        return ((long) (x & 0x1FFFFF) << 42) | ((long) (y & 0x1FFFFF) << 21) | (long) (z & 0x1FFFFF);
    }

    public void occupy(float x, float y, float z) {
        blocks.add(key(cell(x), cell(y), cell(z)));
    }

    public void free(float x, float y, float z) {
        blocks.remove(key(cell(x), cell(y), cell(z)));
    }

    public boolean isSolid(float x, float y, float z) {
        return blocks.contains(key(cell(x), cell(y), cell(z)));
    }

    /** x, y, z is the camera (eye) position. True if the whole body fits there. */
    public boolean canCollide(float x, float y, float z) {
        float feet = y - EYE_HEIGHT;
        float[] heights = { feet + 0.05f, feet + BODY_HEIGHT / 2, feet + BODY_HEIGHT - 0.05f };
        for (float h : heights) {
            for (int sx = -1; sx <= 1; sx += 2) {
                for (int sz = -1; sz <= 1; sz += 2) {
                    if (isSolid(x + sx * RADIUS, h, z + sz * RADIUS)) return false;
                }
            }
        }
        return true;
    }
}