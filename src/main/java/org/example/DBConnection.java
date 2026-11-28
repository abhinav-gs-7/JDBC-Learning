package example;

import java.sql.*;
import java.util.Scanner;

public class DBConnection {
    static void main(String[] args) {
        String url="jdbc:postgresql://localhost:5432/jdbc";
        String username="postgres";
        String password="Password";

        String CreateTable="""
                CREATE TABLE IF NOT EXISTS employees (
                    id int generated always as identity primary key,
                    name VARCHAR(100) NOT NULL,
                    email VARCHAR(150) UNIQUE,
                    salary NUMERIC(10, 2)
                )
        """;
        String insert="""
                INSERT INTO employees (name, email, salary)
                VALUES (?, ?, ?)
                """;
        String select = "SELECT * FROM employees where salary > ?";

        String delete = """
        DELETE FROM employees
        WHERE id = ?
        """;
        String update = """
        UPDATE employees
        SET salary = ?
        WHERE id = ?
        """;
        try(Connection connection= DriverManager.getConnection(url,username,password);
//            Statement statement= connection.createStatement();
//            PreparedStatement ps = connection.prepareStatement(insert);
//              Scanner sc = new Scanner(System.in);
//            ResultSet rs=statement.executeQuery(select);
//            PreparedStatement statement1=connection.prepareStatement(delete);
//            PreparedStatement statement2=connection.prepareStatement(update);

        )
        {
           // statement.execute(CreateTable);

//            for(int i=2;i<5;i++){
//                statement1.setInt(1,i);
//                statement1.addBatch();
//            }
//            statement1.executeBatch();
//            System.out.println(3+"rows deleted ");
//            statement2.setDouble(1,50000);
//            statement2.setInt(2,1);
//            System.out.println(statement2.executeUpdate()+" updated");
//            while (rs.next()){
//                int id=rs.getInt("id");
//                String name=rs.getString("name");
//                String email=rs.getString("email");
//                double salary=rs.getDouble("salary");
//
//                System.out.println(id+" "+name+" "+email+" "+salary);
//            }
//            System.out.print("How many employees ");
//            int count = sc.nextInt();
//            sc.nextLine();
//
//            for (int i = 0; i < count; i++) {
//
//                System.out.println("\nEnter employee " + i+1 + " details:");
//
//                System.out.print("Name: ");
//                String name = sc.nextLine();
//
//                System.out.print("Email: ");
//                String email = sc.nextLine();
//
//                System.out.print("Salary: ");
//                double salary = sc.nextDouble();
//                sc.nextLine();
//
//                ps.setString(1, name);
//                ps.setString(2, email);
//                ps.setDouble(3, salary);
//
//               // ps.executeUpdate(); //or
//                ps.addBatch();
//
//            }
//           ps.executeBatch();
//            System.out.println(count+ " Employees inserted successfully");



            //task ==Modify your query to find employees whose
            // salary is greater than a value entered through Scanner

//            double salary=sc.nextDouble();
//            ps.setDouble(1,salary);
//            try(ResultSet rs=ps.executeQuery()){
//                if (rs.next()){
//                    do{
//                        int id=rs.getInt("id");
//                        String name=rs.getString("name");
//                        String email=rs.getString("email");
//
//                        System.out.println(id+" "+name+" "+email);
//                    }while (rs.next());
//
//                }
//                else {
//                    System.out.println("no one found");
//                }
//            }

            //SQL ExceptionHanding
//            ps.setString(1, "Abhi");
//            ps.setString(2, "existing@email.com");
//            ps.setDouble(3, 50000);
//
//            ps.executeUpdate();
//
//            System.out.println("Employee inserted!");
//
             //JDBC Transactions
//            connection.setAutoCommit(false);
//            String sql= """
//                        INSERT INTO employees (name, email, salary)
//                                VALUES (?, ?, ?)
//                    """;
//
//            try(PreparedStatement ps1=connection.prepareStatement(sql)){
//                ps1.setString(1, "Employee A");
//                ps1.setString(2, "c@example.com");
//                ps1.setDouble(3, 30000);
//                ps1.executeUpdate();
//
//                ps1.setString(1, "Employee B");
//                ps1.setString(2, "c@example.com");
//                ps1.setDouble(3, 40000);
//                ps1.executeUpdate();
//
//                connection.commit();
//                System.out.println("Both employees inserted!");
//
//            }
//        catch (SQLException e) {
//            connection.rollback();
//            e.printStackTrace();
//        }
            //JDBC Savepoints
//            Imagine you insert three employees:
//        1. Employee A — successful
//            2. Employee B — successful
//            3. Employee C — fails
//            Previously, rollback() removed everything.
//
//            But what if you want to keep Employee A and roll back only Employee B and C?
            connection.setAutoCommit(false);
                        String sql= """
                        INSERT INTO employees (name, email, salary)
                                VALUES (?, ?, ?)
                    """;
Savepoint sp=null;
            try (PreparedStatement ps = connection.prepareStatement(sql)) {

                // Insert Employee A
                ps.setString(1, "Employee A");
                ps.setString(2, "savepoint_a_2026@example.com");
                ps.setDouble(3, 30000);
                ps.executeUpdate();

                // Create savepoint
                sp = connection.setSavepoint("AfterEmployeeA");

                // Insert Employee B
                ps.setString(1, "Employee B");
                ps.setString(2, "a@example.com");
                ps.setDouble(3, 40000);
                ps.executeUpdate();


                // Commit Employee A
                connection.commit();

            } catch (SQLException e) {
                if (sp != null) {
                    connection.rollback(sp);
                    connection.commit();

                    System.out.println("Rolled back to savepoint!");
                    System.out.println("Employee A saved!");
                } else {
                    connection.rollback();
                    System.out.println("Entire transaction rolled back!");
                }

                System.out.println(e.getMessage());
                e.printStackTrace();
            }


    }
      catch (SQLException e)
        {
            //Important: PostgreSQL SQLSTATE 23505 means unique_violation.

            if("23505".equals(e.getSQLState())){
                System.out.println("Email already Exists!");

            }
            else{
                System.out.println("Error :" +e.getMessage());
            }
            System.out.println("Error: "+e.getMessage());
        }

    }
}
