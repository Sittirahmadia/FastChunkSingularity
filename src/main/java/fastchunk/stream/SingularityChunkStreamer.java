
package fastchunk.stream;

import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.Vec3d;

public class SingularityChunkStreamer {

    private final PriorityCalculator calculator =
            new PriorityCalculator();

    public void update(){

        MinecraftClient client = MinecraftClient.getInstance();
        if(client.player == null) return;

        Vec3d velocity = client.player.getVelocity();

        int px = client.player.getBlockX() >> 4;
        int pz = client.player.getBlockZ() >> 4;

        for(int dx=-24; dx<=24; dx++){
            for(int dz=-24; dz<=24; dz++){

                int cx = px + dx;
                int cz = pz + dz;

                int priority =
                        calculator.calculate(cx,cz,px,pz,velocity);

                queueChunk(cx,cz,priority);
            }
        }
    }

    private void queueChunk(int x,int z,int priority){
        // streaming queue placeholder
    }
}
