import java.sql.*;
import java.util.Scanner;

public class Main {
    private static final String URL = "jdbc:postgresql://localhost:5432/sport_system";
    private static final String USER = "postgres";
    private static final String PASSWORD = "33979";

    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             Scanner sc = new Scanner(System.in)) {

            Class.forName("org.postgresql.Driver");
            System.out.println("Connected to PostgreSQL database!");

            while (true) {
                System.out.println("\n=== MENU ===");
                System.out.println("1. Add new sport");
                System.out.println("2. Add new club");
                System.out.println("3. Add new player");
                System.out.println("4. Show all players");
                System.out.println("5. Update player age");
                System.out.println("6. Delete player");
                System.out.println("0. Exit");
                System.out.print("Choose action: ");

                int choice = sc.nextInt();
                sc.nextLine(); // consume newline

                switch (choice) {
                    case 1 -> addSport(conn, sc);
                    case 2 -> addClub(conn, sc);
                    case 3 -> addPlayer(conn, sc);
                    case 4 -> showPlayers(conn);
                    case 5 -> updatePlayer(conn, sc);
                    case 6 -> deletePlayer(conn, sc);
                    case 0 -> {
                        System.out.println("Bye!");
                        return;
                    }
                    default -> System.out.println("Invalid option!");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void addSport(Connection conn, Scanner sc) throws SQLException {
        System.out.print("Enter sport name: ");
        String name = sc.nextLine();
        System.out.print("Enter number of players: ");
        int num = sc.nextInt();
        sc.nextLine();

        String sql = "INSERT INTO sport (name, number_of_players) VALUES (?, ?) ON CONFLICT DO NOTHING";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setInt(2, num);
            ps.executeUpdate();
            System.out.println("Sport added successfully!");
        }
    }

    private static void addClub(Connection conn, Scanner sc) throws SQLException {
        System.out.print("Enter club name: ");
        String clubName = sc.nextLine();
        System.out.print("Enter location: ");
        String location = sc.nextLine();

        String sql = "INSERT INTO sports_club (club_name, location) VALUES (?, ?) ON CONFLICT DO NOTHING";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, clubName);
            ps.setString(2, location);
            ps.executeUpdate();
            System.out.println("Club added successfully!");
        }
    }

    private static void addPlayer(Connection conn, Scanner sc) throws SQLException {
        System.out.print("Enter player name: ");
        String name = sc.nextLine();
        System.out.print("Enter age: ");
        int age = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter club name: ");
        String clubName = sc.nextLine();
        System.out.print("Enter sport id: ");
        int sportId = sc.nextInt();
        System.out.print("Enter club id: ");
        int clubId = sc.nextInt();
        sc.nextLine();

        String sql = "INSERT INTO player (player_name, age, club_name, sport_id, club_id) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, clubName);
            ps.setInt(4, sportId);
            ps.setInt(5, clubId);
            ps.executeUpdate();
            System.out.println("Player added successfully!");
        }
    }

    private static void showPlayers(Connection conn) throws SQLException {
        String sql = """
            SELECT p.id, p.player_name, p.age, p.club_name,
                   s.name AS sport_name, c.club_name AS club_real, c.location
            FROM player p
            JOIN sport s ON p.sport_id = s.id
            JOIN sports_club c ON p.club_id = c.id
            ORDER BY p.id
        """;

        try (Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            System.out.println("\n=== Players ===");
            while (rs.next()) {
                System.out.printf("%d | %s | %d y.o | Sport: %s | Club: %s (%s)%n",
                        rs.getInt("id"),
                        rs.getString("player_name"),
                        rs.getInt("age"),
                        rs.getString("sport_name"),
                        rs.getString("club_real"),
                        rs.getString("location"));
            }
        }
    }

    private static void updatePlayer(Connection conn, Scanner sc) throws SQLException {
        System.out.print("Enter player name to update: ");
        String name = sc.nextLine();
        System.out.print("Enter new age: ");
        int newAge = sc.nextInt();
        sc.nextLine();

        String sql = "UPDATE player SET age = ? WHERE player_name = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, newAge);
            ps.setString(2, name);
            int updated = ps.executeUpdate();
            System.out.println("Updated " + updated + " record(s)");
        }
    }

    private static void deletePlayer(Connection conn, Scanner sc) throws SQLException {
        System.out.print("Enter player name to delete: ");
        String name = sc.nextLine();

        String sql = "DELETE FROM player WHERE player_name = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, name);
            int deleted = ps.executeUpdate();
            System.out.println("Deleted " + deleted + " record(s)");
        }
    }
}
