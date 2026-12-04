import java.util.Scanner;
public class task6 {
    public static void main(String[] args) {
        Scanner Scan = new Scanner(System.in);
        String first = Scan.nextLine();
        if (first.length() >= 4) {
            for (int i = 0; i < 3; i++) {
                System.out.print(first.charAt(i)+ " ");

            }
            System.out.println();
            for (int i=first.length()-1; i>first.length()-3; i--){
                System.out.print(first.charAt(i)+ " ");
            }
        }
    }
}
