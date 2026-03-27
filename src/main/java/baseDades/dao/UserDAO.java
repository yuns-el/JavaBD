package baseDades.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import baseDades.model.User;


public class UserDAO {
    public static void createTable () {
        String createTableSQL = "CREATE TABLE IF NOT EXISTS USERS (" +
                                "username VARCHAR (50) PRIMARY KEY," +
                                "email VARCHAR (70)" + 
                                ")";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement statement = conn.createStatement()) {

            statement.execute(createTableSQL);
            System.out.println("Database and table initialized succesfully");
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }

    public static void insertSampleUsers () {
        String sql = "INSERT INTO USERS (username, email) VALUES (?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            // Maria
            pstmt.setString(1, "Maria");
            pstmt.setString(2, "maria@example.com");
            pstmt.executeUpdate();

            // Pau
            pstmt.setString(1, "Pau");
            pstmt.setString(2, "pau@example.com");
            pstmt.executeUpdate();

            // Nil
            pstmt.setString(1, "Nil");
            pstmt.setString(2, "nil@example.com");
            pstmt.executeUpdate();

            // Marta
            pstmt.setString(1, "Marta");
            pstmt.setString(2, "marta@example.com");
            pstmt.executeUpdate();

            System.out.println("Usuaris inserits correctament");
            conn.close();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean insertUser(User user) {

        String sql = "INSERT INTO USERS (username, email) VALUES (?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

                // Usuaris i emails obtinguts del main anb getters
                pstmt.setString(1, user.getUsername());
                pstmt.setString(2, user.getEmail());

                pstmt.executeUpdate();

                System.out.println("Usuari inserit correctament");
                conn.close();

                return(true);
             } catch (SQLException e) {
                System.out.println("Error al inserir usuari " + e.getMessage());
                return(false);
             }

    }

    public static List<User> getAllUsers() {
        List<User> users = new ArrayList<>();
        String sql = "SELECT username, email FROM USERS";
 
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
 
            while (rs.next()) {
                String username = rs.getString("username");
                String email = rs.getString("email");

                User user = new User(username, email);
                users.add(user);
            }
        } catch (SQLException e) {
            System.out.println("Error al llegir usuaris: " + e.getMessage());
        }

        return users;
    }

    public boolean updateUser(User user) {
    String sql = "UPDATE USERS SET email = ? WHERE username = ?";

    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setString(1, user.getEmail());
        pstmt.setString(2, user.getUsername());

        int rowsAffected = pstmt.executeUpdate();

        if (rowsAffected > 0) {
            System.out.println("Usuari actualitzat correctament");
            return true;
        } else {
            System.out.println("No s'ha trobat cap usuari amb username: " + user.getUsername());
            return false;
        }

    } catch (SQLException e) {
        System.out.println("Error al actualitzar usuari: " + e.getMessage());
        return false;
    }
}

    public boolean deleteUser(String username) {
        String sql = "DELETE FROM USERS WHERE username = ?";

        try (Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, username);

            int rowsAffected = pstmt.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Usuari eliminat correctament");
                return true;
            } else {
                System.out.println("No s'ha trobat cap usuari amb username: " + username);
                return false;
            }

        } catch (SQLException e) {
            System.out.println("Error al eliminar usuari: " + e.getMessage());
            return false;
        }
    }
}