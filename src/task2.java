import java.util.Scanner;
public class task2 {
    public static void main(String[] args) {
        Scanner Scan = new Scanner(System.in);
        System.out.println("your username");
        String check = Scan.nextLine(); {
            if (check.length() < 5|| check.contains( " ")) {
                System.out.println("Incorrect");
            }
            System.out.println("Hello"+check);
        }
    }
}
