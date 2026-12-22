import java.util.Scanner;
public class bank {
    public static void main(String []args){
        Scanner sc = new Scanner (System.in);
        String name = "";
        String accountnumber ="";
        String bankname="State bank of India";
        double balance=0.0;
        boolean accountCreat= false;
        int choice;
        System.out.println("==========Bank Management System==========");
        while (true){
            System.out.println("1:\n creat account");
            System.out.println("2:deposite amount");
            System.out.println("3:withdraw amount");
            System.out.println("4:check balance");
            System.out.println("5:check balance");
            System.out.println("6:show bank details");
            System.out.println("7:Exite");
            System.out.println("8:Enter your choice");
            choice = sc.nextInt();
            switch (choice){
                case 1:{
                    if (accountCreat){
                        System.out.println("account already exits!");
                        break;
                    }
                    sc.nextLine();
                    System.out.println("enter your name");
                    name=sc.nextLine();
                    System.out.println("Enter account number");
                    accountnumber=sc.nextLine();
                    System.out.println("Enter initial deposit");
                    balance=sc.nextDouble();
                    if (balance<0){
                        System.out.println("Invalid deposit amount");
                        balance=0;
                        break;
                    }
                    accountCreat=true;
                    System.out.println("Account created successfully!");
                    break;
                }
                case 2:{
                    if (!accountCreat){
                        System.out.println("please creat an account first");
                        break;
                    }
                    System.out.println("Enter deposite amount:");
                    double deposite=sc.nextDouble();
                    if (deposite>0){
                        balance = balance + deposite;
                        System.out.println("Amount deposite successfully!");
                        System.out.println("current balance:"+balance);
                    }
                    else {
                        System.out.println("Invalid deposite amount!");
                    }
                    break;
                }
                case 3 :{
                    if (!accountCreat) {
                        System.out.println("enter withdrawal amount:");
                        double withdraw=sc.nextDouble();
                        if (withdraw<=0){
                            System.out.println("Invalid withdrawal amount");
                        }
                        else if (withdraw>balance){
                            System.out.println("Insufficient balance!");
                        }
                        else {
                            balance= balance-withdraw;
                            System.out.println("withdrawal successful!");
                            System.out.println("remaining balance:"+balance);
                        }
                        break;
                    }
                }
                    
                    case 4:{
                        if (!accountCreat){
                            System.out.println("please creat an account first!");
                        }
                        else {
                            System.out.println("your current balance is :"+balance);
                        }
                        break;
                    }
                    case 5:{
                        if (!accountCreat){
                            System.out.println("please create an account first!");
                            break;
                        }
                        System.out.println("\n==========ACCOUNT DETAILS==========");
                        System.out.println("Bank Name :"+bankname);
                        System.out.println("Account Holder:"+name);
                        System.out.println("Account Number:"+accountnumber);
                        System.out.println("Balance:"+balance);
                        System.out.println("===============================");
                        break;
                    }
                    case 6:{
                        System.out.println("Thank you for using our bank!");
                        System.out.println("Exiting Bank Management System...");
                        return;
                    }
                    default:{
                        System.out.println("Invalid choice!please try again");
                    }
                }
            }
    }
    
}
