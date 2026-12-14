import java.util.ArrayList;
import java.util.Scanner;
public class TaskG {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        ArrayList<Integer> numbers = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            int a = in.nextInt();
            numbers.add(a);
        }
        ArrayList<Integer> unique = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (!unique.contains(numbers.get(i))) {
                unique.add(numbers.get(i));
            }
        }
        for (int i = 0; i < unique.size(); i++) {
            System.out.print(unique.get(i) + " ");
        }
    }
}