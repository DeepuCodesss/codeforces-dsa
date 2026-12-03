import java.util.*;
 
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
 
        while (t-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[n];
            int[] b = new int[n];
            int[] d = new int[n];
 
            for (int i = 0; i < n; i++) a[i] = sc.nextInt();
            for (int i = 0; i < n; i++) b[i] = sc.nextInt();
 
            for (int i = 0; i < n; i++) {
                d[i] = b[i] - a[i];
            }
 
            Arrays.sort(d);
 
            int l = 0, r = n - 1;
            int ans = 0;
 
            while (l < r) {
                if (d[l] + d[r] >= 0) {
                    ans++;
                    l++;
                    r--;
                } else {
                    l++;
                }
            }
 
            System.out.println(ans);
        }
    }
}