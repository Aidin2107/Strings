import java.util.Scanner;
public class task4 {
    public static void main(String[] args){
        Scanner Scan= new Scanner(System.in);
        System.out.println("Enter your name");
        String name= Scan.nextLine();
        System.out.println("your last name");
        String Lastname= Scan.nextLine();
        System.out.print(name.charAt(0)+".");
        System.out.print(Lastname.charAt(0)+ ".");


    }
}
