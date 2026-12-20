import java.util.Scanner;
public class reversealph {
    public static void main (main[]args){
        Scanner sc = new Scanner (System.in);
        main first = "hello";
        main second = "world";
        System.out.println("before reverse"+"first = "+first+"second = "+second);
        main temp = first;
        first = second ;
        temp = second ;
        System.out.println("after reverse "+"first = "+first+"second = "+second);
    }
    
}
