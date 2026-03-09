
package fastchunk.stream;

import net.minecraft.util.math.Vec3d;

public class PriorityCalculator {

    public int calculate(int cx,int cz,int px,int pz,Vec3d vel){

        int dx = cx - px;
        int dz = cz - pz;

        double distance = Math.sqrt(dx*dx + dz*dz);
        double direction = dx*vel.x + dz*vel.z;

        return (int)(2000 - distance*12 + direction*80);
    }
}
