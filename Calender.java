import java.util.Scanner;

public class Calender {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the year: ");
        int year = input.nextInt();

        System.out.print("Enter first day of the year (0=Sun, 1=Mon, ... 6=Sat): ");
        int startDay = input.nextInt();

        String[] monthNames = {"January", "February", "March", "April", "May", "June",
                "July", "August", "September", "October", "November", "December"};
        int[] monthDays = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

        boolean isLeap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
        if (isLeap) {
            monthDays[1] = 29;
        }

        for (int month = 0; month < 12; month++) {
            System.out.println();
            System.out.println("        " + monthNames[month] + " " + year);
            System.out.println("----------------------------");
            System.out.println(" Sun Mon Tue Wed Thu Fri Sat");

            for (int i = 0; i < startDay; i++) {
                System.out.print("    ");
            }

            for (int day = 1; day <= monthDays[month]; day++) {
                System.out.printf("%4d", day);
                if ((startDay + day) % 7 == 0) {
                    System.out.println();
                }
            }

            startDay = (startDay + monthDays[month]) % 7;
            System.out.println();
        }
    }
}
