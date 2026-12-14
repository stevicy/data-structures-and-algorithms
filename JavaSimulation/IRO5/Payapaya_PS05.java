import java.util.Scanner;
import java.util.HashMap;

public class Payapaya_PS05 {
    
    // Node class 
    static class SPP_Node {
        int spp_node_key;
        HashMap<String, String> spp_node_data;
        SPP_Node spp_left;
        SPP_Node spp_right;

        SPP_Node(int spp_input_key, HashMap<String, String> spp_input_data) {
            this.spp_node_key = spp_input_key;
            this.spp_node_data = spp_input_data;
            this.spp_left = null;
            this.spp_right = null;
        }
    }

    static SPP_Node spp_root_node = null;
    static Scanner spp_scanner_input = new Scanner(System.in);

    // INSERT
    public static SPP_Node spp_insert_node(SPP_Node spp_current_root, int spp_insert_key, HashMap<String, String> spp_insert_data) {

        if (spp_current_root == null) {
            return new SPP_Node(spp_insert_key, spp_insert_data);
        }

        if (spp_insert_key < spp_current_root.spp_node_key) {
            spp_current_root.spp_left = spp_insert_node(spp_current_root.spp_left, spp_insert_key, spp_insert_data);

        } else if (spp_insert_key > spp_current_root.spp_node_key) {
            spp_current_root.spp_right = spp_insert_node(spp_current_root.spp_right, spp_insert_key, spp_insert_data);

        } else {
            System.out.println("Key already exists. Data updated.");
            spp_current_root.spp_node_data = spp_insert_data;
        }

        return spp_current_root;
    }

    // SEARCH
    public static void spp_search_node(SPP_Node spp_current_root, int spp_key) {

        if (spp_current_root == null) {
            System.out.println("SPP ERROR: Key not found.");
            return;
        }

        if (spp_key < spp_current_root.spp_node_key) {
            spp_search_node(spp_current_root.spp_left, spp_key);

        } else if (spp_key > spp_current_root.spp_node_key) {
            spp_search_node(spp_current_root.spp_right, spp_key);

        } else {
            System.out.println("\nKey Found!");
            System.out.println("Key: " + spp_current_root.spp_node_key);
            System.out.println("Data: " + spp_current_root.spp_node_data);
        }
    }

    // FIND MIN
    public static SPP_Node spp_find_min(SPP_Node spp_root) {
        while (spp_root.spp_left != null) {
            spp_root = spp_root.spp_left;
        }
        return spp_root;
    }

    // DELETE
    public static SPP_Node spp_delete_node(SPP_Node spp_current_root, int spp_key) {

        if (spp_current_root == null) {
            System.out.println("SPP ERROR: Key not found.");
            return null;
        }

        if (spp_key < spp_current_root.spp_node_key) {
            spp_current_root.spp_left = spp_delete_node(spp_current_root.spp_left, spp_key);

        } else if (spp_key > spp_current_root.spp_node_key) {
            spp_current_root.spp_right = spp_delete_node(spp_current_root.spp_right, spp_key);

        } else {

            // 1 child cases
            if (spp_current_root.spp_left == null)
                return spp_current_root.spp_right;

            if (spp_current_root.spp_right == null)
                return spp_current_root.spp_left;

            // 2 children
            SPP_Node spp_successor = spp_find_min(spp_current_root.spp_right);

            spp_current_root.spp_node_key = spp_successor.spp_node_key;
            spp_current_root.spp_node_data = spp_successor.spp_node_data;

            spp_current_root.spp_right = spp_delete_node(
                    spp_current_root.spp_right,
                    spp_successor.spp_node_key
            );
        }

        return spp_current_root;
    }

    // INORDER TRAVERSAL
    public static void spp_inorder_traversal(SPP_Node spp_current_root) {

        if (spp_current_root != null) {

            spp_inorder_traversal(spp_current_root.spp_left);

            System.out.print(spp_current_root.spp_node_key + " ");

            spp_inorder_traversal(spp_current_root.spp_right);
        }
    }

    // INPUT DATA
    public static HashMap<String, String> spp_get_data_from_user() {

        HashMap<String, String> spp_data_map = new HashMap<>();

        System.out.print("Enter content: ");
        String spp_content = spp_scanner_input.nextLine();

        System.out.print("Enter status: ");
        String spp_status = spp_scanner_input.nextLine();

        spp_data_map.put("content", spp_content);
        spp_data_map.put("status", spp_status);

        return spp_data_map;
    }

    // MAIN PROGRAM
    public static void main(String[] args) {

        System.out.println("=== SPP BST PROGRAM ===");

        // ROOT NODE
        System.out.print("Enter root key (integer): ");
        int spp_root_key = Integer.parseInt(spp_scanner_input.nextLine());

        System.out.println("\n-Information Root Data-");
        HashMap<String, String> spp_root_data = spp_get_data_from_user();

        spp_root_node = new SPP_Node(spp_root_key, spp_root_data);

        // INSERT LOOP
        while (true) {

            System.out.print("\nInsert another node? [Yes/No]: ");
            String spp_choice = spp_scanner_input.nextLine();

            if (spp_choice.equalsIgnoreCase("No")) {
                break;

            } else if (spp_choice.equalsIgnoreCase("Yes")) {

                System.out.print("Enter root key to insert (integer): ");
                int spp_key = Integer.parseInt(spp_scanner_input.nextLine());

                System.out.println("\n-Information Data-");
                HashMap<String, String> spp_data = spp_get_data_from_user();

                spp_root_node = spp_insert_node(spp_root_node, spp_key, spp_data);

                System.out.println("Node inserted.");

            } else {
                System.out.println("Invalid input.");
            }
        }

        // DISPLAY TREE
        System.out.println("\nBST Inorder Traversal:");
        spp_inorder_traversal(spp_root_node);

        // SEARCH
        System.out.print("\nEnter root key to search: ");
        int spp_search_key = Integer.parseInt(spp_scanner_input.nextLine());
        spp_search_node(spp_root_node, spp_search_key);

        // DELETE
        System.out.print("\nEnter root key to delete (-1 to skip): ");
        int spp_delete_key = Integer.parseInt(spp_scanner_input.nextLine());

        if (spp_delete_key != -1) {
            spp_root_node = spp_delete_node(spp_root_node, spp_delete_key);

            System.out.println("\nUpdated BST:");
            spp_inorder_traversal(spp_root_node);
        }
        System.out.println("\n=== Program Ended ===");
    }
}