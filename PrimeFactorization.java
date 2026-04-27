package demo.session2;

import java.util.Scanner;

public class PrimeFactorization {
    public static long primeFactorization(long n) {
        long count = 0;
        for(long i = 2; i * i <= n; i++) {
            if(n % i == 0) {
                count++;
                while (n % i == 0) {
                    n /= i;
                }
            }
        }
        if(n != 1) count++;
        return count;
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();
        System.out.println(primeFactorization(n));
        sc.close();
    }
}
