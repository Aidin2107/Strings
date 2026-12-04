import java.util.Scanner;

public class task10 {
    public static void main(String[] args) {
        Scanner Scan = new Scanner(System.in);
        String text= Scan.nextLine();
        text = text.toLowerCase();
        String reverse= "";
        for(int i=text.length()-1;i>=0;i--) {
            reverse += text.charAt(i);
        }
            if(text.equals(reverse)){
                System.out.println("it is palindrome");
            }
            else System.out.println("this is not palindrome");
        }
    }

