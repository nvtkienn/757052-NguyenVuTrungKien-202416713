import java.util.*;

public class DisplayNumberDays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int month = -1;
        int year = -1;

        Map<String, Integer> monthMap = new HashMap<>();
        monthMap.put("january", 1); monthMap.put("jan", 1); monthMap.put("jan.", 1);
        monthMap.put("february", 2); monthMap.put("feb", 2); monthMap.put("feb.", 2);
        monthMap.put("march", 3); monthMap.put("mar", 3); monthMap.put("mar.", 3);
        monthMap.put("april", 4); monthMap.put("apr", 4); monthMap.put("apr.", 4);
        monthMap.put("may", 5);
        monthMap.put("june", 6); monthMap.put("jun", 6); monthMap.put("jun.", 6);
        monthMap.put("july", 7); monthMap.put("jul", 7); monthMap.put("jul.", 7);
        monthMap.put("august", 8); monthMap.put("aug", 8); monthMap.put("aug.", 8);
        monthMap.put("september", 9); monthMap.put("sep", 9); monthMap.put("sept.", 9);
        monthMap.put("october", 10); monthMap.put("oct", 10); monthMap.put("oct.", 10);
        monthMap.put("november", 11); monthMap.put("nov", 11); monthMap.put("nov.", 11);
        monthMap.put("december", 12); monthMap.put("dec", 12); monthMap.put("dec.", 12);

        while (month == -1) {
            System.out.print("Enter a month (name, abbreviation, 3 letters, or number): ");
            String input = sc.nextLine().trim().toLowerCase();
            if (input.matches("\\d+")) {
                int m = Integer.parseInt(input);
                if (m >= 1 && m <= 12) {
                    month = m;
                } else {
                    System.out.println("Invalid month: Month must be between 1 and 12. Please enter again.");
                }
            } else if (monthMap.containsKey(input)) {
                month = monthMap.get(input);
            } else {
                System.out.println("Invalid month. Please enter again.");
            }
        }
        while (year < 0) {
            System.out.print("Enter a year (non-negative number and enter all the digits): ");
            String input = sc.nextLine().trim();
            if (!input.matches("\\d{4,}")) {
                System.out.println("Invalid year: Year must be at least 4 digits. Please enter again.");
                continue;
            }
            try {
                year = Integer.parseInt(input);
                if (year < 0) {
                    System.out.println("Invalid year: Year must not be negative. Please enter again.");
                    year = -1;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid year. Please enter again.");
                year = -1;
            }
        }
        boolean leap = isLeapYear(year);
        int days = getDaysInMonth(month, leap);
        String[] monthNames = {
            "", "January", "February", "March", "April", "May", "June",
            "July", "August", "September", "October", "November", "December"
        };
        System.out.println(monthNames[month] + " " + year + " has " + days + " days");
        sc.close();
    }
    private static boolean isLeapYear(int year) {
        if (year % 400 == 0) return true;
        if (year % 100 == 0) return false;
        return year % 4 == 0;
    }
    private static int getDaysInMonth(int month, boolean leap) {
        switch (month) {
            case 2: return leap ? 29 : 28;
            case 4: case 6: case 9: case 11: return 30;
            default: return 31;
        }
    }
}