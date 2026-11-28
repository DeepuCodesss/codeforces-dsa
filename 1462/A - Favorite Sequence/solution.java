import java.util.Scanner;
 
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder out = new StringBuilder();
 
        while (t-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[n];
 
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }
 
            int l = 0;
            int r = n - 1;
 
            while (l <= r) {
                out.append(a[l++]).append(" ");
 
                if (l <= r) {
                    out.append(a[r--]).append(" ");
                }
            }
 
            out.append('
');
        }
 
        System.out.print(out);
    }
}