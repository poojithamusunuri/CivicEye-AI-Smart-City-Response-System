import java.util.*;

public class CivicEyeGraph {

    static final int V = 6;

    int minKey(int[] key,
               boolean[] mstSet) {

        int min = Integer.MAX_VALUE;
        int minIndex = -1;

        for (int v = 0; v < V; v++) {

            if (!mstSet[v] &&
                    key[v] < min) {

                min = key[v];
                minIndex = v;
            }
        }

        return minIndex;
    }

    void printMST(int[] parent,
                  int[][] graph) {

        int totalCost = 0;

        System.out.println(
                "===================================================");

        System.out.println(
                "     MINIMUM SPANNING TREE (MST)");

        System.out.println(
                "===================================================");

        System.out.println();

        System.out.println(
                "Selected Surveillance Connections:");

        System.out.println();

        for (int i = 1; i < V; i++) {

            System.out.println(
                    "Zone "
                            + parent[i]
                            + " ---> Zone "
                            + i
                            + "    Cost = "
                            + graph[i][parent[i]]);

            totalCost += graph[i][parent[i]];
        }

        System.out.println();

        System.out.println(
                "Total Minimum Infrastructure Cost = "
                        + totalCost);
    }

    void primMST(int[][] graph) {

        int[] parent = new int[V];

        int[] key = new int[V];

        boolean[] mstSet =
                new boolean[V];

        for (int i = 0; i < V; i++) {

            key[i] = Integer.MAX_VALUE;

            mstSet[i] = false;
        }

        key[0] = 0;

        parent[0] = -1;

        for (int count = 0;
             count < V - 1;
             count++) {

            int u =
                    minKey(key, mstSet);

            mstSet[u] = true;

            for (int v = 0; v < V; v++) {

                if (graph[u][v] != 0 &&
                        !mstSet[v] &&
                        graph[u][v] < key[v]) {

                    parent[v] = u;

                    key[v] = graph[u][v];
                }
            }
        }

        printMST(parent, graph);
    }

    public static void main(String[] args) {

        CivicEyeGraph mst =
                new CivicEyeGraph();

        // Smart city surveillance network

        int[][] graph = {

                {0, 4, 2, 0, 0, 0},

                {4, 0, 1, 5, 0, 0},

                {2, 1, 0, 8, 10, 0},

                {0, 5, 8, 0, 2, 6},

                {0, 0, 10, 2, 0, 3},

                {0, 0, 0, 6, 3, 0}
        };

        System.out.println();

        System.out.println(
                "===================================================");

        System.out.println(
                "   CIVICEYE SURVEILLANCE NETWORK SYSTEM");

        System.out.println(
                "===================================================");

        System.out.println();

        System.out.println(
                "SMART CITY MONITORING ZONES");

        System.out.println();

        System.out.println(
                "Zone 0 -> Central Emergency Control");

        System.out.println(
                "Zone 1 -> Traffic Monitoring Unit");

        System.out.println(
                "Zone 2 -> CCTV Surveillance Hub");

        System.out.println(
                "Zone 3 -> Fire Response Station");

        System.out.println(
                "Zone 4 -> Medical Emergency Center");

        System.out.println(
                "Zone 5 -> Disaster Management Unit");

        System.out.println();

        System.out.println(
                "===================================================");

        System.out.println(
                "    CITY NETWORK INFRASTRUCTURE GRAPH");

        System.out.println(
                "===================================================");

        System.out.println();

        System.out.println(
                "          (0)");

        System.out.println(
                "         /   \\");

        System.out.println(
                "      4 /     \\ 2");

        System.out.println(
                "       /       \\");

        System.out.println(
                "     (1)---1---(2)");

        System.out.println(
                "      |  \\       \\");

        System.out.println(
                "    5 |   \\8      \\10");

        System.out.println(
                "      |    \\       \\");

        System.out.println(
                "     (3)---2---(4)");

        System.out.println(
                "        \\       /");

        System.out.println(
                "         \\6   /3");

        System.out.println(
                "          \\  /");

        System.out.println(
                "           (5)");

        System.out.println();

        System.out.println(
                "Running Prim's Algorithm for");

        System.out.println(
                "Minimum Infrastructure Planning...");

        System.out.println();

        mst.primMST(graph);

        System.out.println();

        System.out.println(
                "===================================================");

        System.out.println(
                "        TIME COMPLEXITY ANALYSIS");

        System.out.println(
                "===================================================");

        System.out.println();

        System.out.println(
                "Prim's Algorithm -> O(V²)");

        System.out.println(
                "Space Complexity -> O(V²)");

        System.out.println();

        System.out.println(
                "Efficient for smart city surveillance");

        System.out.println(
                "network optimization and");

        System.out.println(
                "minimum-cost infrastructure planning.");
    }
}
