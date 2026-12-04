import java.util.Scanner;

public class task9 {
    public static void main(String[] args) {
        Scanner Scan = new Scanner(System.in);
        String text= Scan.nextLine();
        for(int i=text.length()-1;i>=0;i--){
            System.out.print(text.charAt(i));
        }

    }
}
