package socialnetwork;

import java.util.*;

public class NetworkTests {
    private static int passed = 0;
    private static void check(boolean condition, String label) {
        if (!condition) throw new AssertionError("FAILED: " + label);
        passed++; System.out.println("PASS: " + label);
    }
    public static void main(String[] args) {
        Network n = new Network();
        check(n.addUser("A"), "add user");
        check(!n.addUser("a"), "duplicate user rejected");
        for (String s : new String[]{"B","C","D","E","F"}) n.addUser(s);
        n.addFriendship("A","B"); n.addFriendship("B","C");
        n.addFriendship("A","D"); n.addFriendship("D","E"); n.addFriendship("E","C");
        check(n.bfsPath("A","C").size() == 3, "BFS finds shortest path");
        check(n.mutualFriends("B","D").contains("A"), "mutual friends shared user");
        n.addFriendship("B","D");
        check(n.mutualFriends("A","C").contains("B"), "mutual friends query");
        check(n.communities().size() == 2, "connected components include isolated F");
        check(n.bfsPath("A","F").isEmpty(), "disconnected vertices return no path");
        check(n.removeFriendship("A","B"), "remove friendship");
        check(n.removeUser("F"), "remove user");
        boolean unknownRejected = false;
        try { n.getFriends("Unknown"); } catch (IllegalArgumentException e) { unknownRejected = true; }
        check(unknownRejected, "unknown user handled");
        System.out.println("All " + passed + " tests passed.");
    }
}
