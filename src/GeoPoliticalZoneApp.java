import java.util.Scanner;

public class GeoPoliticalZoneApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your state: ");
        String state = input.nextLine();

        String output = "";
        for (GeoPoliticalZone zone : GeoPoliticalZone.values()) {
            output += zone.getResult(state);
        }

        String invalid = "";
        int count = 0;
        while (count < 1 && output.length() == 0) {
            invalid = "Sorry, " + state + " is not a valid state";
            count++;
        }

        System.out.println(output + invalid);
    }
}