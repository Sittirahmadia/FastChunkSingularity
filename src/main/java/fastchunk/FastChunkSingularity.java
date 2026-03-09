
package fastchunk;

import net.fabricmc.api.ClientModInitializer;
import fastchunk.ai.MovementPredictor;
import fastchunk.stream.SingularityChunkStreamer;
import fastchunk.mesh.AsyncMeshPipeline;
import fastchunk.gpu.RegionBatchRenderer;

public class FastChunkSingularity implements ClientModInitializer {

    public static MovementPredictor predictor;
    public static SingularityChunkStreamer streamer;
    public static AsyncMeshPipeline meshPipeline;
    public static RegionBatchRenderer renderer;

    @Override
    public void onInitializeClient() {

        predictor = new MovementPredictor();
        streamer = new SingularityChunkStreamer();
        meshPipeline = new AsyncMeshPipeline();
        renderer = new RegionBatchRenderer();

        System.out.println("FastChunk V14 Singularity Engine Loaded");
    }
}
