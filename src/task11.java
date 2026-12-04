import java.util.Scanner;

public class task11 {
    public static void main(String[] args) {
        Scanner Scan = new Scanner(System.in);
        String text=Scan.nextLine();
        int count=0;
        for(int i=0; i<text.length(); i++){
            if(text.charAt(i)!=' ' && (i==0 || text.charAt(i-1)==' ')){
                count++;
            }
        }
        System.out.println(count);
    }
}
