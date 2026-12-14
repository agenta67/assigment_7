import java.util.ArrayList;
import java.util.Scanner;
public class TaskF {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        ArrayList<Integer> numbers = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            int a = in.nextInt();
            numbers.add(a);
        }
        for (int i = n - 1; i >= 0; i--) {
            System.out.print(numbers.get(i) + " ");
        }
    }
}