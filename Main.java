import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static List<Integer> getPrimes(int n) {
        List<Integer> primes = new ArrayList<>();

        if (n < 2) return primes;

        boolean[] sieve = new boolean[n + 1];
        for (int i = 2; i <= n; i++) {
            sieve[i] = true;
        }

        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (sieve[i]) {
                for (int j = i * i; j <= n; j += i) {
                    sieve[j] = false;
                }
            }
        }

        for (int i = 2; i <= n; i++) {
            if (sieve[i]) primes.add(i);
        }

        return primes;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = scanner.nextInt();

        List<Integer> primes = getPrimes(n);

        if (primes.isEmpty()) {
            System.out.println("No prime numbers found between 1 and " + n);
        } else {
            System.out.println("Prime numbers between 1 and " + n + ":");
            System.out.println(primes);
            System.out.println("Total count: " + primes.size());
        }

        scanner.close();
    }
}
