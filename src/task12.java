import java.util.Scanner;

public class task12 {
    public static void main(String[] args) {
        Scanner Scan = new Scanner(System.in);
        String text = Scan.nextLine();
        char most = text.charAt(0);
        int mostcount=0;

    for(int i=0; i<text.length(); i++){
        char current= text.charAt(i);
        int count=0;
        for(int j=0; j<text.length();j++){
            if(current== text.charAt(j))
                count++;
        }
        if(count>mostcount){
            mostcount=count;
            most=current;
        }
    }
        System.out.println(most);
}
}
