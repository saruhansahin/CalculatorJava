import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        System.out.print("Enter your calculation(+,-,*,/):");
        Scanner sc = new Scanner (System.in);
        double x = sc.nextDouble();
        char op = sc.next().charAt(0);
        double y = sc.nextDouble();
        switch (op) {
            case '+':
                System.out.printf("Result:%.2f",x+y);
                break;
            case '-':
                System.out.printf("Result:%.2f",x-y);
                break;
            case '*':
                System.out.printf("Result:%.2f",x*y);
                break;
            case '/':
                if(y==0){
                    System.out.println("Error Try Again!!!");
                }else{
                System.out.printf("Result:%.2f",x/y);}
                break;
            default:
                System.out.println("Do a valid calculation!");
        }sc.close();
        System.out.println();
    }
}
