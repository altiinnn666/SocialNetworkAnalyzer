package socialnetwork;

public class Friendship {
    private final String first;
    private final String second;
    public Friendship(String first, String second) {
        if (first.equalsIgnoreCase(second)) throw new IllegalArgumentException("A user cannot be friends with themselves.");
        this.first = first; this.second = second;
    }
    public String getFirst() { return first; }
    public String getSecond() { return second; }
    public boolean connects(String a, String b) {
        return (first.equalsIgnoreCase(a) && second.equalsIgnoreCase(b))
            || (first.equalsIgnoreCase(b) && second.equalsIgnoreCase(a));
    }
}
