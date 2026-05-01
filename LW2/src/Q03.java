import java.util.Scanner;

public class Q03 {
    public static void main() {
        double C,F;  //C=Celsius,F=Fahrenheit
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter the Temperature:");
        C= scan.nextDouble();
        F=(1.8*C)+32;
        System.out.println("Fahrenheit Value is:"+F);

    }
}
