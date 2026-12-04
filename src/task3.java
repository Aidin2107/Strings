import java.util.Scanner;
public class task3 {
    public static void main(String[] args){
        Scanner Scan= new Scanner(System.in);
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter university email: ");
        String email = sc.nextLine().trim();
        if (email.endsWith("@university.edu")){
            System.out.println("Correct :"+ email);}
        else System.out.println("Incorrect");
            }
        }

