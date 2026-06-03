import java.sql.*;

public class StudentDAO {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/studentdb";
        String user = "root";
        String password = "pass";

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(url, user, password);

           PreparedStatement ps =
        con.prepareStatement(
                "update students set name=? where id=?");

ps.setString(1, "David");
ps.setInt(2, 103);

ps.executeUpdate();

System.out.println("Updated");

            ps.setInt(1, 103);
            ps.setString(2, "John");

            ps.executeUpdate();

            System.out.println("Inserted");

            con.close();

        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}