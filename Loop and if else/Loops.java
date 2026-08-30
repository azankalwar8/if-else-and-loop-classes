import java.util.Scanner;

public class Loops {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Age : ");
        int age = sc.nextInt();
        while(age<18){
            System.out.println(" Age is not above 18");
            System.out.print("Enter age again : ");
            age = sc.nextInt();

        }
        System.out.println("Age is correct ");
        sc.close();
    }
}