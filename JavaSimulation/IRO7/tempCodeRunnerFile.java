import java.util.HashMap;
import java.util.HashSet;
import java.util.ArrayList;
import java.util.Scanner;


class SPP_Graph {

    HashMap<String, HashMap<String, Integer>> spp_graph = new HashMap<>();

    // ADD CONNECTION
    void spp_add_connection(String a, String b, int w) {

        if (!spp_graph.containsKey(a)) spp_graph.put(a, new HashMap<>());
        if (!spp_graph.containsKey(b)) spp_graph.put(b, new HashMap<>());

        spp_graph.get(a).put(b, w);
        spp_graph.get(b).put(a, w);
    }

    // VIEW NETWORK
    void spp_view_network() {
        System.out.println("\n=== CABADBARAN POBLACION NETWORK ===");
        for (String n : spp_graph.keySet()) {
            System.out.println("\n" + n);
            for (String v : spp_graph.get(n).keySet()) {
                System.out.println(" -> " + v + " = " + spp_graph.get(n).get(v) + " km");
            }
        }
    }

    // BFS (NO QUEUE CLASS, ARRAYLIST ONLY)
    void spp_bfs(String start) {

        if (!spp_graph.containsKey(start)) {
            System.out.println("Location not found.");
            return;
        }

        ArrayList<String> spp_queue = new ArrayList<>();
        HashSet<String> spp_visited = new HashSet<>();

        spp_queue.add(start);
        spp_visited.add(start);

        System.out.println("\n=== BFS TRAVERSAL ===");

        while (!spp_queue.isEmpty()) {

            String curr = spp_queue.remove(0);
            System.out.println("Visited: " + curr);

            for (String n : spp_graph.get(curr).keySet()) {
                if (!spp_visited.contains(n)) {
                    spp_queue.add(n);
                    spp_visited.add(n);
                }
            }
        }
    }

    // DIJKSTRA (NO HEAP / PRIORITY QUEUE)
    void spp_dijkstra(String start, String target) {

        if (!spp_graph.containsKey(start) || !spp_graph.containsKey(target)) {
            System.out.println("Invalid location.");
            return;
        }

        HashMap<String, Integer> spp_dist = new HashMap<>();
        HashSet<String> spp_visited = new HashSet<>();

        for (String n : spp_graph.keySet())
            spp_dist.put(n, Integer.MAX_VALUE);

        spp_dist.put(start, 0);

        while (spp_visited.size() < spp_graph.size()) {

            String curr = null;
            int min = Integer.MAX_VALUE;

            for (String n : spp_graph.keySet()) {
                if (!spp_visited.contains(n) && spp_dist.get(n) < min) {
                    min = spp_dist.get(n);
                    curr = n;
                }
            }

            if (curr == null) break;
            spp_visited.add(curr);

            for (String n : spp_graph.get(curr).keySet()) {

                int newDist = spp_dist.get(curr) + spp_graph.get(curr).get(n);

                if (newDist < spp_dist.get(n)) {
                    spp_dist.put(n, newDist);
                }
            }
        }

        System.out.println("\n=== SHORTEST PATH ===");
        System.out.println("Start: " + start);
        System.out.println("Target: " + target);
        System.out.println("Distance: " + spp_dist.get(target) + " km");
    }
}

// ================= MAIN =================
public class Payapaya_PS07 {

    public static void main(String[] args) {

        Scanner spp_scanner = new Scanner(System.in);
        SPP_Graph spp_data = new SPP_Graph();

        // 12 POBLACION (Cabadbaran City Theme)
        spp_data.spp_add_connection("Poblacion 1", "Poblacion 2", 1);
        spp_data.spp_add_connection("Poblacion 2", "Poblacion 3", 1);
        spp_data.spp_add_connection("Poblacion 3", "Poblacion 4", 2);
        spp_data.spp_add_connection("Poblacion 4", "Poblacion 5", 2);
        spp_data.spp_add_connection("Poblacion 5", "Poblacion 6", 3);
        spp_data.spp_add_connection("Poblacion 6", "Poblacion 7", 2);
        spp_data.spp_add_connection("Poblacion 7", "Poblacion 8", 3);
        spp_data.spp_add_connection("Poblacion 8", "Poblacion 9", 4);
        spp_data.spp_add_connection("Poblacion 9", "Poblacion 10", 3);
        spp_data.spp_add_connection("Poblacion 10", "Poblacion 11", 2);
        spp_data.spp_add_connection("Poblacion 11", "Poblacion 12", 3);

        while (true) {

            System.out.println("\n=== CABADBARAN GRAPH SIMULATOR ===");
            System.out.println("[1] View Network");
            System.out.println("[2] BFS Traversal");
            System.out.println("[3] Dijkstra Shortest Path");
            System.out.println("[4] Add Connection");
            System.out.println("[5] Exit");

            String spp_choice = spp_scanner.nextLine();

            if (spp_choice.equals("1")) {
                spp_data.spp_view_network();
            }

            else if (spp_choice.equals("2")) {
                System.out.print("Start: ");
                String start = spp_scanner.nextLine();
                spp_data.spp_bfs(start);
            }

            else if (spp_choice.equals("3")) {
                System.out.print("Start: ");
                String s = spp_scanner.nextLine();
                System.out.print("Target: ");
                String t = spp_scanner.nextLine();
                spp_data.spp_dijkstra(s, t);
            }

            else if (spp_choice.equals("4")) {
                System.out.print("Source: ");
                String a = spp_scanner.nextLine();
                System.out.print("Destination: ");
                String b = spp_scanner.nextLine();
                System.out.print("Distance: ");
                int w = Integer.parseInt(spp_scanner.nextLine());

                spp_data.spp_add_connection(a, b, w);
                System.out.println("Added.");
            }

            else if (spp_choice.equals("5")) {
                break;
            }

            else {
                System.out.println("Invalid.");
            }
        }
    }
}