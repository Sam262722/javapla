import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String username = sc.next();

        boolean[] seen = new boolean[26];
        int count = 0;

        for (char c : username.toCharArray()) {
            int index = c - 'a';

            if (!seen[index]) {
                seen[index] = true;
                count++;
            }
        }

        if (count % 2 == 0) {
            System.out.println("CHAT WITH HER!");
        } else {
            System.out.println("IGNORE HIM!");
        }

        sc.close();
    }
}