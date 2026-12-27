package socialnetwork;

import java.nio.file.Path;
import java.util.*;

public class Main {
    private static final Scanner IN = new Scanner(System.in);
    private static final Network network = new Network();

    public static void main(String[] args) {
        try {
            Path data = args.length > 0 ? Path.of(args[0]) : Path.of("data", "network.csv");
            network.load(data);
            System.out.println("Social Network Analyzer loaded: " + network.userCount() + " users, "
                    + network.connectionCount() + " friendships.");
        } catch (Exception e) {
            System.out.println("Dataset could not be loaded: " + e.getMessage());
        }
        boolean running = true;
        while (running) {
            menu();
            String choice = IN.nextLine().trim();
            try {
                switch (choice) {
                    case "1" -> System.out.println("Users: " + network.getUsers());
                    case "2" -> addUser();
                    case "3" -> removeUser();
                    case "4" -> addFriend();
                    case "5" -> removeFriend();
                    case "6" -> showFriends();
                    case "7" -> mutualFriends();
                    case "8" -> pathQuery(true);
                    case "9" -> pathQuery(false);
                    case "10" -> showCommunities();
                    case "11" -> System.out.println("Users: " + network.userCount()
                            + " | Friendships: " + network.connectionCount());
                    case "0" -> running = false;
                    default -> System.out.println("Invalid option. Choose 0-11.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        System.out.println("Goodbye.");
    }

    private static void menu() {
        System.out.println("\n=== SOCIAL NETWORK ANALYZER ===");
        System.out.println("1. List users             7. Find mutual friends");
        System.out.println("2. Add user               8. Shortest path (BFS)");
        System.out.println("3. Remove user            9. Path (DFS)");
        System.out.println("4. Add friendship        10. Show communities");
        System.out.println("5. Remove friendship     11. Network statistics");
        System.out.println("6. Show direct friends    0. Exit");
        System.out.print("Select: ");
    }
    private static void addUser() {
        System.out.print("User name: ");
        System.out.println(network.addUser(IN.nextLine()) ? "User added." : "User already exists.");
    }
    private static void removeUser() {
        System.out.print("User name: ");
        System.out.println(network.removeUser(IN.nextLine()) ? "User removed." : "User not found.");
    }
    private static void addFriend() {
        System.out.print("First user: "); String a = IN.nextLine();
        System.out.print("Second user: "); String b = IN.nextLine();
        System.out.println(network.addFriendship(a, b) ? "Friendship added." : "Friendship already exists or is invalid.");
    }
    private static void removeFriend() {
        System.out.print("First user: "); String a = IN.nextLine();
        System.out.print("Second user: "); String b = IN.nextLine();
        System.out.println(network.removeFriendship(a, b) ? "Friendship removed." : "Friendship not found.");
    }
    private static void showFriends() {
        System.out.print("User: ");
        System.out.println("Direct friends: " + network.getFriends(IN.nextLine()));
    }
    private static void mutualFriends() {
        System.out.print("First user: "); String a = IN.nextLine();
        System.out.print("Second user: "); String b = IN.nextLine();
        System.out.println("Mutual friends: " + network.mutualFriends(a, b));
    }
    private static void pathQuery(boolean bfs) {
        System.out.print("Start user: "); String a = IN.nextLine();
        System.out.print("Target user: "); String b = IN.nextLine();
        List<String> path = bfs ? network.bfsPath(a, b) : network.dfsPath(a, b);
        if (path.isEmpty()) System.out.println("No connection path exists.");
        else System.out.println((bfs ? "BFS shortest path: " : "DFS path: ") + path
                + " | degrees of separation: " + (path.size() - 1));
    }
    private static void showCommunities() {
        int i = 1;
        for (List<String> group : network.communities())
            System.out.println("Community " + i++ + " (" + group.size() + "): " + group);
    }
}
