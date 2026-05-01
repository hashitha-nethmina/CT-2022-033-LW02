import java.util.Scanner;

public class Q01 {
    public static void main(String[] args) {
        //Part a
        double A,B,C,Value;
        Scanner sc1=new Scanner(System.in);
        System.out.println("Enter value A:");
        A=sc1.nextDouble();
        System.out.println("Enter value B:");
        B=sc1.nextDouble();
        System.out.println("Enter value C:");
        C=sc1.nextDouble();
        Value = Math.sqrt(B*B+4*A*C);
        System.out.println("Final Output:"+Value);

        //Part b
        double X,Y,Out1,Out2;
        Scanner sc2=new Scanner(System.in);
        sc2.nextLine();
        System.out.println("Enter Value X:");
        X=sc2.nextDouble();
        System.out.println("Enter Value Y:");
        Y=sc2.nextDouble();
        Out1=Math.sqrt(X+4*Math.pow(Y,3));
        System.out.println("Final Output1:"+Out1);

        //Part c
        Out2=Math.cbrt(X*Y);
        System.out.println("Final Output2 is:"+Out2);

        //Part d
        double r,Area;
        Scanner scan3=new Scanner(System.in);
        scan3.nextLine();
        System.out.println("Enter the Radius of the Circle:");
        r= scan3.nextDouble();
        Area=Math.PI*r*r;
        System.out.println("Area is:"+Area);
    }
}
