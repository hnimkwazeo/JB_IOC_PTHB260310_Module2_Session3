package demo.session2;

import java.util.Scanner;

public class ArrayBasic {
    private static void nhap(int a[], int n, Scanner sc) {
        for(int i = 0; i < n; i++) {
            int x = sc.nextInt();
            a[i] = x;

        }
    }

    private static void in(int a[], int n) {
        for(int i = 0; i < n; i++) {
            System.out.print(a[i] + " ");
        }
    }

    private static void thayDoi(int a[], int n) {
        for(int i = 0; i < n; i++) {
            a[i] *= 2;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int a[] = new int[1000];
        nhap(a, n, sc);
        thayDoi(a, n);
        in(a, n);
        sc.close();
    }
}
