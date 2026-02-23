import java.util.ArrayList;
import java.util.List;

public class Resource {

    int id;
    List<Gridlet> executedGridlets = new ArrayList<>();
    long totalExecutionTime = 0;

    public Resource(int id) {
        this.id = id;
    }

    public void submitGridlet(Gridlet g) {

        g.waitingTime = totalExecutionTime;

        g.execute();

        executedGridlets.add(g);
        totalExecutionTime += g.executionTime;
    }
}