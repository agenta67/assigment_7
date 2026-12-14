import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
public class TaskJ {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        ArrayList<String> words = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String w = in.next();
            if (w.length() >= 4) {
                words.add(w);
            }
        }
        Collections.sort(words);
        for (int i = 0; i < words.size(); i++) {
            System.out.print(words.get(i) + " ");
        }
    }
}