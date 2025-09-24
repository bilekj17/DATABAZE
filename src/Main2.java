import java.sql.*;
import java.util.Scanner;

public class Main2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String url = "jdbc:mysql://localhost/obchod";
        String username = "root";
        String password = "";

        try(Connection conn = DriverManager.getConnection(url, username, password)) {
            System.out.println("Connected");

            System.out.println("Zadej email zákazníka");
            String zadanyEmail = sc.nextLine();

            String dotazSELECT = "SELECT * FROM zakaznici INNER JOIN objednavky ON zakaznici.id = objednavky.zakaznik_id";
            try(PreparedStatement stmt = conn.prepareStatement(dotazSELECT)) {
                ResultSet rs = stmt.executeQuery();
                while(rs.next()) {
                    int id = rs.getInt(1);
                    String name = rs.getString(2);
                    String email = rs.getString(3);
                    if (zadanyEmail.equals(email)) {
                        String produkt = rs.getString("produkt");
                        int cena = rs.getInt("cena");
                        String datum = rs.getString("datum");
                        System.out.println(produkt+", "+cena+", "+datum);
                    }
                    System.out.println("Name: " + name+" email: "+email);
                }
            }catch(SQLException e) {
                e.printStackTrace();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
