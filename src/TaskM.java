import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
public class TaskM {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        ArrayList<Integer> numbers = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            int a = in.nextInt();
            numbers.add(a);
        }
        Collections.sort(numbers);
        ArrayList<Integer> res = new ArrayList<>(numbers);
        int left = 0;
        int right = n - 1;
        for (int i = 0; i < n; i++) {
            if (i % 2 == 0) {
                res.set(left++, numbers.get(i));
            } else {
                res.set(right--, numbers.get(i));
            }
        }
        for (int i = 0; i < n; i++) {
            System.out.print(res.get(i) + " ");
        }
    }
}