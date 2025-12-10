import java.util.Scanner;

public class SecondDegreeEquation {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a: ");
        double a = sc.nextDouble();
        System.out.print("Enter b: ");
        double b = sc.nextDouble();
        System.out.print("Enter c: ");
        double c = sc.nextDouble();

        if (a == 0) {
            System.out.println("This is a linear equation:");
            if (b == 0) {
                if (c == 0) System.out.println("There are infinitely many solutions.");
                else System.out.println("There is no solution.");
            } else {
                double x = -c / b;
                System.out.println("Solution: x = " + x);
            }
            return;
        }
        double delta = b * b - 4 * a * c;
        if (delta > 0) {
            double x1 = (-b + Math.sqrt(delta)) / (2 * a);
            double x2 = (-b - Math.sqrt(delta)) / (2 * a);
            System.out.println("Two solutions: x1 = " + x1 + ", x2 = " + x2);
        } else if (delta == 0) {
            double x = -b / (2 * a);
            System.out.println("Solution: x = " + x);
        } else {
            System.out.println("There is no real solution.");
        }
    }
}

