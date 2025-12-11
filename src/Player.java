public class Player {
    private String name;
    private int age;
    private Sport sport;

    public Player(String name, int age, Sport sport) {
        this.name = name;
        this.age = age;
        this.sport = sport;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public Sport getSport() { return sport; }
    public void setSport(Sport sport) { this.sport = sport; }

    public void displayInfo() {
        System.out.println("Player: " + name + ", Age: " + age + ", Sport: " + sport.getName());
    }
}
