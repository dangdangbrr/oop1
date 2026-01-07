import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        SportsClub club = new SportsClub("Eagle Club", "Grozny");

        club.addPlayer(new Player("Football", 11, "Ali", 21, "Eagle Club"));
        club.addPlayer(new Player("Basketball", 5, "Amir", 19, "Wolf Club"));
        club.addPlayer(new Player("Football", 11, "Hamzat", 25, "Eagle Club"));

        System.out.println("\nEnter new player info:");
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Age: ");
        int age = sc.nextInt(); sc.nextLine();
        System.out.print("Sport name: ");
        String sportName = sc.nextLine();
        System.out.print("Players required for that sport: ");
        int num = sc.nextInt(); sc.nextLine();
        System.out.print("Club name: ");
        String clubName = sc.nextLine();

        club.addPlayer(new Player(sportName, num, name, age, clubName));

        club.displayInfo();
        club.displayAllPlayers();
        club.filterPlayersByAge(20);

        System.out.print("\nEnter player name to search: ");
        String searchName = sc.nextLine();
        club.searchPlayerByName(searchName);

        club.sortPlayersByAge();

        sc.close();
    }
}
