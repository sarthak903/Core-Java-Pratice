import java.util.Scanner;

public class Switch {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("/n welcome to the week calender");
        System.out.println("Enter your day in number");
        int day = input.nextInt();

    }

    public static void switchCase(int day) {
        String dayStr = switch (day) {
            case 1 -> "Monday";
            case 2 -> "Tuesday";
            case 3 -> "Wednesday";
            case 4 -> "Thrusday";
            case 5 -> "Friday";
            case 6 -> "Saturday";
            case 7, 8, 9 -> "Sunday";
            default -> "invalid";


        };
        System.out.println(dayStr);
    }
}

