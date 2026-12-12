
package game;

import java.util.ArrayList;
import java.util.List;
import org.joml.Vector3f;

public class CollisionsManager {

    private final List<Vector3f> positions = new ArrayList<>();

    public void occupy(float x, float y, float z) {
        positions.add(new Vector3f(x,y,z));
    }

    public void free(float x, float y, float z) {
        positions.remove(new Vector3f(x, y, z));
    }

    public boolean canColide(float x, float y, float z) {
        return positions.contains(new Vector3f(x, z , y));
    }


}
