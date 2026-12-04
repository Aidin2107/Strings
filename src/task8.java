import java.util.Scanner;

public class task8 {
    public static void main(String[] args) {
        Scanner Scan = new Scanner(System.in);
        String text = Scan.nextLine();
        int count=0;
        for(int i=0; i<text.length(); i++){
        if (Character.isDigit(text.charAt(i))) {
            count++;

        }
        }
        System.out.println(count);
    }
}