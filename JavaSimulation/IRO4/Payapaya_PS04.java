import java.util.Scanner;
import java.util.ArrayList;

public class Payapaya_PS04 {
    ///My  Profile Variable Initialization
    static String spp_identity_me_name = "steven";
    static int spp_identity_me_name_length = spp_identity_me_name.length();  // 6
    static int spp_identity_me_month_val = 5;  // May
    static int spp_identity_me_year_key = 2005;  // Birth year
    static int spp_identity_table_size = spp_identity_me_month_val + 5;  // Formula: Month + 5 = 10


    // --------------------------- CUSTOM IDENTITY-HASH MAP (SEPARATE CHAINING) OPERATION ---------------------------
    // -------- Since my birth year is 2005 so it's ODD, I implement Separate Chaining using Linked Lists -----------
    
    // Node class for linked list chaining
    static class SPP_me_ChainNode {
        int spp_llave_value;
        SPP_me_ChainNode spp_me_next_link;
        
        SPP_me_ChainNode(int spp_me_input_key) {
            this.spp_llave_value = spp_me_input_key;
            this.spp_me_next_link = null;
        }
    }
    
    // Manual hash table using static array of linked list heads
    static SPP_me_ChainNode[] spp_me_vault_container = new SPP_me_ChainNode[spp_identity_table_size];
    static ArrayList<Integer> spp_me_input_history = new ArrayList<>();  // Track all inputs for search
    
    // Custom Hash Function: Index = (User_Input + Identity_Name_Length) % Identity_Table_Size
    public static int spp_calcular_vault_posicion(int bai_user_pag_input_integer) {
        return (bai_user_pag_input_integer + spp_identity_me_name_length) % spp_identity_table_size;
    }
    
    // Insert into hash table using Separate Chaining
    public static void spp_insercion_to_the_vault(int bai_user_pag_input_integer) {
        int spp_target_posicion = spp_calcular_vault_posicion(bai_user_pag_input_integer);
        
        // Create new node
        SPP_me_ChainNode spp_fresco_entry = new SPP_me_ChainNode(bai_user_pag_input_integer);
        
        // Add to linked list at computed position (Separate Chaining)
        if (spp_me_vault_container[spp_target_posicion] == null) {
            // No collision - first entry at this position
            spp_me_vault_container[spp_target_posicion] = spp_fresco_entry;
            System.out.println("Data " + bai_user_pag_input_integer + " stored at vault position " + spp_target_posicion + " (No collision)");
        } else {
            // Collision occurred - chain to existing entry
            SPP_me_ChainNode spp_current_walker = spp_me_vault_container[spp_target_posicion];
            while (spp_current_walker.spp_me_next_link != null) {
                spp_current_walker = spp_current_walker.spp_me_next_link;
            }
            spp_current_walker.spp_me_next_link = spp_fresco_entry;
            System.out.println("Data " + bai_user_pag_input_integer + " stored at vault position " + spp_target_posicion + " (Collision resolved via chaining)");
        }
        
        // Track in history for search operations
        spp_me_input_history.add(bai_user_pag_input_integer);
    }
    
    // Display the hash table structure
    public static void spp_put_on_view_vault_structure() {
        System.out.println("\n--- Vault Container Structure ---");
        for (int spp_index_walker = 0; spp_index_walker < spp_identity_table_size; spp_index_walker++) {
            System.out.print("Position " + spp_index_walker + ": ");
            SPP_me_ChainNode spp_current_walker = spp_me_vault_container[spp_index_walker];
            if (spp_current_walker == null) {
                System.out.print("[EMPTY]");
            } else {
                while (spp_current_walker != null) {
                    System.out.print("[" + spp_current_walker.spp_llave_value + "]");
                    if (spp_current_walker.spp_me_next_link != null) {
                        System.out.print(" -> ");
                    }
                    spp_current_walker = spp_current_walker.spp_me_next_link;
                }
            }
            System.out.println();
        }
    }
    
    // Search for a value in the hash table
    public static boolean spp_search_in_vault(int bai_input_search_target) {
        int spp_target_posicion = spp_calcular_vault_posicion(bai_input_search_target);
        SPP_me_ChainNode spp_current_walker = spp_me_vault_container[spp_target_posicion];
        
        while (spp_current_walker != null) {
            if (spp_current_walker.spp_llave_value == bai_input_search_target) {
                return true;
            }
            spp_current_walker = spp_current_walker.spp_me_next_link;
        }
        return false;
    }



    // ------------------- DUAL-STRATEGY SEARCH ENGINE OPERATION ---------------------
    
    // Linear Search: Sequential search on unsorted input history
    public static void spp_execute_linear_probing(int bai_input_search_target) {
        System.out.println("\n--- Linear Search Execution ---");
        System.out.println("Searching for: " + bai_input_search_target);
        
        for (int spp_probing_index = 0; spp_probing_index < spp_me_input_history.size(); spp_probing_index++) {
            int spp_actual_value = spp_me_input_history.get(spp_probing_index);
            System.out.println("Index " + spp_probing_index + ": Checking value " + spp_actual_value);
            
            if (spp_actual_value == bai_input_search_target) {
                System.out.println("SUCCESS: Target found at index " + spp_probing_index);
                return;
            }
        }
        System.out.println("NOT FOUND: Target " + bai_input_search_target + " not in search history");
    }
    
    // Binary Search: Iterative binary search on sorted data
    public static void spp_execute_binary_probing(int bai_input_search_target) {
        System.out.println("\n--- Binary Search Execution ---");
        System.out.println("Searching for: " + bai_input_search_target);
        
        // Create sorted copy of history
        ArrayList<Integer> spp_sorted_data = new ArrayList<>(spp_me_input_history);
        java.util.Collections.sort(spp_sorted_data);
        
        if (spp_sorted_data.isEmpty()) {
            System.out.println("Search history is empty. Cannot perform binary search.");
            return;
        }
        
        System.out.println("Sorted Data: " + spp_sorted_data);
        
        int spp_low_boundary_limit = 0;
        int spp_high_boundary_limit = spp_sorted_data.size() - 1;
        int spp_el_paso_counter = 1;
        
        while (spp_low_boundary_limit <= spp_high_boundary_limit) {
            int spp_mid_el_puntero = spp_low_boundary_limit + (spp_high_boundary_limit - spp_low_boundary_limit) / 2;
            int spp_mid_value = spp_sorted_data.get(spp_mid_el_puntero);
            
            System.out.println("\nStep " + spp_el_paso_counter + ":");
            System.out.println("  Low pointer: " + spp_low_boundary_limit + " (value: " + spp_sorted_data.get(spp_low_boundary_limit) + ")");
            System.out.println("  Mid pointer: " + spp_mid_el_puntero + " (value: " + spp_mid_value + ")");
            System.out.println("  High pointer: " + spp_high_boundary_limit + " (value: " + spp_sorted_data.get(spp_high_boundary_limit) + ")");
            
            if (spp_mid_value == bai_input_search_target) {
                System.out.println("SUCCESS: Target found at sorted index " + spp_mid_el_puntero);
                return;
            }
            
            if (spp_mid_value < bai_input_search_target) {
                System.out.println("  Target > Mid value: Move Low to " + (spp_mid_el_puntero + 1));
                spp_low_boundary_limit = spp_mid_el_puntero + 1;
            } else {
                System.out.println("  Target < Mid value: Move High to " + (spp_mid_el_puntero - 1));
                spp_high_boundary_limit = spp_mid_el_puntero - 1;
            }
            spp_el_paso_counter++;
        }
        
        System.out.println("\nNOT FOUND: Target " + bai_input_search_target + " not in sorted data");
    }



    // ------------------------- MAIN PROGRAM -------------------------
    public static void main(String[] args) {
        Scanner io_user_input = new Scanner(System.in);
        String bai_main_selection;
        
        while (true) {
            System.out.println("\n=== Bai Select Main Opcion ===");
            System.out.println("[H] - Hashing Operacion (Custom Identity-Hash Map)");
            System.out.println("[S] - Search Operacion (Dual-Strategy Search Engine)");
            System.out.println("[E] - Exit the Programa");
            System.out.print("Select an opcion: ");
            bai_main_selection = io_user_input.nextLine().toUpperCase();
            
            if (bai_main_selection.equals("H")) {
                maneuver_Hash_Operador(io_user_input);
            } else if (bai_main_selection.equals("S")) {
                maneuver_Search_Operador(io_user_input);
            } else if (bai_main_selection.equals("E")) {
                for (int exit = 0; exit < 5; exit++) {
                    System.out.println("\nEXIT THE PROGRAMA.");
                }
                break;
            } else {
                System.out.println("Invalid Opción.");
            }
        }
        io_user_input.close();
    }



    // ------------------ MENU SYSTEM -------------------
    private static void maneuver_Hash_Operador(Scanner io_user_input) {
        String bai_select_hash_operador;
        while (true) {
            System.out.println("\n--- Bai Select Hash Operador ---");
            System.out.println("[I] - Mag Insert Data (to Vault)");
            System.out.println("[D] - Mag Display Vault Structure");
            System.out.println("[F] - Mag Find Data in Vault");
            System.out.println("[B] - Mag Back to Main Menu");
            System.out.print("Select an operador: ");
            bai_select_hash_operador = io_user_input.nextLine().toUpperCase();
            
            if (bai_select_hash_operador.equals("I")) {
                System.out.print("\nEnter integer for vault insertion: ");
                try {
                    int bai_user_integer = Integer.parseInt(io_user_input.nextLine());
                    spp_insercion_to_the_vault(bai_user_integer);
                } catch (NumberFormatException e) {
                    System.out.println("Please enter a valid integer.");
                }
            } else if (bai_select_hash_operador.equals("D")) {
                spp_put_on_view_vault_structure();
            } else if (bai_select_hash_operador.equals("F")) {
                System.out.print("\nEnter integer to search in vault: ");
                try {
                    int bai_input_search_target = Integer.parseInt(io_user_input.nextLine());
                    boolean spp_found_out = spp_search_in_vault(bai_input_search_target);
                    if (spp_found_out) {
                        System.out.println("Data " + bai_input_search_target + " FOUND in vault!");
                    } else {
                        System.out.println("Data " + bai_input_search_target + " NOT FOUND in vault.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Please enter a valid integer.");
                }
            } else if (bai_select_hash_operador.equals("B")) {
                break;
            } else {
                System.out.println("Invalid Operador.");
            }
        }
    }
    private static void maneuver_Search_Operador(Scanner io_user_input) {
        String bai_select_search_operator;
        while (true) {
            System.out.println("\n--- Bai Select Search Operador ---");
            System.out.println("[L] - Mag Linear Search - (Unsorted History)");
            System.out.println("[B] - Mag Binary Search - (Sorted Data with Pointer Tracking)");
            System.out.println("[M] - Mag Back to Main Menu");
            System.out.print("Select an operador: ");
            bai_select_search_operator = io_user_input.nextLine().toUpperCase();
            
            if (bai_select_search_operator.equals("L")) {
                if (spp_me_input_history.isEmpty()) {
                    System.out.println("Search history is empty. Insert data via Hashing first.");
                } else {
                    System.out.print("\nEnter integer to search: ");
                    try {
                        int bai_input_search_target = Integer.parseInt(io_user_input.nextLine());
                        spp_execute_linear_probing(bai_input_search_target);
                    } catch (NumberFormatException e) {
                        System.out.println("Please enter a valid integer.");
                    }
                }
            } else if (bai_select_search_operator.equals("B")) {
                if (spp_me_input_history.isEmpty()) {
                    System.out.println("Search history is empty. Insert data via Hashing first.");
                } else {
                    System.out.print("\nEnter integer to search: ");
                    try {
                        int bai_input_search_target = Integer.parseInt(io_user_input.nextLine());
                        spp_execute_binary_probing(bai_input_search_target);
                    } catch (NumberFormatException e) {
                        System.out.println("Please enter a valid integer.");
                    }
                }
            } else if (bai_select_search_operator.equals("M")) {
                break;
            } else {
                System.out.println("Invalid Operador.");
            }
        }
    }
}