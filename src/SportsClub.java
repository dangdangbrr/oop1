import java.util.ArrayList;
import java.util.Comparator;

public class SportsClub {
    private String clubName;
    private String location;
    private ArrayList<Player> players = new ArrayList<>();

    public SportsClub(String clubName, String location) {
        this.clubName = clubName;
        this.location = location;
    }

    public void addPlayer(Player player) {
        players.add(player);
    }

    public void displayAllPlayers() {
        System.out.println("\nPlayers in " + clubName + ":");
        players.forEach(System.out::println);
    }

    public void filterPlayersByAge(int minAge) {
        System.out.println("\nPlayers older than " + minAge + ":");
        players.stream()
                .filter(p -> p.getAge() > minAge)
                .forEach(System.out::println);
    }

    public void searchPlayerByName(String name) {
        System.out.println("\nSearch results for: " + name);
        players.stream()
                .filter(p -> p.getPlayerName().equalsIgnoreCase(name))
                .forEach(System.out::println);
    }

    public void sortPlayersByAge() {
        players.sort(Comparator.comparingInt(Player::getAge));
        System.out.println("\nPlayers sorted by age:");
        players.forEach(System.out::println);
    }

    public void displayInfo() {
        System.out.println("\nSports Club: " + clubName + " | Location: " + location);
    }
}
