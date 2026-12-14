import java.util.Scanner;
public class TaskC {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a = sc.nextLine().toLowerCase();
        int b = 0;
        for (int i = 0; i < a.length(); i++) {
            char c = a.charAt(i);
            if (c >= 'a' && c <= 'z') {
                if (c == 'a' || c == 'o' || c == 'u' || c == 'e' || c == 'i') {
                    b++;
                }
            }
        }
        System.out.println("Vowels = " + b);
    }
}