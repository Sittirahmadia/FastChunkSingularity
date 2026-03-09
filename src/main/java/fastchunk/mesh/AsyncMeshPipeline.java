
package fastchunk.mesh;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class AsyncMeshPipeline {

    private final ExecutorService executor =
            Executors.newWorkStealingPool();

    public void submit(Runnable task){
        executor.submit(task);
    }
}
