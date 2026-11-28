import java.util.Scanner;
 
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
 
        int n = sc.nextInt();
        int[] a = new int[n];
 
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
 
        int left = 0;
        int right = n - 1;
        int sereja = 0;
        int dima = 0;
        int turn = 0;
 
        while (left <= right) {
            int picked;
 
            if (a[left] > a[right]) {
                picked = a[left++];
            } else {
                picked = a[right--];
            }
 
            if (turn % 2 == 0) {
                sereja += picked;
            } else {
                dima += picked;
            }
 
            turn++;
        }
 
        System.out.println(sereja + " " + dima);
    }
}