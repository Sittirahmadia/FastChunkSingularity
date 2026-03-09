
package fastchunk.ai;

import net.minecraft.util.math.Vec3d;
import java.util.ArrayDeque;

public class MovementPredictor {

    private final ArrayDeque<Vec3d> history = new ArrayDeque<>();

    public void record(Vec3d velocity){
        history.addLast(velocity);
        if(history.size() > 30) history.removeFirst();
    }

    public Vec3d predictDirection(){

        double x=0;
        double z=0;

        for(Vec3d v : history){
            x+=v.x;
            z+=v.z;
        }

        int size = history.size();
        if(size==0) return Vec3d.ZERO;

        return new Vec3d(x/size,0,z/size);
    }
}
