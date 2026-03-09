
package fastchunk.gpu;

import java.util.ArrayList;
import java.util.List;

public class RegionBatchRenderer {

    private final List<RegionMesh> regions = new ArrayList<>();

    public void submit(RegionMesh mesh){
        regions.add(mesh);
    }

    public void render(){

        if(regions.isEmpty()) return;

        begin();

        for(RegionMesh r : regions){
            r.draw();
        }

        end();
        regions.clear();
    }

    private void begin(){}
    private void end(){}
}
