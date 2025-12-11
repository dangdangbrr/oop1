public class Main {
    public static void main(String[] args) {
        Sport football = new Sport("Football", 11);
        Sport basketball = new Sport("Basketball", 5);

        Player player1 = new Player("Raiymbek", 19, football);
        Player player2 = new Player("Amir", 22, basketball);

        SportsClub club = new SportsClub("Eagle Club", "Petropavlovsk");

        // Output
        club.displayInfo();
        player1.displayInfo();
        player2.displayInfo();

        // Compare players
        if (player1.getSport().getName().equals(player2.getSport().getName())) {
            System.out.println("Both players play the same sport.");
        } else {
            System.out.println("Players play different sports.");
        }
    }
}
