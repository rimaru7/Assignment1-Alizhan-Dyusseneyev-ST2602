public class Main {
    public static void main(String[] args) {
        Sport basketball = new Sport("Basketball", "Team", true);
        Sport basketballCopy = new Sport("Basketball", "Team", true);
        Sport swimming = new Sport("Swimming", "Individual", true);

        Athlete athlete1 = new Athlete("Dias Nurpeisov", 21, basketball, 84.5);
        Athlete athlete2 = new Athlete("Dias Nurpeisov", 21, basketball, 84.5);
        Athlete athlete3 = new Athlete("Amina Sarsenova", 19, swimming, 91.0);

        athlete1.train(3.5);
        athlete2.setRating(88.0); // выравниваем рейтинг для демонстрации equals

        SportsClub clubA = new SportsClub("Nomad Athletics", "Astana", 100);
        SportsClub clubB = new SportsClub("Nomad Athletics", "Astana", 100);

        clubA.addAthlete(athlete1);
        clubA.addAthlete(athlete3);

        System.out.println("=== Objects Output ===");
        System.out.println(basketball.getInfo());
        System.out.println(athlete1);
        System.out.println(athlete3);
        System.out.println(clubA);

        System.out.println("\n=== Comparisons ===");
        System.out.println("basketball.equals(basketballCopy): " + basketball.equals(basketballCopy));
        System.out.println("basketball == basketballCopy: " + (basketball == basketballCopy));
        System.out.println("athlete1.equals(athlete2): " + athlete1.equals(athlete2));
        System.out.println("athlete1 rating > athlete3 rating: " + (athlete1.getRating() > athlete3.getRating()));
        System.out.println("clubA.equals(clubB): " + clubA.equals(clubB));
        System.out.println("clubA members count: " + clubA.getMemberCount());
    }
}