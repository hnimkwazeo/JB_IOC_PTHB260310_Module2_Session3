package demo.session2;

import java.util.Scanner;

public class Hoclaptrinhjava {
    private static long[] fibo = new long[93];

    private static void generate() {
        fibo[0] = 0;
        fibo[1] = 1;
        for(int i = 2; i < 93; i++) {
            fibo[i] = fibo[i - 1] + fibo[i - 2];
        }
    }

    private static boolean isFibonacci(long n) {
        for(long value : fibo) {
            if(value == n) {
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        generate();
        int t = sc.nextInt();
        while(t-- > 0) {
            long n = sc.nextLong();
            if(isFibonacci(n)) System.out.println("YES");
            else System.out.println("NO");
        }
        sc.close();
    }
    
}
