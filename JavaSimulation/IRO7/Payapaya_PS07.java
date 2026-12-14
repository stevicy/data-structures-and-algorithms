import java.util.HashMap;
import java.util.HashSet;
import java.util.ArrayList;
import java.util.Scanner;

class SPP_NetworkMap {
    HashMap<String, HashMap<String, Integer>> spp_networkmap = new HashMap<>();

    void spp_add_connection(String spp_source, String spp_destination, int spp_distance) {

        if (!spp_networkmap.containsKey(spp_source)) spp_networkmap.put(spp_source, new HashMap<>());
        if (!spp_networkmap.containsKey(spp_destination)) spp_networkmap.put(spp_destination, new HashMap<>());

        spp_networkmap.get(spp_source).put(spp_destination, spp_distance);
        spp_networkmap.get(spp_destination).put(spp_source, spp_distance);
    }

    void spp_view_network() {
        System.out.println("\n========== CABADBARAN CITY RIVER RESIDENT NETWORK ==========");

        for (String spp_place : spp_networkmap.keySet()) {
            System.out.println("\n" + spp_place);
            for (String spp_neighbor : spp_networkmap.get(spp_place).keySet()) {
                System.out.println(" -> " + spp_neighbor + " = " + spp_networkmap.get(spp_place).get(spp_neighbor) + " km");
            }
        }
    }

    void spp_bfs(String spp_start) {

        if (!spp_networkmap.containsKey(spp_start)) {
            System.out.println("Location not found.");
            return;
        }

        ArrayList<String> spp_queue = new ArrayList<>();
        HashSet<String> spp_visited = new HashSet<>();

        spp_queue.add(spp_start);
        spp_visited.add(spp_start);

        System.out.println("\n=== BFS TRAVERSAL ===");

        while (!spp_queue.isEmpty()) {

            String spp_current = spp_queue.remove(0);
            System.out.println("Visited: " + spp_current);

            for (String spp_neighbor : spp_networkmap.get(spp_current).keySet()) {
                if (!spp_visited.contains(spp_neighbor)) {
                    spp_visited.add(spp_neighbor);
                    spp_queue.add(spp_neighbor);
                }
            }
        }
    }


    void spp_dijkstra(String spp_start, String spp_target) {

        if (!spp_networkmap.containsKey(spp_start) || !spp_networkmap.containsKey(spp_target)) {
            System.out.println("Invalid Location.");
            return;
        }

        HashMap<String, Integer> spp_distance = new HashMap<>();
        HashSet<String> spp_visited = new HashSet<>();

        for (String spp_place : spp_networkmap.keySet())
            spp_distance.put(spp_place, Integer.MAX_VALUE);

        spp_distance.put(spp_start, 0);

        ArrayList<String> spp_unvisited = new ArrayList<>(spp_networkmap.keySet());

        while (!spp_unvisited.isEmpty()) {

            String spp_current = null;
            int spp_smallest = Integer.MAX_VALUE;

            for (String spp_place : spp_unvisited) {
                if (spp_distance.get(spp_place) < spp_smallest) {
                    spp_smallest = spp_distance.get(spp_place);
                    spp_current = spp_place;
            }
        }

            if (spp_current == null) break;

            spp_unvisited.remove(spp_current);
            spp_visited.add(spp_current);

            for (String spp_neighbor : spp_networkmap.get(spp_current).keySet()) {

                int spp_new_distance = spp_distance.get(spp_current) + spp_networkmap.get(spp_current).get(spp_neighbor);

                if (spp_new_distance < spp_distance.get(spp_neighbor)) {
                    spp_distance.put(spp_neighbor, spp_new_distance);
                }
            }
        }

        System.out.println("\n=== SHORTEST PATH ===");
        System.out.println("Start: " + spp_start);
        System.out.println("Target: " + spp_target);
        System.out.println("Distance: " + spp_distance.get(spp_target) + " km");
    }
}

// ================= MAIN =================
public class Payapaya_PS07 {
    public static void main(String[] args) {
        Scanner spp_scanner = new Scanner(System.in);
        SPP_NetworkMap spp_data = new SPP_NetworkMap();

        // Cabadbaran City River Resident Connections
        spp_data.spp_add_connection("Kauswagan", "Poblacion 2", 2);
        spp_data.spp_add_connection("Poblacion 2", "Poblacion 3", 1);
        spp_data.spp_add_connection("Poblacion 3", "Tolosa-Bliss", 2);
        spp_data.spp_add_connection("Tolosa-Bliss", "Poblacion 6", 3);
        spp_data.spp_add_connection("Poblacion 6", "Poblacion 7", 1);
        spp_data.spp_add_connection("Poblacion 7", "Poblacion 9", 3);

        while (true) {
            System.out.println("\n========== CABADBARAN RIVER RESIDENT GRAPH SIMULATOR ==========");
            System.out.println("[1] View Network");
            System.out.println("[2] Add Connection");
            System.out.println("[3] BFS Traversal");
            System.out.println("[4] Shortest Path");
            System.out.println("[5] Exit");
            System.out.print("Choice: ");
            String spp_choice = spp_scanner.nextLine();

            if (spp_choice.equals("1")) {
                spp_data.spp_view_network();
            } else if (spp_choice.equals("2")) {  
                System.out.print("Source: ");
                String spp_source = spp_scanner.nextLine();

                System.out.print("Destination: ");
                String spp_destination = spp_scanner.nextLine();

                System.out.print("Distance: ");
                int spp_distance = Integer.parseInt(spp_scanner.nextLine());

                spp_data.spp_add_connection(spp_source, spp_destination, spp_distance);

                System.out.println("Connection Added.");
            } else if (spp_choice.equals("3")) {
                System.out.print("Starting Location: ");
                String spp_start = spp_scanner.nextLine();

                spp_data.spp_bfs(spp_start);
            } else if (spp_choice.equals("4")) {
                System.out.print("Start Location: ");
                String spp_start = spp_scanner.nextLine();

                System.out.print("Target Location: ");
                String spp_target = spp_scanner.nextLine();

                spp_data.spp_dijkstra(spp_start, spp_target);
            } else if (spp_choice.equals("5")) {
                System.out.println("\n=== Program Ended.===");
                break;
            } else {
                System.out.println("Invalid Choice.");
            }
        }
        spp_scanner.close();
    }
}