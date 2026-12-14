import java.util.ArrayList;
import java.util.Scanner;
public class Payapaya_PS08 {
    static class SPP_Valuable {
        String spp_name;
        double spp_weight;
        double spp_value;
        double spp_ratio;

        public SPP_Valuable(String spp_name, double spp_weight, double spp_value) {
            this.spp_name = spp_name;
            this.spp_weight = spp_weight;
            this.spp_value = spp_value;

            this.spp_ratio = (spp_weight > 0) ? (spp_value / spp_weight) : 0;
        }
        public String toString() {
            return spp_name +
                    " | Weight: " + spp_weight +
                    " | Value: " + spp_value +
                    " | Ratio: " + String.format("%.2f", spp_ratio);
        }
    }

    public static void spp_display_inventory(ArrayList<SPP_Valuable> spp_inventory) {
        System.out.println("\n========== CLOTHES INVENTORY ==========");

        for (SPP_Valuable spp_item : spp_inventory) {
            System.out.println(spp_item);
        }
    }

    public static void spp_execute_greedy(ArrayList<SPP_Valuable> spp_inventory, double spp_max_capacity) {
        System.out.println("\n========== GREEDY RESULT ==========");

        ArrayList<SPP_Valuable> spp_sorted = new ArrayList<>(spp_inventory);

        for (int spp_i = 0; spp_i < spp_sorted.size() - 1; spp_i++) {
            for (int spp_j = 0; spp_j < spp_sorted.size() - 1; spp_j++) {
                if (spp_sorted.get(spp_j).spp_ratio < spp_sorted.get(spp_j + 1).spp_ratio) {

                    SPP_Valuable spp_temp = spp_sorted.get(spp_j);

                    spp_sorted.set(spp_j, spp_sorted.get(spp_j + 1));
                    spp_sorted.set(spp_j + 1, spp_temp);
                }
            }
        }

        double spp_total_value = 0;
        double spp_remaining = spp_max_capacity;

        for (SPP_Valuable spp_item : spp_sorted) {
            if (spp_remaining == 0) {
                break;
            }

            if (spp_item.spp_weight <= spp_remaining) {
                System.out.println("100% of " + spp_item.spp_name);

                spp_total_value += spp_item.spp_value;
                spp_remaining -= spp_item.spp_weight;
            } else {
                double spp_fraction = spp_remaining / spp_item.spp_weight;

                System.out.println(String.format("%.2f", spp_fraction * 100)+ "% of " + spp_item.spp_name);

                spp_total_value += spp_item.spp_value * spp_fraction;
                spp_remaining = 0;
            }
        }
        System.out.println("Maximum Value: " + spp_total_value);
    }

    public static void spp_build_tabulation(ArrayList<SPP_Valuable> spp_inventory, int spp_max_capacity) {
        System.out.println("\n========== DP RESULT ==========");
        int spp_n = spp_inventory.size();

        int[][] spp_dp_matrix = new int[spp_n + 1][spp_max_capacity + 1];

        for (int spp_i = 1; spp_i <= spp_n; spp_i++) {
            int spp_weight = (int) spp_inventory.get(spp_i - 1).spp_weight;
            int spp_value = (int) spp_inventory.get(spp_i - 1).spp_value;

            for (int spp_w = 1; spp_w <= spp_max_capacity; spp_w++) {
                if (spp_weight <= spp_w) {
                    int spp_take = spp_value + spp_dp_matrix[spp_i - 1][spp_w - spp_weight];

                    int spp_leave = spp_dp_matrix[spp_i - 1][spp_w];

                    spp_dp_matrix[spp_i][spp_w] = Math.max(spp_take, spp_leave);
                } else {
                    spp_dp_matrix[spp_i][spp_w] = spp_dp_matrix[spp_i - 1][spp_w];
                }
            }
        }
        System.out.println("Maximum Value: " + spp_dp_matrix[spp_n][spp_max_capacity]);

        System.out.println("Items Taken:");

        int spp_w_tracker = spp_max_capacity;

        for (int spp_i = spp_n; spp_i > 0; spp_i--) {

            if (spp_dp_matrix[spp_i][spp_w_tracker] != spp_dp_matrix[spp_i - 1][spp_w_tracker]) {
                System.out.println("100% of " + spp_inventory.get(spp_i - 1).spp_name);

                spp_w_tracker -= (int) spp_inventory.get(spp_i - 1).spp_weight;
            }
        }
    }

    public static void main(String[] args) {
        Scanner spp_scanner = new Scanner(System.in);

        ArrayList<SPP_Valuable> spp_inventory_list = new ArrayList<>();
        spp_inventory_list.add(new SPP_Valuable("Jacket", 4, 5000));
        spp_inventory_list.add(new SPP_Valuable("Tshirt", 1, 1200));
        spp_inventory_list.add(new SPP_Valuable("Jeans", 3, 3000));
        spp_inventory_list.add(new SPP_Valuable("Hoodie", 2, 2500));
        spp_inventory_list.add(new SPP_Valuable("Sneakers", 5, 6000));
        spp_inventory_list.add(new SPP_Valuable("Cap", 1, 800));

        while (true) {
            System.out.println("\n========== SPP ALGORITHM SIMULATOR ==========");
            System.out.println("[1] View Inventory");
            System.out.println("[2] Add New Item");
            System.out.println("[3] Run Greedy");
            System.out.println("[4] Run DP");
            System.out.println("[5] Exit");
            System.out.print("Choice: ");
            String spp_choice = spp_scanner.nextLine();

            if (spp_choice.equals("1")) {
                spp_display_inventory(spp_inventory_list);
            } else if (spp_choice.equals("2")) {
                System.out.print("Item Name: ");
                String spp_new_name = spp_scanner.nextLine();

                System.out.print("Weight: ");
                double spp_new_weight = Double.parseDouble(spp_scanner.nextLine());

                System.out.print("Value: ");
                double spp_new_value = Double.parseDouble(spp_scanner.nextLine());

                spp_inventory_list.add(
                        new SPP_Valuable(
                                spp_new_name,
                                spp_new_weight,
                                spp_new_value
                        )
                );
            } else if (spp_choice.equals("3")) {
                System.out.print("Enter Capacity: ");
                double spp_capacity = Double.parseDouble(spp_scanner.nextLine());

                spp_execute_greedy(spp_inventory_list, spp_capacity);

            } else if (spp_choice.equals("4")) {
                System.out.print("Enter Capacity: ");
                int spp_capacity = Integer.parseInt(spp_scanner.nextLine());

                spp_build_tabulation(spp_inventory_list, spp_capacity);

            } else if (spp_choice.equals("5")) {
                System.out.println("\n=== Program Ended. ===");
                break;
            } else {
                System.out.println("Invalid Choice.");
            }
        }
        spp_scanner.close();
    }
}