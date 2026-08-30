import java.util.Scanner;


public class LoopTwo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the weight: ");

        int weight = sc.nextInt();
        while(weight<40){
            System.out.println("Weight should be less than 40");
            System.out.print("Enter the weight: ");
            weight = sc.nextInt();
        }
        System.out.println("Weight is correct");
        sc.close();
    }
}
