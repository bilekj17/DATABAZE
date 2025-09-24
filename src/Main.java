import java.sql.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
            String url = "jdbc:mysql://localhost/knihovna";
            String username = "root";
            String password = "";

            try(Connection conn = DriverManager.getConnection(url, username, password)) {
                System.out.println("Connected");

                String dotazSELECT = "SELECT * FROM knihy ORDER BY rok_vydani";
                try(PreparedStatement stmt = conn.prepareStatement(dotazSELECT)) {
                    ResultSet rs = stmt.executeQuery();
                    while(rs.next()) {
                        String name = rs.getString(2);
                        String autor = rs.getString(3);
                        int rokVydani = rs.getInt(4);
                        System.out.println(name+", "+autor+", "+rokVydani);
                    }
                }catch(SQLException e) {
                    e.printStackTrace();
                }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
    }
}