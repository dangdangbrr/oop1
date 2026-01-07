import java.util.Objects;
public class Sport {
    private String name;
    private int numberOfPlayers;

    public Sport(String name, int numberOfPlayers) {
        this.name = name;
        this.numberOfPlayers = numberOfPlayers;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getNumberOfPlayers() { return numberOfPlayers; }
    public void setNumberOfPlayers(int numberOfPlayers) { this.numberOfPlayers = numberOfPlayers; }

    public void displayInfo() {
        System.out.println("Sport: " + name + " | Players required: " + numberOfPlayers);
    }

    @Override
    public String toString() {
        return "Sport{name='" + name + "', numberOfPlayers=" + numberOfPlayers + "}";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Sport)) return false;
        Sport s = (Sport) obj;
        return numberOfPlayers == s.numberOfPlayers && Objects.equals(name, s.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, numberOfPlayers);
    }
}
