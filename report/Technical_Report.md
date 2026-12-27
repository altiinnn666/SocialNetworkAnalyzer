# Social Network Analyzer — Technical Report

**Course:** Data Structures  
**Academic year:** 2026/2027  
**Student:** Altin Zaimi  
**Instructor:** Asst. Prof. Dr. Afan Hasan  
**Programming language:** Java  
**Project:** Social Network Analyzer

## 1. Introduction and Project Objectives

This project models a social network as an undirected graph. Its main objectives are to manage users and friendships, answer connection queries, find paths between users, and identify separate communities.

The project also compares Breadth-First Search (BFS) and Depth-First Search (DFS) in terms of execution time, path length, and computational complexity.

## 2. Problem Definition

Each user is represented by a vertex, while each friendship is represented by an undirected edge connecting two vertices.

The application provides functionality for identifying direct friends, mutual friends, friendship paths, and connected communities.

## 3. Functional Requirements

1. Add and remove users.
2. Create and remove friendships.
3. Display registered users.
4. Display direct friends.
5. Find mutual friends.
6. Find the shortest connection path using BFS.
7. Find a connection path using DFS.
8. Identify separate communities.
9. Display network statistics.
10. Calculate degrees of separation.

## 4. System Design and UML Class Diagram

The application follows an object-oriented design.

| Class | Responsibility |
|---|---|
| Main | Console interface and menu |
| Network | Graph management and algorithms |
| User | Represents an individual user |
| Friendship | Represents a connection between users |
| benchmark | Measures algorithm performance |

```mermaid
classDiagram
    class Main
    class Network {
        +addUser(name)
        +removeUser(name)
        +addFriendship(a,b)
        +removeFriendship(a,b)
        +getFriends(name)
        +mutualFriends(a,b)
        +bfsPath(a,b)
        +dfsPath(a,b)
        +communities()
    }
    class User {
        -String name
        +getName()
    }
    class Friendship {
        -String first
        -String second
        +connects(a,b)
    }
    class benchmark
    Main --> Network
    benchmark --> Network
    Network o-- User
    Network o-- Friendship
```

## 5. Selected Algorithms and Data Structures

- **Graph (algs4):** Represents the undirected social network.
- **SeparateChainingHashST (algs4):** Maps normalized user names to vertex indices.
- **CC (algs4):** Identifies connected components and communities.
- **BFS:** Uses a FIFO queue and visited array to find a shortest path.
- **DFS:** Uses a stack and visited array to discover a connection path.

BFS and DFS are implemented directly within the project rather than using the corresponding library traversal classes.

## 6. Implementation Details

The application was developed using Java 17 and IntelliJ IDEA on Windows.

The Princeton algs4 library provides graph-related data structures.

The application validates menu choices, handles invalid user names, and prevents duplicate users and friendships.

The original dataset contains:

- 30 users
- 66 undirected friendships

The graph is rebuilt when necessary to maintain consistency between the stored users and friendships.

## 7. Algorithm Comparison and Complexity Analysis

| Property | BFS | DFS |
|---|---|---|
| Time complexity | O(V + E) | O(V + E) |
| Auxiliary space | O(V) | O(V) |
| Shortest path guarantee | Yes | No |
| Main data structure | Queue | Stack |
| Traversal strategy | Level by level | Depth first |

BFS guarantees a shortest path in an unweighted graph. DFS discovers a valid path but does not guarantee that it contains the minimum number of edges.

In the manual experiment between User01 and User20, BFS returned a path containing two edges, while DFS returned a path containing seven edges.

## 8. Testing Methodology and Results

Five manual functional tests were performed successfully using IntelliJ IDEA.The automated NetworkTests program was executed successfully.

- Total tests: 10
- Passed: 10
- Failed: 0
- Exit code: 0

All 10 tests passed successfully.

| Test | Actual result | Status |
|---|---|---|
| List users | Registered users displayed | Passed |
| BFS shortest path | User01, User02, User20 | Passed |
| DFS path | Path containing seven edges | Passed |
| Mutual friends | User02 | Passed |
| Network statistics | 30 users and 66 friendships | Passed |

### BFS Result

User01 → User02 → User20

Degrees of separation: 2

### DFS Result

User01 → User30 → User29 → User28 → User27 → User26 → User19 → User20

Degrees of separation: 7

### Mutual Friends

User01 and User20 have User02 as a mutual friend.

The application also terminated successfully with exit code 0.

## 9. Performance Evaluation

The benchmark was executed using Java 17 on Windows through IntelliJ IDEA.

Four synthetic networks were generated with 30, 100, 300, and 1,000 vertices. Each generated network had an average vertex degree of four.

For each network size, both algorithms used the same graph, source vertex, and target vertex.

The benchmark performed 20 warm-up trials and 100 timed trials for each algorithm. Execution time was measured using System.nanoTime() and converted to average milliseconds.

### Measured Results

| Vertices (V) | Edges (E) | BFS average (ms) | DFS average (ms) |
|---:|---:|---:|---:|
| 30 | 60 | 0.030683 | 0.014800 |
| 100 | 200 | 0.017652 | 0.021696 |
| 300 | 600 | 0.043697 | 0.019477 |
| 1000 | 2000 | 0.117607 | 0.201729 |

### Performance Analysis

DFS was faster in the experiments with 30 and 300 vertices, while BFS was faster with 100 and 1,000 vertices.

Both algorithms have a worst-case time complexity of O(V + E).

The measured execution times generally increased for larger networks, although the results were not strictly monotonic.

Differences in execution time can be influenced by graph structure, traversal order, JVM optimization, and system load.

The results do not demonstrate that either algorithm is universally faster. However, BFS remains preferable when finding a shortest path is the primary objective.

## 10. Conclusion and Possible Improvements

The Social Network Analyzer successfully demonstrates the practical application of graph data structures, hash tables, BFS, DFS, and connected-component analysis.

The five manual functional tests passed, and performance measurements were completed for four different network sizes.

The project demonstrates how different traversal strategies can produce different path lengths and execution times.

Possible future improvements include:

- A graphical user interface.
- Database integration.
- Weighted friendships.
- Larger real-world datasets.
- Friend recommendation functionality.
- Interactive graph visualization.

## 11. References

1. Sedgewick, R. and Wayne, K. Algorithms, 4th Edition.
2. Princeton Algorithms, algs4 library and documentation: https://algs4.cs.princeton.edu/code/
3. Data Structures — Individual Term Project, academic year 2026/2027.
4. Oracle Java Documentation: https://docs.oracle.com/en/java/javase/17/
   

## GitHub Repository

https://github.com/altiinnn666/SocialNetworkAnalyzer

