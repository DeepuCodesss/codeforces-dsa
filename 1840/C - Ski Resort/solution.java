import java.util.Scanner;
 
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
 
        while (t-- > 0) {
            int n = sc.nextInt();
            int k = sc.nextInt();
            int q = sc.nextInt();
 
            long ans = 0;
            int len = 0;
 
            for (int i = 0; i < n; i++) {
                int x = sc.nextInt();
 
                if (x <= q) {
                    len++;
                } else {
                    if (len >= k) {
                        long count = len - k + 1;
                        ans += count * (count + 1) / 2;
                    }
 
                    len = 0;
                }
            }
 
            if (len >= k) {
                long count = len - k + 1;
                ans += count * (count + 1) / 2;
            }
 
            System.out.println(ans);
        }
    }
}