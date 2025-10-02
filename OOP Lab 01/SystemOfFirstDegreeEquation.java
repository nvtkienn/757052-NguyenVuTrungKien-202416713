import java.util.Scanner;

public class SystemOfFirstDegreeEquation {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Equation system:");
        System.out.print("Enter a11: "); double a11 = sc.nextDouble();
        System.out.print("Enter a12: "); double a12 = sc.nextDouble();
        System.out.print("Enter b1: ");  double b1  = sc.nextDouble();
        System.out.print("Enter a21: "); double a21 = sc.nextDouble();
        System.out.print("Enter a22: "); double a22 = sc.nextDouble();
        System.out.print("Enter b2: ");  double b2  = sc.nextDouble();
        double D  = a11*a22 - a21*a12;
        double D1 = b1*a22 - b2*a12;
        double D2 = a11*b2 - a21*b1;

        if (D != 0) {
            double x1 = D1/D;
            double x2 = D2/D;
            System.out.println("Unique solution: x1 = " + x1 + ", x2 = " + x2);
        } else {
            System.out.println("There is no solution.");
            }
        }
}
