package demo.session2;

import java.util.Scanner;

public class Fibonacci {
    private static final int MAX = 1000001;

    private static long[] fibo = new long[93];

    private static boolean[] isPrime = new boolean[MAX];

    private static void sieve() {
        for(int i = 0; i < MAX; i++) {
            isPrime[i] = true;
        }
        isPrime[0] = isPrime[1] = false;
        for(int i = 2; i * i < MAX; i++) {
            if(isPrime[i]) {
                for(int j = i * i; j < MAX; j += i) {
                    isPrime[j] = false;
                }
            }
        }
    }

    private static void generate() {
        fibo[0] = 1;
        fibo[1] = 1;
        for(int i = 2; i < 93; i++) {
            fibo[i] = fibo[i - 1] + fibo[i - 2];
        }
    }

    private static int isSumDigit(int n) {
        int sum = 0;
        while(n > 0) {
            sum += n % 10;
            n /= 10;
        }
        return sum;
    }

    private static boolean isFibonacci(int n) {
        for(long value : fibo) {
            if (value == n) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sieve();
        generate();
        int a = sc.nextInt();
        for(int i = 1; i < a; i++) {
            if(isPrime[i] && isFibonacci(isSumDigit(i))) {
                System.out.print(i + " ");
            }
        }
        sc.close();
    }
}
