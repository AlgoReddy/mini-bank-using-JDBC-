import java.sql.*;
import java.util.Scanner;

public class Main {
    private static final String url = "jdbc:mysql://localhost:3306/lenden";
    private static final String username = "root";
    private static final String password = "1234";

    public static void main(String[] args) throws Exception {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        try {
            Connection connection = DriverManager.getConnection(url, username, password);
            connection.setAutoCommit(false);
            String debit_query = "UPDATE accounts set balance =1000-?  WHERE acc_number=?";
            String credit_query = "UPDATE accounts set balance = 1000 + ? WHERE acc_number=?";
            PreparedStatement debitPreparedStatement = connection.prepareStatement(debit_query);
            PreparedStatement creditPreparedStatement = connection.prepareStatement(credit_query);
            Scanner scanner = new Scanner(System.in);
            System.out.println("Enter the account Number: ");
            int acc_number = scanner.nextInt();
            System.out.println("Enter the amount : ");
            double amoutn  = scanner.nextDouble();
            debitPreparedStatement.setDouble(1, amoutn);
            debitPreparedStatement.setInt(2 , acc_number);
            creditPreparedStatement.setDouble(1 , amoutn);
            creditPreparedStatement.setInt(2 , 124);
            debitPreparedStatement.executeUpdate();
            creditPreparedStatement.executeUpdate();
            if (isSufficient(connection , acc_number ,amoutn)){
               connection.commit();
                System.out.println("Transaction Successfull");
//            int debitRows= debitPreparedStatement.executeUpdate();
//            int creditRows= debitPreparedStatement.executeUpdate();
            }else {
                connection.rollback();
                System.out.println("Transaction failed ");
            }
//            Statement statement = connection.createStatement();
//            String query = "INSERT INTO students (name , age , marks) VALUES (? , ? , ? ) ";
//            PreparedStatement preparedStatement = connection.prepareStatement(query);
//            Scanner sc = new Scanner(System.in);
//            while (true) {
//                System.out.print("Enter your name");
//                String name = sc.next();
//                System.out.print("Enter your age ");
//                int age = sc.nextInt();
//                System.out.print("Enter your marks");
//                double marks = sc.nextDouble();
//                System.out.print("Do You want to continue adding the entries");
//                String choice = sc.next();
//                preparedStatement.setString(1, name);
//                preparedStatement.setInt(2, age);
//                preparedStatement.setDouble(3, marks);
//                preparedStatement.addBatch();
////                String query = String.format("INSERT INTO students (name , age , marks ) VALUES ('%s' , '%d', '%f')", name, age, marks);
////                statement.addBatch(query);
//                if (choice.toUpperCase().equals("N")) {
//                    break;
//                }

//            }
//            int[] arr = preparedStatement.executeBatch();
////                int[] arr =statement.executeBatch();
//            for (int i = 0; i < arr.length; i++) {
//                if (arr[i] == 0) {
//                    System.out.println("query: " + i + " not successfully executed");
//                }
//            }
            //Statement statement = connection.createStatement();
            //String query = "INSERT INTO students (name , age , marks ) VALUES (? , ? , ? ) ";
//            String query = "DELETE FROM students where id = ? ";
//            PreparedStatement preparedStatement = connection.prepareStatement(query);
//            preparedStatement.setInt(1,3);
//            preparedStatement.setDouble(1, 99.99);
//            preparedStatement.setDouble(2, 3);
//           preparedStatement.setString(1, "ankita");ds
//           preparedStatement.setInt(2,34);
//           preparedStatement.setDouble(3 , 88.98);
//            String query = "select * from Students";

//            String query = String.format("INSERT INTO  students (name , age , marks) VALUES('%s' , %d\\, %f)", "rahul", 23 , 96.34);
            //String query = String.format("update students  set marks =  %f  where id  = %d " , 89 , 2);;
            //String query = "DELETE FROM STUDENTS where id =2";
//            int rowsAffected = statement.executeUpdate();
//            if (rowsAffected > 0) {
//                System.out.println("deletion is successful");
////            ResultSet resultSet = statement.executeQuery(query);
////            while (resultSet.next()){
////                int id = resultSet.getInt("id");
////                String name = resultSet.getString("name")   ;
////                int age = resultSet.getInt("age");
////                double marks = resultSet.getDouble("marks");
////                System.out.println("id:"+id );
////                System.out.println("name: " + name);
////                System.out.println("age: "+age );
////                System.out.println("marks:" +marks);
//
//
//            } else {
//                System.out.println("deletion is not successful");
//            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

    }
    static  boolean isSufficient(Connection connection , int  acc_number, double amount ){
        try{
            String query = "SELECT balance FROM accounts WHERE acc_number=?";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1,  acc_number );
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()){
                double current_balance = resultSet.getDouble("balance");
                if (amount>current_balance){
                    return false;
                }else {
                    return  true;
                }
            }
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
        return true;
    }

}
