package demo.session2;

import java.util.Scanner;

public class LyThuyetDongDu {
    // private static final long MAX = 1000000007;
    private static long calculatePowerModulo(long base, long expo, int modulus) {
        long res = 1;
        base %= modulus;
        while(expo > 0) {
            if(expo % 2 != 0) {
                res = (res * base) % modulus;
            }
            base = (base * base) % modulus;

            expo /= 2;
        }
        return res;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong(), m = sc.nextLong();
        int k = sc.nextInt();
        int modulus = 1;
        for(int i = 1; i <= k; i++) {
            modulus *= 10;
        }
        System.out.println(calculatePowerModulo(n, m, modulus));
        sc.close();
    }
}
