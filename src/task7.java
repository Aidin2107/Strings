import java.util.Locale;
import java.util.Scanner;

public class task7 {
    public static void main(String[] args){
        Scanner Scan= new Scanner(System.in);
        String word=Scan.nextLine();
        int count=0;
        word=word.toLowerCase();
        for(int i=0; i<word.length(); i++){
            if (word.charAt(i)=='a' || word.charAt(i)=='e'|| word.charAt(i)=='o' || word.charAt(i)=='i' || word.charAt(i)== 'u'){
                count++;
            }

        }
        System.out.println(count);
    }
}
