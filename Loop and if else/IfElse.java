import java.util.Scanner;

public class IfElse {

    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        System.out.print("Enter the average: ");

        int petrolaverage = sc.nextInt();
    
        if (petrolaverage < 15) {
            System.out.println("Good");
        } 
        else if (petrolaverage >= 10 && petrolaverage < 30) {
            System.out.println("Bad");
        } 
        else {
            System.out.println("Very Bad");
        }
        sc.close();
    }
}
