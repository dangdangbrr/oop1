import java.util.ArrayList;
import java.util.Objects;

public class SportsClub {
    private int id;
    private String clubName;
    private String location;
    private ArrayList<Player> players = new ArrayList<>();

    public SportsClub(int id, String clubName, String location) {
        this.id = id;
        this.clubName = clubName;
        this.location = location;
    }

    public SportsClub(String clubName, String location) {
        this.clubName = clubName;
        this.location = location;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getClubName() { return clubName; }
    public void setClubName(String clubName) { this.clubName = clubName; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public void addPlayer(Player player) { players.add(player); }

    public ArrayList<Player> getPlayers() { return players; }

    public void displayAllPlayers() {
        System.out.println("\nPlayers in " + clubName + ":");
        players.forEach(System.out::println);
    }

    public void displayInfo() {
        System.out.println("Sports Club: " + clubName + " | Location: " + location);
    }

    @Override
    public String toString() {
        return "SportsClub{id=" + id + ", clubName='" + clubName + "', location='" + location + "'}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof SportsClub)) return false;
        SportsClub that = (SportsClub) o;
        return id == that.id &&
                Objects.equals(clubName, that.clubName) &&
                Objects.equals(location, that.location);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, clubName, location);
    }
}
