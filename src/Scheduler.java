import java.util.List;
import java.util.Random;

public class Scheduler {

    public static void roundRobin(List<Gridlet> gridlets, List<Resource> resources) {
        int i = 0;
        for (Gridlet g : gridlets) {
            Resource r = resources.get(i % resources.size());
            r.submitGridlet(g);
            i++;
        }
    }

    public static void fcfs(List<Gridlet> gridlets, List<Resource> resources) {
        Resource first = resources.get(0);
        for (Gridlet g : gridlets) {
            first.submitGridlet(g);
        }
    }

    public static void randomScheduling(List<Gridlet> gridlets, List<Resource> resources) {
        Random rand = new Random();
        for (Gridlet g : gridlets) {
            int index = rand.nextInt(resources.size());
            resources.get(index).submitGridlet(g);
        }
    }
}