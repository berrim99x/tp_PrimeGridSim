import java.util.List;

public class Gridlet {

    int id;
    int start;
    int end;

    long executionTime;
    long waitingTime;

    List<Integer> primes;

    public Gridlet(int id, int start, int end) {
        this.id = id;
        this.start = start;
        this.end = end;
    }

    public void execute() {

        long begin = System.nanoTime();

        primes = PrimeCalculator.getPrimes(start, end);

        long finish = System.nanoTime();

        executionTime = (finish - begin) / 1_000_000;
    }
}