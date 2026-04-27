package demo.session2;

import java.util.Scanner;
public class HamVoid {
    private static final int MAX = 10000001;

    public static boolean[] isPrime = new boolean[MAX];

    public static void sieve() {
        for(int i = 0; i < MAX; i++) {
            isPrime[i] = true;
        }
        isPrime[0] = isPrime[1] = false;
        for(int i = 2; i * i < MAX; i++) {
            if(isPrime[i] == true) {
                for(int j = i * i; j < MAX; j += i) {
                    isPrime[j] = false;
                }
            }
        }
    }

    public static boolean isLastDigitMax(int n) {
        int digit = n % 10;
        n /= 10;
        while(n > 0) {
            if(digit >= n % 10) {
                n /= 10;
            }
            else return false;
        }
        return true;
    }
    
    public static void main(String[] args) {
        sieve();
        Scanner sc = new Scanner(System.in);
        int b = sc.nextInt();
        int count = 0;
        for(int i = 2; i <= b; i++) {
            if(isLastDigitMax(i) && isPrime[i]) {
                 System.out.print(i + " ");
                 count++;

            }
        }
        System.out.println("\n" + count);
        sc.close();
    }
}
