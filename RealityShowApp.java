import java.util.*;
import java.time.LocalDate;

public class RealityShowApp {
    // Models
    private static class User {
        String username;
        String password;

        User(String u, String p) {
            this.username = u;
            this.password = p;
        }
    }

    private static class Contestant {
        String name;
        int votes;
        double performanceScore;
        boolean eliminated = false;
        LocalDate eliminationDate;

        Contestant(String name, double score) {
            this.name = name;
            this.performanceScore = score;
            this.votes = 0;
        }

        @Override
        public String toString() {
            return name + " | Votes: " + votes + " | Score: " + performanceScore +
                    (eliminated ? " | ELIMINATED on " + eliminationDate : "");
        }
    }

    private static class RealityShow {
        String name;
        List<Contestant> contestants = new ArrayList<>();

        RealityShow(String name) {
            this.name = name;
        }

        void addContestant(Contestant c) {
            contestants.add(c);
        }

        List<Contestant> getEliminatedContestants() {
            List<Contestant> eliminated = new ArrayList<>();
            for (Contestant c : contestants) {
                if (c.eliminated) eliminated.add(c);
            }
            return eliminated;
        }

        void eliminateLowestVoted() {
            Contestant toEliminate = null;
            for (Contestant c : contestants) {
                if (!c.eliminated) {
                    if (toEliminate == null || c.votes < toEliminate.votes) {
                        toEliminate = c;
                    }
                }
            }
            if (toEliminate != null) {
                toEliminate.eliminated = true;
                toEliminate.eliminationDate = LocalDate.now();
                System.out.println(toEliminate.name + " has been eliminated this week.");
            }
        }

        void showInsights() {
            for (Contestant c : contestants) {
                System.out.println(c.name + " -> Votes: " + c.votes + " | Performance Score: " + c.performanceScore);
            }
        }
    }

    // Demo users
    private static final Map<String, User> users = new HashMap<>();
    private static final List<RealityShow> shows = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        seedData();

        System.out.println("=== Welcome to the Reality Show Voting System ===");
        User currentUser = login();

        System.out.println("Logged in user: " + currentUser.username);

        RealityShow selectedShow = chooseShow();
        boolean exit = false;

        while (!exit) {
            System.out.println("\n1. View Contestants");
            System.out.println("2. Vote for Contestant");
            System.out.println("3. Sort Contestants by Votes");
            System.out.println("4. Sort Contestants by Performance");
            System.out.println("5. Weekly Elimination");
            System.out.println("6. View Eliminated Contestants");
            System.out.println("7. Vote to Bring Back a Contestant");
            System.out.println("8. View Insights");
            System.out.println("9. Exit");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> viewContestants(selectedShow);
                case 2 -> voteContestant(selectedShow);
                case 3 -> sortContestants(selectedShow, "votes");
                case 4 -> sortContestants(selectedShow, "performance");
                case 5 -> selectedShow.eliminateLowestVoted();
                case 6 -> viewEliminated(selectedShow);
                case 7 -> voteWildcard(selectedShow);
                case 8 -> selectedShow.showInsights();
                case 9 -> exit = true;
                default -> System.out.println("Invalid choice.");
            }
        }

        System.out.println("Thank you for using the app!");
    }

    private static void seedData() {
        users.put("alice", new User("alice", "pass123"));
        users.put("bob", new User("bob", "1234"));

        RealityShow show1 = new RealityShow("Dance Battle");
        show1.addContestant(new Contestant("Liam", 8.5));
        show1.addContestant(new Contestant("Emma", 9.0));
        show1.addContestant(new Contestant("Noah", 7.8));

        RealityShow show2 = new RealityShow("Singing Stars");
        show2.addContestant(new Contestant("Olivia", 9.2));
        show2.addContestant(new Contestant("Mason", 8.1));
        show2.addContestant(new Contestant("Ava", 8.7));

        shows.add(show1);
        shows.add(show2);
    }

    private static User login() {
        while (true) {
            System.out.print("Enter username: ");
            String u = scanner.nextLine();
            System.out.print("Enter password: ");
            String p = scanner.nextLine();

            if (users.containsKey(u) && users.get(u).password.equals(p)) {
                System.out.println("Login successful. Welcome, " + u + "!");
                return users.get(u);
            } else {
                System.out.println("Invalid credentials. Try again.");
            }
        }
    }

    private static RealityShow chooseShow() {
        System.out.println("Available Reality Shows:");
        for (int i = 0; i < shows.size(); i++) {
            System.out.println((i + 1) + ". " + shows.get(i).name);
        }
        System.out.print("Select a show: ");
        int idx = scanner.nextInt() - 1;
        scanner.nextLine();
        return shows.get(idx);
    }

    private static void viewContestants(RealityShow show) {
        System.out.println("\n--- Contestants ---");
        for (Contestant c : show.contestants) {
            System.out.println(c);
        }
    }

    private static void voteContestant(RealityShow show) {
        viewContestants(show);
        System.out.print("Enter contestant name to vote: ");
        String name = scanner.nextLine();
        for (Contestant c : show.contestants) {
            if (c.name.equalsIgnoreCase(name) && !c.eliminated) {
                c.votes++;
                System.out.println("Voted for " + c.name);
                return;
            }
        }
        System.out.println("Invalid name or contestant is eliminated.");
    }

    private static void sortContestants(RealityShow show, String by) {
        List<Contestant> list = new ArrayList<>(show.contestants);
        list.removeIf(c -> c.eliminated);
        if (by.equals("votes")) {
            list.sort((a, b) -> Integer.compare(b.votes, a.votes));
        } else {
            list.sort((a, b) -> Double.compare(b.performanceScore, a.performanceScore));
        }
        System.out.println("\nSorted Contestants by " + by + ":");
        for (Contestant c : list) {
            System.out.println(c);
        }
    }

    private static void viewEliminated(RealityShow show) {
        System.out.println("\n--- Eliminated Contestants ---");
        for (Contestant c : show.getEliminatedContestants()) {
            System.out.println(c);
        }
    }

    private static void voteWildcard(RealityShow show) {
        List<Contestant> eliminated = show.getEliminatedContestants();
        if (eliminated.isEmpty()) {
            System.out.println("No contestants eliminated yet.");
            return;
        }

        System.out.println("Eliminated contestants:");
        for (int i = 0; i < eliminated.size(); i++) {
            System.out.println((i + 1) + ". " + eliminated.get(i).name);
        }

        System.out.print("Select contestant to bring back: ");
        int choice = scanner.nextInt() - 1;
        scanner.nextLine();

        Contestant c = eliminated.get(choice);
        if (c.eliminated && c.eliminationDate.isBefore(LocalDate.now().minusDays(30))) {
            c.eliminated = false;
            c.eliminationDate = null;
            System.out.println(c.name + " has been brought back to the show!");
        } else {
            System.out.println("Contestant is not eligible to be brought back yet (30-day wait required).");
        }
    }
}
