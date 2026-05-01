import java.util.Scanner;

public class Q04 {
    public static void main(String[] args) {
        double c,BW;  //c=Calories,BW=Body Weight
        Scanner scan = new Scanner(System.in);
        System.out.println("Hello! Please Enter your Body weight:");
        BW= scan.nextDouble();
        c=BW*19;
        System.out.println("Do you need in One Day:"+c+"Calories");
    }
}
