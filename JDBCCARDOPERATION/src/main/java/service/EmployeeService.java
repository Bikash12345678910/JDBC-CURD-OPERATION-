//package repository.service;
//
//public class EmployeeService {
//
//}
package service;

import FirstPackage.Employee;
import repository.EmployeeRepository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.InputMismatchException;
import java.util.Scanner;

//Service layer is to keep main buisness logic
//Taking input
//Handling the exception
//It will act as a abstract layer between repository and to the end user
//Logics like processing the ResultSet
public class EmployeeService {
    private EmployeeRepository er= new EmployeeRepository();
    private Scanner scanner= new Scanner(System.in);
    public void save(){
        Employee employee= new Employee();
        try{
            System.out.println("User enter employee name");
            employee.setName(scanner.nextLine());
            System.out.println("User enter employee id");
            employee.setEmpId(scanner.nextInt());
            System.out.println("User enter employee salary");
            employee.setSalary(scanner.nextDouble());

            er.save(employee);
            System.out.println("Successfully inserted the employee details");
        } catch ( SQLException | InputMismatchException e) {
            if (e instanceof SQLException){
                System.out.println("error while saving the data because of duplicate id");
            }else{
                System.out.println("user enter valid input");
            }

        }

    }
    public void findAll(){
        try {
            ResultSet resultSet=er.findAll();
            System.out.println("All the employee details");
            while(resultSet.next()){
                System.out.println("employee id is "+resultSet.getInt("empid")+",name is "+ resultSet.getString("empname")+"and salary is "+ resultSet.getDouble("sal"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void updateNameById(){
        Employee employee=findById();
        if (employee!=null){
            System.out.println("user this is the current name"+employee.getName());
            System.out.println("user to enter new name ");
            try{
                scanner.nextLine();
                er.updateNameById(scanner.nextLine(), employee.getEmpId());
                System.out.println("successfully updated employee name");
            } catch (SQLException e){
                e.printStackTrace();
            }
        }
    }
    public Employee findById() {
        System.out.println("user enter employee id to find the employee details");
        try {
            ResultSet rs = er.findById(scanner.nextInt());
            if (rs.next()) {
                return new Employee(rs.getInt(1), rs.getString(2), rs.getDouble(3));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        System.out.println("no employee data found with the passed id");
        return null;

    }
}