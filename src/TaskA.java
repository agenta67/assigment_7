import java.util.ArrayList;
import java.util.Scanner;
public class TaskA {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) {
            return;
        }
        int n = scanner.nextInt();
        ArrayList<Integer> numbers = new ArrayList<>();
        for (int i = 0; i < n && scanner.hasNextInt(); i++) {
            numbers.add(scanner.nextInt());
        }
        for (int i = 0; i < numbers.size(); i++) {
            if (numbers.get(i) < 0) {
                numbers.set(i, 0);
            }
        }
        StringBuilder output = new StringBuilder();
        for (int i = 0; i < numbers.size(); i++) {
            if (i > 0) {
                output.append(' ');
            }
            output.append(numbers.get(i));
        }
        System.out.println(output.toString());
        scanner.close();
    }
}
