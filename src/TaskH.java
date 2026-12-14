import java.util.ArrayList;
import java.util.Scanner;
public class TaskH {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        ArrayList<Integer> numbers = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            int a = in.nextInt();
            numbers.add(a);
        }
        int min = numbers.get(0);
        for (int i = 1; i < n; i++) {
            if (numbers.get(i) < min) {
                min = numbers.get(i);
            }
        }
        int origMin = min / 2;
        for (int i = 0; i < n; i++) {
            System.out.print((numbers.get(i) - origMin) + " ");
        }
    }
}