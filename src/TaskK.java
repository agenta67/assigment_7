import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
public class TaskK {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList<Integer> numbers = new ArrayList<>();
        while (in.hasNextInt()) {
            int a = in.nextInt();
            numbers.add(a);
        }
        Collections.sort(numbers);
        for (int i = 0; i < numbers.size(); i++) {
            System.out.print(numbers.get(i) + " ");
        }
    }
}