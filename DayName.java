import java.util.Scanner;
public class DayName {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number from 1 to 7: ");
        int day = input.nextInt();

        String name;

        switch (day) {
            case 1:
                name = "Monday";
                break;
            case 2:
                name = "Tuesday";
                break;
            case 3:
                name = "Wednesday";
                break;
            case 4:
                name = "Thursday";
                break;
            case 5:
                name = "Friday";
                break;
            case 6:
                name = "Saturday";
                break;
            case 7:
                name = "Sunday";
                break;
            default:
                name = null;
        }

        if (name == null) {
            System.out.println("Invalid input. Please enter a number from 1 to 7.");
        } else {
            System.out.println("Day " + day + " is " + name);
        }

       
    }
}