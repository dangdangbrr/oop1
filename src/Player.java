import java.util.Objects;

public class Player extends Sport {
    private String playerName;
    private int age;
    private String clubName;

    public Player(String sportName, int numberOfPlayers, String playerName, int age, String clubName) {
        super(sportName, numberOfPlayers);
        this.playerName = playerName;
        this.age = age;
        this.clubName = clubName;
    }

    public String getPlayerName() { return playerName; }
    public void setPlayerName(String playerName) { this.playerName = playerName; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getClubName() { return clubName; }
    public void setClubName(String clubName) { this.clubName = clubName; }

    @Override
    public void displayInfo() {
        System.out.println("Player: " + playerName +
                " | Age: " + age +
                " | Sport: " + getName() +
                " | Club: " + clubName);
    }

    @Override
    public String toString() {
        return "Player{name='" + playerName + "', age=" + age +
                ", sport='" + getName() + "', club='" + clubName + "'}";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Player)) return false;
        Player p = (Player) obj;
        return age == p.age &&
                Objects.equals(playerName, p.playerName) &&
                Objects.equals(clubName, p.clubName) &&
                Objects.equals(getName(), p.getName());
    }

    @Override
    public int hashCode() {
        return Objects.hash(playerName, age, clubName, getName());
    }
}

