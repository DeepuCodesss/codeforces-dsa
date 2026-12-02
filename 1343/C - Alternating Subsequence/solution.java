import java.util.*;
 
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
 
        while (t-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[n];
 
            for (int i = 0; i < n; i++) a[i] = sc.nextInt();
 
            long ans = 0;
            int i = 0;
 
            while (i < n) {
                int max = a[i];
                boolean positive = a[i] > 0;
 
                while (i < n && (a[i] > 0) == positive) {
                    max = Math.max(max, a[i]);
                    i++;
                }
 
                ans += max;
            }
 
            System.out.println(ans);
        }
    }
}