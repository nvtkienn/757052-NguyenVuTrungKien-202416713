import java.util.Scanner;
public class FirstDegreeEquation {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a: ");
        double a = sc.nextDouble();
        System.out.print("Enter b: ");
        double b = sc.nextDouble();
        if (a == 0) {
            if (b == 0) System.out.println("There are infinitely many solutions.");
            else System.out.println("There is no solution.");
        } else {
            double x = -b / a;
            System.out.println("Solution: x = " + x);
        }
    }
}

