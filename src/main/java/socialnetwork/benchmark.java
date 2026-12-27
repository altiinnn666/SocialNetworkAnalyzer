package socialnetwork;

public class benchmark {
    public static void main(String[] args) {
        int[] sizes = {30, 100, 300, 1000};

        System.out.println("Java: " + System.getProperty("java.version"));
        System.out.println("OS: " + System.getProperty("os.name"));

        for (int size : sizes) {
            Network network = new Network();

            for (int i = 0; i < size; i++) {
                network.addUser("User" + i);
            }

            for (int i = 0; i < size; i++) {
                network.addFriendship("User" + i,
                        "User" + ((i + 1) % size));
                network.addFriendship("User" + i,
                        "User" + ((i + 2) % size));
            }

            String start = "User0";
            String target = "User" + (size / 2);

            for (int i = 0; i < 20; i++) {
                network.bfsPath(start, target);
                network.dfsPath(start, target);
            }

            long bfs = 0;
            long dfs = 0;

            for (int i = 0; i < 100; i++) {
                long time = System.nanoTime();
                network.bfsPath(start, target);
                bfs += System.nanoTime() - time;

                time = System.nanoTime();
                network.dfsPath(start, target);
                dfs += System.nanoTime() - time;
            }

            System.out.println("\nUsers: " + size);
            System.out.printf("BFS: %.6f ms%n", bfs / 100000000.0);
            System.out.printf("DFS: %.6f ms%n", dfs / 100000000.0);
        }
    }
}