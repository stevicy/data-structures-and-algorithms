public class ArrrayBasedLogic {
    static String[] arr = new String[5];
    static int size = 0;

    public static void main(String[] args) {
        insert(0, "Steven");
        insert(0, "Jherick");
        insert(1, "Kyle");

        retrieve();
        delete(0);
        retrieve();
    }
    // Trigger function to convert data to uppercase
    static String trigger(String data) {
        return data.toUpperCase();
    }
    // Insert with RIGHT shift
    static void insert(int index, String data) {
        if (index <= size) {
            for (int i = size; i > index; i--) {
                arr[i] = arr[i - 1];
            }
            arr[index] = trigger(data);
            size++;
        }
    }
    // Print only existing elements
    static void retrieve() {
        System.out.println("\nRetrieve:");
        for (int i = 0; i < size; i++) {
            System.out.println("Index " + i + " : " + arr[i]);
        }
    }
    // Delete with LEFT shift
    static void delete(int index) {
        if (index < size) {
            System.out.println("\nDeleted: " + arr[index]);
            for (int i = index; i < size - 1; i++) {
                arr[i] = arr[i + 1];
            }
            size--;
        }
    }
}