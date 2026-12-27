# Social Network Analyzer

**Course:** Data Structures | **Project:** Social Network Analyzer | **Language:** Java 17

## Features
- Add/remove users and friendships.
- List direct friends and mutual friends.
- Find a shortest friendship chain using BFS.
- Find a DFS traversal path for comparison.
- Detect separate communities using connected components.
- Load a simulated dataset from `data/network.csv` (30 users and at least 60 friendships).

## Data structures and algorithms
- Princeton `Graph`: undirected friendship graph.
- Princeton `SeparateChainingHashST`: maps lower-case user names to vertex indices.
- Princeton `CC`: identifies connected components.
- Student implementation: BFS and DFS path search in `Network.java`.
- Comparison: BFS vs DFS on identical start/target pairs.

## Requirements
- JDK 17+
- Maven 3.8+
- Princeton algs4 dependency (declared in `pom.xml`).

## Run in IntelliJ IDEA
1. Open the folder containing `pom.xml` as a Maven project.
2. Allow Maven to load the `algs4` dependency.
3. Open `socialnetwork.Main` and run it.
4. The default dataset path is `data/network.csv`.

Or use a terminal:
```bash
mvn compile
mvn exec:java -Dexec.mainClass=socialnetwork.Main
```
If Maven does not recognize the main class plugin, run `socialnetwork.Main` from IntelliJ.

## Run tests
The test runner is dependency-free apart from the project classes:
```bash


mvn test-compile
java -cp "target/classes;target/test-classes;lib/algs4.jar" socialnetwork.NetworkTests
On Windows, replace `:` in the classpath with `;`.

## Dataset format
Each non-comment line contains two comma-separated user names representing one undirected friendship.

## Important
The source code is a starter implementation for individual study. Read it, run all tests, collect your own screenshots and benchmark measurements, and be ready to explain every method during the individual presentation. Do not report benchmark values you have not personally reproduced.


## GitHub Repository

https://github.com/altiinnn666/SocialNetworkAnalyzer
