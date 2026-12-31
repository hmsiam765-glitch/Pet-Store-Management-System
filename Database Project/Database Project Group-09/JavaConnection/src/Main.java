import java.sql.*;

public class Main {
    public static void main(String[] args) {
        Connection connection = null;
        Statement statement = null;
        ResultSet result = null;

        try {
            // Load database driver
            Class.forName("oracle.jdbc.driver.OracleDriver");
            System.out.println("Driver loaded");

            // Create database connection
            connection = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:XE", "HR", "hr");
            System.out.println("Connected to database");

            // Create statement
            statement = connection.createStatement();

            // Query Owners
            System.out.println("==== Owners ====");
            result = statement.executeQuery("SELECT * FROM Owners");
            while (result.next()) {
                System.out.println("Owner Name: " + result.getString("oname"));
                System.out.println("Shop Address: " + result.getString("shop_address"));
                System.out.println("Registration Date: " + result.getString("registration_date"));
                System.out.println("Total Sell: " + result.getString("total_sell"));
                System.out.println("Phone: " + result.getString("phone"));
                System.out.println("Owner ID: " + result.getString("oid"));
                System.out.println("----------------------------------");
            }

            // Query Doctors
            System.out.println("==== Doctors ====");
            result = statement.executeQuery("SELECT * FROM Doctors");
            while (result.next()) {
                System.out.println("Doctor Name: " + result.getString("dname"));
                System.out.println("Salary: " + result.getString("salary"));
                System.out.println("Join Date: " + result.getString("join_date"));
                System.out.println("Status: " + result.getString("status"));
                System.out.println("Phone: " + result.getString("phone"));
                System.out.println("Doctor ID: " + result.getString("did"));
                System.out.println("Specialization: " + result.getString("specialization"));
                System.out.println("Clinic Address: " + result.getString("clinic_address"));
                System.out.println("----------------------------------");
            }

            // Query Owner_Doctor_Relation
            System.out.println("==== Owner-Doctor Relation ====");
            result = statement.executeQuery("SELECT * FROM Owner_Doctor_Relation");
            while (result.next()) {
                System.out.println("ODid: " + result.getInt("ODid"));
                System.out.println("Owner ID: " + result.getInt("Oid"));
                System.out.println("Doctor ID: " + result.getInt("Did"));
                System.out.println("----------------------------------");
            }

            // Query Vaccines
            System.out.println("==== Vaccines ====");
            result = statement.executeQuery("SELECT * FROM Vaccines");
            while (result.next()) {
                System.out.println("Vaccine ID: " + result.getInt("Vid"));
                System.out.println("Vaccine Name: " + result.getString("Vname"));
                System.out.println("Price: " + result.getDouble("Price"));
                System.out.println("Expire Date: " + result.getDate("Expire_date"));
                System.out.println("Dose Requirements: " + result.getString("Dose_requirements"));
                System.out.println("Doctor ID: " + result.getInt("Did"));
                System.out.println("----------------------------------");
            }

            // Query Pets
            System.out.println("==== Pets ====");
            result = statement.executeQuery("SELECT * FROM Pets");
            while (result.next()) {
                System.out.println("Pet ID: " + result.getInt("Pid"));
                System.out.println("Pet Name: " + result.getString("Pname"));
                System.out.println("Breed: " + result.getString("Breed"));
                System.out.println("Colour: " + result.getString("Colour"));
                System.out.println("Price: " + result.getDouble("Price"));
                System.out.println("Owner ID: " + result.getInt("Oid"));
                System.out.println("----------------------------------");
            }

            // Query Customers
            System.out.println("==== Customers ====");
            result = statement.executeQuery("SELECT * FROM Customers");
            while (result.next()) {
                System.out.println("Customer ID: " + result.getInt("Cid"));
                System.out.println("Customer Name: " + result.getString("Cname"));
                System.out.println("Review: " + result.getString("Review"));
                System.out.println("Email: " + result.getString("Email"));
                System.out.println("Phone: " + result.getString("Phone"));
                System.out.println("Total Purchase: " + result.getDouble("Total_purchase"));
                System.out.println("----------------------------------");
            }

            // Query Pet_Customer_Relation
            System.out.println("==== Pet-Customer Relation ====");
            result = statement.executeQuery("SELECT * FROM Pet_Customer_Relation");
            while (result.next()) {
                System.out.println("Pet ID: " + result.getInt("Pid"));
                System.out.println("Customer ID: " + result.getInt("Cid"));
                System.out.println("----------------------------------");
            }

            // Query Pet_Doctor_Relation
            System.out.println("==== Pet-Doctor Relation ====");
            result = statement.executeQuery("SELECT * FROM Pet_Doctor_Relation");
            while (result.next()) {
                System.out.println("Pet ID: " + result.getInt("Pid"));
                System.out.println("Doctor ID: " + result.getInt("Did"));
                System.out.println("----------------------------------");
            }

            // Query Pet_Vaccine_Relation
            System.out.println("==== Pet-Vaccine Relation ====");
            result = statement.executeQuery("SELECT * FROM Pet_Vaccine_Relation");
            while (result.next()) {
                System.out.println("Vaccine-Pet ID: " + result.getInt("Vpid"));
                System.out.println("Vaccine ID: " + result.getInt("Vid"));
                System.out.println("Pet ID: " + result.getInt("Pid"));
                System.out.println("----------------------------------");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Close resources
            try {
                if (result != null) result.close();
                if (statement != null) statement.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
