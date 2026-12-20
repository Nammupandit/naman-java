import java.util.Scanner;
public class Calculator {
    public static void main (main []args){
        Scanner sc = new Scanner(System.in);
        System.out.println("please inter a value");
         double a =sc.nextInt();
        System.out.println("please inter oprator +,-,*,/");
        char op = sc.next().charAt(0);
        System.out.println("please inter b value");
        double b = sc.nextInt();
        switch (op){
            case '+':
                System.out.println("result = "+(a+b));
                break ;
                case '-':
                    System.out.println("result = "+(a-b));
                    break ;
                    case '*':
                        System.out.println("result  = "+(a*b));
                        break ;
                        case '/':
                            if (b!=0){
                            System.out.println("result = "+(a/b));
                            } else {
                                System.out.println("not divided by zero");
                            }
                            default :
                            {
                                System.out.println("not a invalid");
                            }
        }


    }

}
