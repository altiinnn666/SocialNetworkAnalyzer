package socialnetwork;

import edu.princeton.cs.algs4.Graph;
import edu.princeton.cs.algs4.SeparateChainingHashST;
import edu.princeton.cs.algs4.CC;
import java.io.*;
import java.nio.file.*;
import java.util.*;

public class Network {
    private final List<User> users = new ArrayList<>();
    private final List<Friendship> friendships = new ArrayList<>();
    private SeparateChainingHashST<String, Integer> index = new SeparateChainingHashST<>();
    private Graph graph;

    public Network() { rebuild(); }

    public boolean addUser(String name) {
        String clean = validateName(name);
        if (index.contains(clean.toLowerCase())) return false;
        int id = users.size();
        users.add(new User(clean));
        index.put(clean.toLowerCase(), id);
        rebuild();
        return true;
    }

    public boolean removeUser(String name) {
        Integer id = findId(name);
        if (id == null) return false;
        User removed = users.remove((int) id);
        index.delete(removed.getName().toLowerCase());
        friendships.removeIf(f -> f.getFirst().equalsIgnoreCase(name) || f.getSecond().equalsIgnoreCase(name));
        rebuildIndex();
        rebuild();
        return true;
    }

    public boolean addFriendship(String first, String second) {
        requireUser(first); requireUser(second);
        if (first.equalsIgnoreCase(second) || hasFriendship(first, second)) return false;
        friendships.add(new Friendship(first.trim(), second.trim()));
        rebuild();
        return true;
    }

    public boolean removeFriendship(String first, String second) {
        requireUser(first); requireUser(second);
        boolean changed = friendships.removeIf(f -> f.connects(first, second));
        if (changed) rebuild();
        return changed;
    }

    public List<String> getUsers() {
        List<String> result = new ArrayList<>();
        for (User u : users) result.add(u.getName());
        return result;
    }

    public List<String> getFriends(String name) {
        int id = requireUser(name);
        List<String> result = new ArrayList<>();
        for (int v : graph.adj(id)) result.add(users.get(v).getName());
        Collections.sort(result, String.CASE_INSENSITIVE_ORDER);
        return result;
    }

    public List<String> mutualFriends(String first, String second) {
        Set<String> a = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
        a.addAll(getFriends(first));
        List<String> result = new ArrayList<>();
        for (String candidate : getFriends(second)) if (a.contains(candidate)) result.add(candidate);
        return result;
    }

    public List<String> bfsPath(String start, String target) {
        return traversePath(start, target, true);
    }

    public List<String> dfsPath(String start, String target) {
        return traversePath(start, target, false);
    }

    // Independent implementation of BFS / DFS using the adjacency structure from algs4 Graph.
    private List<String> traversePath(String start, String target, boolean breadthFirst) {
        int s = requireUser(start), t = requireUser(target);
        int n = users.size();
        boolean[] marked = new boolean[n];
        int[] edgeTo = new int[n];
        Arrays.fill(edgeTo, -1);
        Deque<Integer> work = new ArrayDeque<>();
        marked[s] = true;
        work.add(s);
        while (!work.isEmpty()) {
            int v = breadthFirst ? work.removeFirst() : work.removeLast();
            if (v == t) break;
            List<Integer> neighbors = new ArrayList<>();
            for (int w : graph.adj(v)) neighbors.add(w);
            // Reverse order makes traversal deterministic with the stack.
            if (!breadthFirst) Collections.reverse(neighbors);
            for (int w : neighbors) {
                if (!marked[w]) {
                    marked[w] = true;
                    edgeTo[w] = v;
                    if (breadthFirst) work.addLast(w); else work.addLast(w);
                }
            }
        }
        if (!marked[t]) return Collections.emptyList();
        LinkedList<String> path = new LinkedList<>();
        for (int x = t; x != -1; x = edgeTo[x]) {
            path.addFirst(users.get(x).getName());
            if (x == s) break;
        }
        return path;
    }

    public List<List<String>> communities() {
        CC cc = new CC(graph);
        Map<Integer, List<String>> groups = new TreeMap<>();
        for (int v = 0; v < users.size(); v++)
            groups.computeIfAbsent(cc.id(v), k -> new ArrayList<>()).add(users.get(v).getName());
        return new ArrayList<>(groups.values());
    }

    public int connectionCount() { return friendships.size(); }
    public int userCount() { return users.size(); }

    public void load(Path file) throws IOException {
        List<String> lines = Files.readAllLines(file);
        users.clear(); friendships.clear(); index = new SeparateChainingHashST<>();
        for (String line : lines) {
            String trimmed = line.trim();
            if (trimmed.isEmpty() || trimmed.startsWith("#")) continue;
            String[] p = trimmed.split(",");
            if (p.length == 1) addUser(p[0].trim());
            else if (p.length == 2) {
                if (!index.contains(p[0].trim().toLowerCase())) addUser(p[0].trim());
                if (!index.contains(p[1].trim().toLowerCase())) addUser(p[1].trim());
                addFriendship(p[0].trim(), p[1].trim());
            } else throw new IOException("Invalid dataset row: " + line);
        }
    }

    private boolean hasFriendship(String a, String b) {
        for (Friendship f : friendships) if (f.connects(a, b)) return true;
        return false;
    }
    private String validateName(String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("User name cannot be empty.");
        return name.trim();
    }
    private Integer findId(String name) {
        if (name == null) return null;
        return index.get(name.trim().toLowerCase());
    }
    private int requireUser(String name) {
        Integer id = findId(name);
        if (id == null) throw new IllegalArgumentException("Unknown user: " + name);
        return id;
    }
    private void rebuildIndex() {
        index = new SeparateChainingHashST<>();
        for (int i = 0; i < users.size(); i++) index.put(users.get(i).getName().toLowerCase(), i);
    }
    private void rebuild() {
        graph = new Graph(users.size());
        for (Friendship f : friendships) {
            Integer a = index.get(f.getFirst().toLowerCase());
            Integer b = index.get(f.getSecond().toLowerCase());
            if (a != null && b != null) graph.addEdge(a, b);
        }
    }
}
