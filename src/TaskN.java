import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
public class TaskN {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        ArrayList<String> words = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String w = in.next();
            words.add(w);
        }
        Collections.sort(words);
        for (int i = 0; i < n; i++) {
            System.out.println(words.get(i));
        }
    }
}