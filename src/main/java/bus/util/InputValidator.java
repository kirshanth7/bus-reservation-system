package bus.util;

import java.util.Scanner;

public class InputValidator {

    public static int getInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                String line = sc.nextLine().trim();
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("  ⚠ Invalid input. Please enter a whole number.");
            }
        }
    }

    public static double getDouble(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("  ⚠ Invalid input. Please enter a number.");
            }
        }
    }

    public static String getNonEmpty(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            if (!s.isEmpty()) return s;
            System.out.println("  ⚠ This field cannot be empty.");
        }
    }

    public static String getEmail(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            if (s.matches("^[\\w._%+\\-]+@[\\w.\\-]+\\.[a-zA-Z]{2,}$")) return s;
            System.out.println("  ⚠ Invalid email format. Try again.");
        }
    }

    public static String getPhone(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            if (s.matches("\\d{10}")) return s;
            System.out.println("  ⚠ Enter a valid 10-digit phone number.");
        }
    }

    public static String getDate(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            if (s.matches("\\d{2}-\\d{2}-\\d{4}")) return s;
            System.out.println("  ⚠ Enter date in DD-MM-YYYY format.");
        }
    }

    public static String getGender(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt + " (M/F/O): ");
            String s = sc.nextLine().trim().toUpperCase();
            if (s.equals("M") || s.equals("F") || s.equals("O")) {
                return s.equals("M") ? "Male" : s.equals("F") ? "Female" : "Other";
            }
            System.out.println("  ⚠ Enter M, F, or O.");
        }
    }
}
