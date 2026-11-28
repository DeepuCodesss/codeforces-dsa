import java.util.Scanner;
 
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
 
        while (t-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[n];
 
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }
 
            int valleys = 0;
            int i = 0;
 
            while (i < n) {
                int j = i;
 
                while (j + 1 < n && a[j + 1] == a[i]) {
                    j++;
                }
 
                boolean left = i == 0 || a[i - 1] > a[i];
                boolean right = j == n - 1 || a[j] < a[j + 1];
 
                if (left && right) {
                    valleys++;
                }
 
                i = j + 1;
            }
 
            System.out.println(valleys == 1 ? "YES" : "NO");
        }
    }
}