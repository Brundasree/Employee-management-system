import java.util.*;
public class EmployeeMain {

    private static Scanner sc = new Scanner(System.in);

    private static void ShowMwenu(){
        System.out.println("\n === mangement System Menu ==");
        System.out.println("1. Add Employee Id");
        System.out.println("2. Add Employee Name");
        System.out.println("3. Add Employee Department");
        System.out.println("4. Add Employee Salary");
        System.out.println("5. Display Employee ID");
        System.out.println("6. Display Employee name");
        System.out.println("7. Display Employee Department: ");
        System.out.println("8. Display Employee Salary");
        System.out.println("9. Display All");
        System.out.println("10. Exit");
        System.out.print("Enter your choice: ");
    }
    
    public static void main(String[] args) {
        Employee mangement  = new EmployeeSet();

        while (true) {
            
            ShowMwenu();

            int choice = sc.nextInt();
            sc.nextLine(); // counsume new Line;
            
            switch (choice) {
                case 1:
                    System.out.print("Enter your ID: ");
                    mangement.addId(sc.nextInt());
                    break;
                     case 2:
                    System.out.print("Enter your name: ");
                    mangement.addEmployee(sc.nextLine());
                    break;
                     case 3:
                    System.out.print("Enter your Department: ");
                    mangement.addDepartment(sc.nextLine());
                    break;
                     case 4:
                    System.out.print("Enter your Salary: ");
                    mangement.setsalary(sc.nextDouble());
                    break;
                     case 5:
                    mangement.displayid();
                    break;
                     case 6:
                    mangement.displayEmployee();
                    break;
                     case 7:
                    mangement.displayDepartment();
                    break;
                     case 8:
                    mangement.displaySalary();
                    break;
                     case 9:
                    mangement.DisplayAll();
                    break;
                    case 10:
                    System.out.print("Exit Good Bye______ ");
                    break;
            
                default:
                System.out.println("Invalid Choice");
                    break;
            }
        }
    }
    
}
