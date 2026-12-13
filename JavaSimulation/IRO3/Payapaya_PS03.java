import java.util.Scanner;

public class Payapaya_PS03 {
    //My  Profile Variable Initialization
    static String spp_me_name = "steven";
    static int spp_daybirth = 15;
    static int spp_monthbirth = 5;
    static int spp_yearbirth = 2005;

    static int stack_LFlimitacion = spp_me_name.length() + 2;
    static int queue_FFlimitacion = spp_monthbirth + 3;

    // -------------------- LIFO OPERATION --------------------
    // ------------ Identity-Locked Stack (LIFO) --------------
    static String[] spp_LF_array = new String[stack_LFlimitacion];
    static int spp_LF_topmost_marcador = -1;

    public static void spp_LF_letter_CheckingPush(String bai_pag_input_og_stringDataType) {
        if (spp_LF_topmost_marcador == stack_LFlimitacion - 1) {
            System.out.println("The STACK is now FULL bro."); 
            return;
        }
        boolean foundMatch = false;
        for (char letter_you_input_bro : bai_pag_input_og_stringDataType.toCharArray()) { // Loop through input letters
            if (spp_me_name.indexOf(Character.toLowerCase(letter_you_input_bro)) != -1) {
                foundMatch = true;
                break;
            }
        }
        if (foundMatch) { // If at least one letter matches my name, INSERTION immediately
            spp_LF_topmost_marcador++; // O(1) 
            spp_LF_array[spp_LF_topmost_marcador] = bai_pag_input_og_stringDataType;
            System.out.println("Data is successfully inserted, Because it is in my name");
        } else {
            System.out.println("Data is not inserted, Because it is not in my name");
        }
    }
    public static String spp_LF_transformation_remove_for_data() {
        if (spp_LF_topmost_marcador == -1) {
            System.out.println("The STACK is now EMPTY bro."); 
            return null;
        }
        String removed_the_data = spp_LF_array[spp_LF_topmost_marcador];
        spp_LF_topmost_marcador--; // O(1) 
 
        if (spp_daybirth % 2 == 0) {  // Transformation Logic 
            return removed_the_data.toUpperCase();
        } else {
            return new StringBuilder(removed_the_data).reverse().toString() + spp_yearbirth;
        }
    }

    // -------------------- FIFO OPERATION --------------------
    // -------- Cyclic-Profile Queue (FIFO) ----------
    static Integer[] spp_FF_array = new Integer[queue_FFlimitacion];
    static int spp_FF_headman= 0; 
    static int spp_FF_tailman = 0; 
    static int spp_FF_remaining_slots = 0;
    static int spp_FF_running_total = 0;

    public static void spp_FF_add_data(int bai_pag_input_og_integerDataType) {
        if (spp_FF_remaining_slots == queue_FFlimitacion) {
            System.out.println("The QUEUE is now FULL bro.");
            return;
        }
        // Circular logic using Modulo (%) 
        spp_FF_array[spp_FF_headman] = bai_pag_input_og_integerDataType;
        spp_FF_headman = (spp_FF_headman + 1) % queue_FFlimitacion;
        spp_FF_remaining_slots++;
        System.out.println("Data now is Inserted Successfully.");
    }
    public static void spp_FF_remove_data() {
        if (spp_FF_remaining_slots == 0) {
            System.out.println("The QUEUE is now EMPTY bro.");
            return;
        }
        int bai_remove_data = spp_FF_array[spp_FF_tailman];
        spp_FF_tailman = (spp_FF_tailman + 1) % queue_FFlimitacion;
        spp_FF_remaining_slots--;
        // Trigger logic: update running total internally
        spp_FF_running_total += bai_remove_data;

        System.out.println("Processed Value: " + bai_remove_data);
        System.out.println("Running Total: " + spp_FF_running_total);
        System.out.println("Remaining Slots: " + (queue_FFlimitacion - spp_FF_remaining_slots));
    }

    // ------------- Main Method --------------
    public static void main(String[] args) {
        Scanner io = new Scanner(System.in);
        String bai_select_og_option;

        while (true) {
            System.out.println("\n=== Bai Select Opción ===");
            System.out.println("[S] - Stack Operación (LIFO)");
            System.out.println("[Q] - Queue Operación (FIFO)");
            System.out.println("[E] - Exit the Programa");
            System.out.print("Select an opción: ");
            bai_select_og_option  = io.nextLine().toUpperCase();

            if (bai_select_og_option .equals("S")) {
                maneuver_Stack_Operador(io);
            } else if (bai_select_og_option .equals("Q")) {
                maneuver_Queue_Operador(io);
            } else if (bai_select_og_option .equals("E")) {
                for (int i = 0; i < 5; i++) System.out.println("\nEXIT THE PROGRAMA.");
                break;
            } else {
                System.out.println("Invalid Opción.");
            }
        }
        io.close();
    }
    private static void maneuver_Stack_Operador(Scanner io) {
        while (true) {
            System.out.println("\n--- Bai Select Stack Operador ---");
            System.out.println("[A] - Mag Add Data");
            System.out.println("[R] - Mag Remove Data");
            System.out.println("[B] - Mag Back to Main Menu");
            System.out.print("Select an operador: ");
            String bai_select_og_operator = io.nextLine().toUpperCase();

            if (bai_select_og_operator.equals("A")) {
                System.out.print("\nEnter a text for adding/storing: ");
                spp_LF_letter_CheckingPush(io.nextLine());
            } else if (bai_select_og_operator.equals("R")) {
                String valid_result = spp_LF_transformation_remove_for_data();
                if (valid_result != null) System.out.println("Removed to Transformed Data: " + valid_result);
            } else if (bai_select_og_operator.equals("B")) {
                break;
            } else {
                System.out.println("Invalid Operador.");
            }
        }
    }
    private static void maneuver_Queue_Operador(Scanner io) {
        while (true) {
            System.out.println("\n--- Bai Select Queue Operador ---");
            System.out.println("[A] - Mag Add Data");
            System.out.println("[R] - Mag Remove Data");
            System.out.println("[B] - Mag Back to Menu");
            System.out.print("Select an operador: ");
            String bai_select_og_operator = io.nextLine().toUpperCase();

            if (bai_select_og_operator.equals("A")) {
                System.out.print("\nEnter a number for adding/storing: ");
                try {
                    int bai_pag_input_og_integerDataType = Integer.parseInt(io.nextLine());
                    spp_FF_add_data(bai_pag_input_og_integerDataType);
                } catch (NumberFormatException e) {
                    System.out.println("Please enter a valid integer.");
                }
            } else if (bai_select_og_operator.equals("R")) {
                spp_FF_remove_data();
            } else if (bai_select_og_operator.equals("B")) {
                break;
            } else {
                System.out.println("Invalid Operador.");
            }
        }
    }
}