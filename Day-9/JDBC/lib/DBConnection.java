
    // import java.sql.Connection;
    // import java.sql.DriverManager;

    import java.sql.Connection;
    import java.sql.DriverManager;
    import java.sql.ResultSet;
    import java.sql.SQLException;
    import java.sql.Statement;

    public class DBConnection {

        public static void main(String[] args) {
            try {
            String url = "jdbc:mysql://localhost:3306/vaagdevi";
            String username = "root";
            String password = "root"; 

            Connection con = DriverManager.getConnection(
                    url, username, password
                );


            
            
                System.out.println("Successfully connected ");
                Statement stmt = con.createStatement();

                // stmt.executeUpdate("INSERT INTO student (name, course) VALUES ('Nikhil', 'Mech')");
            stmt.executeUpdate("update student set name='Donkey' where id = 1");

            ResultSet rs = stmt.executeQuery("SELECT * FROM student");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + "--> " +
                    rs.getString("name") + "--> " +
                    rs.getString("course")
                );

            }
                System.out.println("successfully printed");

                con.close();
        
            } catch (SQLException e) {
                // TODO: handle exception
                System.out.println("connection failed"+e.getMessage());
            }
            
        }
    }



    // try {

    //             // Database details
    //             String url = "jdbc:mysql://localhost:3306/studentdb";
    //             String username = "root";
    //             String password = "your_mysql_password";

    //             // Establish connection
    //             Connection con = DriverManager.getConnection(
    //                 url, username, password
    //             );

    //             System.out.println("Database Connected Successfully!");

    //             con.close();

    //         } catch (Exception e) {

    //             System.out.println("Connection Failed!");
    //             e.printStackTrace();

    //         }