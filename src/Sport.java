import java.util.Objects;

public class Sport {
    private int id;
    private String name;
    private int numberOfPlayers;

    public Sport(int id, String name, int numberOfPlayers) {
        this.id = id;
        this.name = name;
        this.numberOfPlayers = numberOfPlayers;
    }

    public Sport(String name, int numberOfPlayers) {
        this.name = name;
        this.numberOfPlayers = numberOfPlayers;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getNumberOfPlayers() { return numberOfPlayers; }
    public void setNumberOfPlayers(int numberOfPlayers) { this.numberOfPlayers = numberOfPlayers; }

    @Override
    public String toString() {
        return "Sport{id=" + id + ", name='" + name + "', numberOfPlayers=" + numberOfPlayers + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Sport)) return false;
        Sport sport = (Sport) o;
        return id == sport.id &&
                numberOfPlayers == sport.numberOfPlayers &&
                Objects.equals(name, sport.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, numberOfPlayers);
    }
}

