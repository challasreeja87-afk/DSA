import java.util.*;

public class CO3_LogisticsGraph {

    static ArrayList<Integer>[] graph;
    static int vertices = 6;

    static void bfs(int start) {

        boolean[] visited = new boolean[vertices];

        Queue<Integer> q = new LinkedList<>();

        visited[start] = true;
        q.add(start);

        System.out.print("BFS Traversal: ");

        while (!q.isEmpty()) {

            int node = q.poll();

            System.out.print(node + " ");

            for (int next : graph[node]) {

                if (!visited[next]) {

                    visited[next] = true;
                    q.add(next);
                }
            }
        }

        System.out.println();
    }

    static void dfs(int node, boolean[] visited) {

        visited[node] = true;

        System.out.print(node + " ");

        for (int next : graph[node]) {

            if (!visited[next]) {
                dfs(next, visited);
            }
        }
    }

    static boolean detectCycle(int node, boolean[] visited, boolean[] recStack) {

        visited[node] = true;
        recStack[node] = true;

        for (int next : graph[node]) {

            if (!visited[next] && detectCycle(next, visited, recStack))
                return true;

            else if (recStack[next])
                return true;
        }

        recStack[node] = false;

        return false;
    }

    public static void main(String[] args) {

        graph = new ArrayList[vertices];

        for (int i = 0; i < vertices; i++) {
            graph[i] = new ArrayList<>();
        }

        graph[0].add(1);
        graph[0].add(2);
        graph[1].add(3);
        graph[2].add(4);
        graph[4].add(5);

        // Add this edge to create cycle
        graph[5].add(1);

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter starting node: ");

        int start = sc.nextInt();

        bfs(start);

        System.out.print("DFS Traversal: ");

        boolean[] visited = new boolean[vertices];

        dfs(start, visited);

        System.out.println();

        boolean cycle = detectCycle(0,
                new boolean[vertices],
                new boolean[vertices]);

        if (cycle)
            System.out.println("Cycle Detected in Logistics Network");
        else
            System.out.println("No Cycle Detected");

        sc.close();
    }
}