import java.util.Scanner;

public class Q02 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double cm,totalInches,inches;
        int feet;
        System.out.print("Enter length in centimeters: ");
        cm = input.nextDouble();
        totalInches = cm / 2.54;
        feet = (int) (totalInches / 12);
        inches = totalInches % 12;

        // Output
        System.out.println("Feet: " +feet);
        System.out.print("Inches: " +inches);

    }
}
