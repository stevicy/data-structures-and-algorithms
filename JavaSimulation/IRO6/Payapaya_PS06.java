import java.util.ArrayList;
import java.util.Scanner;

public class Payapaya_PS06 {
    static class SPP_Record {
        int spp_id;
        double spp_grade;
        String spp_name;

        SPP_Record(int id, double grade, String name) {
            spp_id = id;
            spp_grade = grade;
            spp_name = name;
        }
        public String toString() {
            return "ID: " + spp_id + " | Grade: " + spp_grade + " | Name: " + spp_name;
        }
    }

    // Insertion Sort (Ascending by ID)
    public static void spp_insertion_sort(ArrayList<SPP_Record> spp_list) {
        for (int spp_i = 1; spp_i < spp_list.size(); spp_i++) {
            SPP_Record spp_key = spp_list.get(spp_i);
            int spp_j = spp_i - 1;

            while (spp_j >= 0 && spp_list.get(spp_j).spp_id > spp_key.spp_id) {
                spp_list.set(spp_j + 1, spp_list.get(spp_j));
                spp_j--;
            }

            spp_list.set(spp_j + 1, spp_key);
        }
        System.out.println("\n[!] Sorted by ID Successfully.");
    }

    // Merge Sort (Descending by Grade)
    public static void spp_merge_sort(ArrayList<SPP_Record> spp_list, int spp_left, int spp_right) {
        if (spp_left < spp_right) {
            int spp_mid = (spp_left + spp_right) / 2;

            spp_merge_sort(spp_list, spp_left, spp_mid);
            spp_merge_sort(spp_list, spp_mid + 1, spp_right);

            ArrayList<SPP_Record> spp_temp = new ArrayList<>();

            int spp_i = spp_left;
            int spp_j = spp_mid + 1;

            while (spp_i <= spp_mid && spp_j <= spp_right) {

                if (spp_list.get(spp_i).spp_grade >= spp_list.get(spp_j).spp_grade) {
                    spp_temp.add(spp_list.get(spp_i++));
                } else {
                    spp_temp.add(spp_list.get(spp_j++));
                }
            }

            while (spp_i <= spp_mid)
                spp_temp.add(spp_list.get(spp_i++));
            while (spp_j <= spp_right)
                spp_temp.add(spp_list.get(spp_j++));
            for (int spp_k = 0; spp_k < spp_temp.size(); spp_k++) {
                spp_list.set(spp_left + spp_k, spp_temp.get(spp_k));
            }
        }
    }

    public static void spp_display(ArrayList<SPP_Record> spp_list) {
        System.out.println("\n--- Current Dataset ---");
        for (SPP_Record spp_item : spp_list) {
            System.out.println(spp_item);
        }
        System.out.println("-----------------------");
    }

    public static void main(String[] args) {
        Scanner spp_input = new Scanner(System.in);

        ArrayList<SPP_Record> spp_data = new ArrayList<>();

        // 7 Pre-filled Records
        spp_data.add(new SPP_Record(105, 88.5, "Steven"));
        spp_data.add(new SPP_Record(101, 92.0, "Kyle"));
        spp_data.add(new SPP_Record(107, 75.5, "Karl"));
        spp_data.add(new SPP_Record(103, 95.0, "Jherick"));
        spp_data.add(new SPP_Record(106, 84.0, "Ceejay"));
        spp_data.add(new SPP_Record(102, 90.5, "Timothy"));
        spp_data.add(new SPP_Record(104, 79.0, "Crasco"));

        while (true) {
            spp_display(spp_data);

            System.out.println("[1] Sort by ID (Quadratic)");
            System.out.println("[2] Sort by Grade (Merge)");
            System.out.println("[3] Add Record");
            
            System.out.println("[4] Exit");
            System.out.print("Choice: ");
            String spp_choice = spp_input.nextLine();

            if (spp_choice.equals("1")) {
                spp_insertion_sort(spp_data);
            } else if (spp_choice.equals("2")) {
                spp_merge_sort(spp_data, 0, spp_data.size() - 1);
                System.out.println("\n[!] Sorted by Grade Successfully.");
            } else if (spp_choice.equals("3")) {
                try {
                    System.out.print("Enter ID: ");
                    int spp_id = Integer.parseInt(spp_input.nextLine());

                    System.out.print("Enter Grade: ");
                    double spp_grade = Double.parseDouble(spp_input.nextLine());

                    System.out.print("Enter Name: ");
                    String spp_name = spp_input.nextLine();

                    spp_data.add(new SPP_Record(spp_id, spp_grade, spp_name));

                    System.out.println("Record Added Successfully.");
                } catch (Exception e) {
                    System.out.println("Invalid Input.");
                }
            } else if (spp_choice.equals("4")) {
                System.out.println("\n--- Program Ended. ---");
                break;
            } else {
                System.out.println("Invalid Choice.");
            }
        }
        spp_input.close();
    }
}