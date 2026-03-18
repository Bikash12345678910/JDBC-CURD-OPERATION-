package repository;
import lombok.Data;
import FirstPackage.Employee;

import java.sql.*;
@Data
//Empepositry-we created this class to write DB related logic
//To perform CRUD on emp teble which is prasent in company DB.
public class EmployeeRepository {
    static  String url="jdbc:postgresql://localhost:5432/company?user=postgres&password=root";
    static Connection connection;
    {
        try{
            connection = DriverManager.getConnection(url);
        }catch(SQLException e){
            e.printStackTrace();
        }
    }
    public void save(Employee employee)throws SQLException{
        String sql = "insert into employee values(?,?,?)";

            PreparedStatement ps= connection.prepareStatement(sql);
            int id= employee.getEmpId();
            ps.setInt(1,id);
            ps.setString(2, employee.getName());
            ps.setDouble(3,employee.getSalary());
            ps.executeUpdate();

    }
    public ResultSet findAll() {
        String sql = "select * from employee";
        try {
            Statement statement = connection.createStatement();
            return statement.executeQuery(sql);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public int updateNameById(String ename, int id) throws SQLException {
        String sql="update employee set name=?,salary=? where empId=?";
        PreparedStatement preparedStatement=connection.prepareStatement(sql);
        preparedStatement.setString(1,ename);
        preparedStatement.setInt(2,id);
        return preparedStatement.executeUpdate();
    }
    public ResultSet findById(int id) throws SQLException {
        String sql="select * from employee where empId=?";
        PreparedStatement preparedStatement=connection.prepareStatement(sql);
        preparedStatement.setInt(1,id);
     return    preparedStatement.executeQuery();

    }
    // Delete method and updateSalById I-task

}