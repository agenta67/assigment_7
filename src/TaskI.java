import java.util.ArrayList;
import java.util.Scanner;
public class TaskI {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList<Integer> numbers = new ArrayList<>();
        while (true) {
            int a = in.nextInt();
            if (a == 0) {
                break;
            }
            if (a > 0) {
                numbers.add(a);
            }
        }
        for (int i = numbers.size() - 1; i >= 0; i--) {
            System.out.print(numbers.get(i) + " ");
        }
    }
}