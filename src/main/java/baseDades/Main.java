package baseDades;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import org.h2.tools.Server;

import baseDades.dao.UserDAO;
import baseDades.model.User;

public class Main {

    public static void main(String[] args) throws SQLException {
        Server webServer = Server.createWebServer("-web", "-webAllowOthers", "-webPort", "8082").start();
        System.out.println("Consola H2 disponible a: " + webServer.getURL());

        UserDAO.createTable();
        UserDAO.insertSampleUsers();

        UserDAO dao = new UserDAO();
        Scanner teclat = new Scanner(System.in);
        boolean sortir = false;

        while (!sortir) {
            System.out.println("\n ===== MENÚ USUARIS =====");
            System.out.println("1. Veure tots els usuaris");
            System.out.println("2. Inserir un usuari");
            System.out.println("3. Actualitzar un usuari");
            System.out.println("4. Eliminar un usuari");
            System.out.println("0. Sortir");
            System.out.print("Escull una opció: ");

            String opcio = teclat.nextLine();

            switch (opcio) {
                case "1":
                    List<User> users = UserDAO.getAllUsers();
                    if (users.isEmpty()) {
                        System.out.println("No hi ha usuaris.");
                    } else {
                        System.out.println("\nLlista d'usuaris");
                        for (User u : users) {
                            System.out.println(u);
                        }
                    }
                    break;

                case "2":
                    System.out.print("Username: ");
                    String username = teclat.nextLine();
                    System.out.print("Email: ");
                    String email = teclat.nextLine();
                    dao.insertUser(new User(username, email));
                    break;

                case "3":
                    System.out.print("Username de l'usuari a actualitzar: ");
                    String usernameAct = teclat.nextLine();
                    System.out.print("Nou email: ");
                    String nouEmail = teclat.nextLine();
                    dao.updateUser(new User(usernameAct, nouEmail));
                    break;

                case "4":
                    System.out.print("Username de l'usuari a eliminar: ");
                    String usernameEl = teclat.nextLine();
                    dao.deleteUser(usernameEl);
                    System.out.println("L'usuari " + usernameEl + "s'ha eliminat correctament.");
                    break;

                case "0":
                    sortir = true;
                    break;

                default:
                    System.out.println("Opció no vàlida.");
            }
        }

        teclat.close();
        System.out.println("Aturant el servidor...");
        webServer.stop();
    }
}