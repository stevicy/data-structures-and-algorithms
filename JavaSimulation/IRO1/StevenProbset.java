import java.util.Scanner;
import java.util.ArrayList;

public class StevenProbset {
    public static void userInfo() {
        Scanner io = new Scanner(System.in);

        System.out.print("Enter a name: ");
        String name = io.nextLine();
        System.out.print("Enter age: ");
        int age = io.nextInt();
        io.nextLine();

        System.out.print("Enter program: ");
        String program = io.nextLine();

        System.out.println("\n--- Person Profile ---");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);

        if (program.equals("BSIT")) {
            System.out.println("Program: " + program + " 2nd year student.");
        } else if (program.equals("BSCpE")) {
            System.out.println("Program: " + program + " 2nd year student.");
        } else {
            System.out.println("Program: " + program);
        }

    }

    public static void userScores(int numScores) {
        Scanner io = new Scanner(System.in);
        ArrayList<String> grades = new ArrayList<>();

        for (int i = 0; i < numScores; i++) {
            System.out.print("Enter scores: ");
            int score = io.nextInt();

            String letter;
            if (score >= 90) {
                letter = "A";
            } else if (score >= 85) {
                letter = "B";
            } else if (score >= 70) {
                letter = "C";
            } else if (score >= 60) {
                letter = "D";
            } else {
                letter = "F";
            }
            grades.add(letter);
        }
        System.out.println("Score Result: " + grades);

    }
    public static void main(String[] args) {
        Scanner io = new Scanner(System.in);
        
        for (int i = 0; i < 2; i++) {
            System.out.println("\n==== SIMULATION " + (i + 1) + " ====");

            userInfo();

            System.out.print("\nHow many score do you want to enter? ");
            int numScores = io.nextInt();

            userScores(numScores);

        }
        io.close();
    } 
}
