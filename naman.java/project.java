import java.util.Scanner;
public class project {
    public static void main (String []args){
        Scanner sc = new Scanner (System.in);
        while (true){
            System.out.println("\n========hospital management system========");
             System.out.println("1.Add patient");
             System.out.println("2.view patient");
             System.out.println("3.search patient");
             System.out.println("4.update patient");
             System.out.println("5.delete patient");
             System.out.println("6.undo patient");
             System.out.println("7.enter a choice");
             int button = sc.nextInt();
             switch (button) {
                case 1 : 
                System.out.println("add patient");
                    break;
                    case 2 :
                        System.out.println("view patient");
                        break;
                        case 3 :
                            System.out.println("search patient");
                            break;
                            case 4 :
                                System.out.println("update patient");
                                break;
                                case 5 :
                                    System.out.println("delete patient");
                                    break;
                                    case 6 :
                                        System.out.println("undo patient");
                                        break;
                                        default :
                                        System.out.println("enter a choice");
             }

        }

    }
}
