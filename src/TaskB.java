import java.util.ArrayList;
import java.util.Scanner;
public class TaskB {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) {
            return;
        }
        int n = scanner.nextInt();
        ArrayList<String> words = new ArrayList<>();
        for (int i = 0; i < n && scanner.hasNext(); i++) {
            words.add(scanner.next());
        }
        int count = 0;
        for (String word : words) {
            if (!word.isEmpty() && word.charAt(0) == 'A') {
                count++;
            }
        }
        System.out.println(count);
        scanner.close();
    }
}