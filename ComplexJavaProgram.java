import java.util.*;
import java.util.concurrent.*;
import java.util.stream.*;

class PrimeFinder implements Callable<List<Integer>> {
  private final int start, end;

  public PrimeFinder(int start, int end) {
    this.start = start;
    this.end = end;
  }

  @Override
  public List<Integer> call() {
    List<Integer> primes = new ArrayList<>();
    for (int i = start; i <= end; i++) {
      if (isPrime(i)) primes.add(i);
    }
    return primes;
  }

  private boolean isPrime(int n) {
    if (n < 2) return false;
    for (int i = 2; i <= Math.sqrt(n); i++)
      if (n % i == 0) return false;
    return true;
  }
}

public class ComplexJavaProgram {
  public static void main(String[] args) throws Exception {
    int range = 10000;
    int threads = 4;
    ExecutorService executor = Executors.newFixedThreadPool(threads);
    List<Future<List<Integer>>> futures = new ArrayList<>();

    int chunk = range / threads;
    for (int i = 0; i < threads; i++) {
      int start = i * chunk + 1;
      int end = (i == threads - 1) ? range : (i + 1) * chunk;
      futures.add(executor.submit(new PrimeFinder(start, end)));
    }

    Set<Integer> allPrimes = new TreeSet<>();
    for (Future<List<Integer>> future : futures) {
      allPrimes.addAll(future.get());
    }
    executor.shutdown();

    System.out.println("Total primes found: " + allPrimes.size());
    System.out.println("First 10 primes: " + allPrimes.stream().limit(10).collect(Collectors.toList()));
    System.out.println("Last 10 primes: " + allPrimes.stream().skip(allPrimes.size() - 10).collect(Collectors.toList()));
  }
}