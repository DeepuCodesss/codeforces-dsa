import java.util.Scanner;
 
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder out = new StringBuilder();
 
        while (t-- > 0) {
            int n = sc.nextInt();
            int current = n;
            StringBuilder operations = new StringBuilder();
 
            for (int i = n - 1; i >= 1; i--) {
                operations.append(current).append(" ").append(i).append('
');
                current = (current + i + 1) / 2;
            }
 
            out.append(current).append('
');
            out.append(operations);
        }
 
        System.out.print(out);
    }
}