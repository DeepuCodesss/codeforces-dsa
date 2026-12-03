import java.util.*;
 
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
 
        int n = sc.nextInt();
        int[] a = new int[n];
 
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
 
        int l = 0, r = n - 1;
        long left = a[l];
        long right = a[r];
        long ans = 0;
 
        while (l < r) {
            if (left < right) {
                left += a[++l];
            } else if (left > right) {
                right += a[--r];
            } else {
                ans = left;
                l++;
                r--;
 
                if (l < r) {
                    left += a[l];
                    right += a[r];
                }
            }
        }
 
        System.out.println(ans);
    }
}