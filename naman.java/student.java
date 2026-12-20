import java.util.Scanner;
public class student {
    public static void main (String []args){
        Scanner sc = new Scanner (System.in);
        System.out.println("==============================");
        System.out.println("Enter a student name");
        String name = sc.nextLine();
        System.out.println("Enter a roll number");
        int roll = sc.nextInt();
        System.out.println("Enter java marks ");
        int java = sc.nextInt();
        System.out.println("Enter DBMS marks");
        int DBMS = sc.nextInt();
        System.out.println("Enter TOC marks");
        int TOC = sc.nextInt();
        int total = java+DBMS+TOC;
        Double percentage = total/3.0;
        String grade;
        if (percentage>=90){
            grade = "A++";
        }
        else if (percentage>=75){
            grade = "A";
        }
        else if (percentage>=65){
            grade = "B";
        }else if (percentage>=40) {
            grade = "C";
        } else {
            grade = "Fail";
        }
        System.out.println("==============================");
        System.out.println("Enter a student name:"+name);
        System.out.println("Enter a roll number:"+roll);
        System.out.println("Enter java marks:"+java);
        System.out.println("Enter DBMS marks:"+DBMS);
        System.out.println("Enter TOC marks:"+TOC);
        System.out.println("total:"+total+"/"+300.0);
        System.out.println("percentage:"+percentage+"%");
        System.out.println("grade:"+grade);
        System.out.println("=============================");




    }
    
}
