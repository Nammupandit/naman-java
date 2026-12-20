import java.util.Scanner;
public class number {
    public static void main (main[]args){
        Scanner sc = new Scanner (System.in);
        int X = sc.nextInt();
        if (X%2==0){
            System.out.println("even");
        }
        else {
            System.out.println("odd");
        }
    }
    
}
