import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class MainSimulation {

    public static void main(String[] args) {

        runSimulation("FCFS");
        runSimulation("Random");
        runSimulation("RoundRobin");
    }

    public static void runSimulation(String algorithm) {

        int N = 200000;
        int chunkSize = 40000;

        List<Gridlet> gridlets = new ArrayList<>();
        int id = 0;

        for (int i = 1; i <= N; i += chunkSize) {
            int end = Math.min(i + chunkSize - 1, N);
            gridlets.add(new Gridlet(id++, i, end));
        }

        List<Resource> resources = new ArrayList<>();
        resources.add(new Resource(1));
        resources.add(new Resource(2));
        resources.add(new Resource(3));

        long startSimulation = System.nanoTime();

        switch (algorithm) {
            case "FCFS":
                Scheduler.fcfs(gridlets, resources);
                break;
            case "Random":
                Scheduler.randomScheduling(gridlets, resources);
                break;
            case "RoundRobin":
                Scheduler.roundRobin(gridlets, resources);
                break;
        }

        long endSimulation = System.nanoTime();
        long makespan = (endSimulation - startSimulation) / 1_000_000;

        long totalWaitingTime = 0;
        List<Integer> allPrimes = new ArrayList<>();

        for (Resource r : resources) {
            for (Gridlet g : r.executedGridlets) {
                totalWaitingTime += g.waitingTime;
                allPrimes.addAll(g.primes);
            }
        }

        double avgWaitingTime =
                (double) totalWaitingTime / gridlets.size();

        // ============================
        // عرض النتائج في Console
        // ============================

        System.out.println("=======================================");
        System.out.println("Algorithm: " + algorithm);
        System.out.println("Makespan: " + makespan + " ms");
        System.out.println("Average Waiting Time: "
                + String.format("%.2f", avgWaitingTime) + " ms");
        System.out.println("Total Prime Numbers Found: "
                + allPrimes.size());
        System.out.println();

        for (Resource r : resources) {

            double utilization =
                    (double) r.totalExecutionTime / makespan * 100;

            System.out.println("Resource " + r.id + " :");
            System.out.println("   Execution Time = "
                    + r.totalExecutionTime + " ms");
            System.out.println("   Utilization    = "
                    + String.format("%.2f", utilization) + " %");
            System.out.println();
        }

        System.out.println("=======================================\n");

        // ============================
        // حفظ الأعداد الأولية في ملف
        // ============================

        try (FileWriter writer =
                     new FileWriter("prime_numbers_" + algorithm + ".txt")) {

            writer.write("Prime Numbers using " + algorithm + "\n");
            writer.write("Total: " + allPrimes.size() + "\n\n");

            for (Integer prime : allPrimes) {
                writer.write(prime + "\n");
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}