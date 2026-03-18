//import FirstPackage.Employee;
//import repository.EmployeeRepository;
//
//public class App {
//    public static void main(String[] args) {
//        EmployeeRepository employeeRepository=new EmployeeRepository();
//        employeeRepository.save(new Employee(1,"bikash",78907));
//
//
//    }
//}
import FirstPackage.Employee;
import service.EmployeeService;

import java.util.Scanner;

public class App {
    private static EmployeeService employeeService=new EmployeeService();
    public static void main(String[] args){
        Scanner scanner=new Scanner(System.in);
        System.out.println("User welcome to employee management");
        boolean flag = true;
        do{
            System.out.println("user \nenter 1 to insert new employee details\nenter 2 to find all employees\nenter 3 to update employee name\nenter 4 to find one employee\nenter 5 to delete employee details\n enter 6 to execute");
            int choice= scanner.nextInt();
            switch (choice){
                case 1:employeeService.save();
                    break;
                case 2:employeeService.findAll();
                    break;
                case 3:employeeService.updateNameById();
                    break;
                case 4:Employee e=employeeService.findById();
                    System.out.println(e);
                    break;
                case 5:
                    break;
                case 6:flag=false;
                default:
                    System.out.println("user enter valid choice");
            }
        }while(flag);

    }
}
