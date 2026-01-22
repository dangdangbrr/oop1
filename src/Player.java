import java.util.Objects;

public class Player {
    private int id;
    private String playerName;
    private int age;
    private String clubName;
    private int sportId;  // FK to sport.id
    private int clubId;   // FK to sports_club.id

    public Player(int id, String playerName, int age, String clubName, int sportId, int clubId) {
        this.id = id;
        this.playerName = playerName;
        this.age = age;
        this.clubName = clubName;
        this.sportId = sportId;
        this.clubId = clubId;
    }

    public Player(String playerName, int age, String clubName, int sportId, int clubId) {
        this.playerName = playerName;
        this.age = age;
        this.clubName = clubName;
        this.sportId = sportId;
        this.clubId = clubId;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getPlayerName() { return playerName; }
    public void setPlayerName(String playerName) { this.playerName = playerName; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getClubName() { return clubName; }
    public void setClubName(String clubName) { this.clubName = clubName; }

    public int getSportId() { return sportId; }
    public void setSportId(int sportId) { this.sportId = sportId; }

    public int getClubId() { return clubId; }
    public void setClubId(int clubId) { this.clubId = clubId; }

    public void displayInfo() {
        System.out.println("Player: " + playerName +
                " | Age: " + age +
                " | Club: " + clubName +
                " | sport_id: " + sportId +
                " | club_id: " + clubId);
    }

    @Override
    public String toString() {
        return "Player{id=" + id +
                ", name='" + playerName + '\'' +
                ", age=" + age +
                ", clubName='" + clubName + '\'' +
                ", sportId=" + sportId +
                ", clubId=" + clubId + '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Player)) return false;
        Player player = (Player) o;
        return id == player.id &&
                age == player.age &&
                sportId == player.sportId &&
                clubId == player.clubId &&
                Objects.equals(playerName, player.playerName) &&
                Objects.equals(clubName, player.clubName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, playerName, age, clubName, sportId, clubId);
    }
}


