import java.util.ArrayList;
import java.util.Scanner;
public class TaskE {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        ArrayList<Integer> numbers = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            int a = in.nextInt();
            numbers.add(a);
        }
        int last = numbers.get(n - 1);
        for (int i = n - 1; i > 0; i--) {
            numbers.set(i, numbers.get(i - 1));
        }
        numbers.set(0, last);
        for (int i = 0; i < n; i++) {
            System.out.print(numbers.get(i) + " ");
        }
    }
}