package demo.session2;

import java.util.Scanner;

public class DaySo23 {
    private static final long MOD = 1000000007;

    private static long calculatePowerModulo(long base, long exp) {
        long res = 1;
        base = base % MOD;
        while(exp > 0) {
            if(exp % 2 != 0) {
                res = (res * base) % MOD;
            }
            base = (base * base) % MOD;
            exp /= 2;
        }
        return res;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long a = sc.nextLong(), b = sc.nextLong();
        System.out.println(calculatePowerModulo(a, b));
        sc.close();
    }
}
