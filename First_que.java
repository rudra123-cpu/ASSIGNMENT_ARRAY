import java.util.Scanner;

public class First_que {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] names = new String[5];

        // Read 5 names
        System.out.println("Enter 5 names:");

        for (int i = 0; i < 5; i++) {
            names[i] = sc.nextLine();
        }

        // Display all names
        System.out.println("\nThe names are:");

        for (int i = 0; i < 5; i++) {
            System.out.println(names[i]);
        }

        sc.close();
    }
}
