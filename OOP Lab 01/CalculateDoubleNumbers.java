import javax.swing.JOptionPane;
public class CalculateDoubleNumbers {
    public static void main(String[] args){
        String strNum1, strNum2;
        double num1, num2;
        String strNotification = "";

        strNum1 = JOptionPane.showInputDialog(null,
            "Please input the first number:", "Input the first number", JOptionPane.INFORMATION_MESSAGE);
        strNum2 = JOptionPane.showInputDialog(null,
            "Please input the second number:", "Input the second number", JOptionPane.INFORMATION_MESSAGE);

        num1 = Double.parseDouble(strNum1);
        num2 = Double.parseDouble(strNum2);

        double sum = num1 + num2;
        double diff = num1 - num2;
        double prod = num1 * num2;
        strNotification += "Sum: " + sum;
        strNotification += "\nDifference: " + diff;
        strNotification += "\nProduct: " + prod;
        if (num2 != 0) {
            double quotient = num1 / num2;
            strNotification += "\nQuotient: " + quotient;
        } else {
            strNotification += "\nQuotient: Cannot divide by zero.";
        }

        JOptionPane.showMessageDialog(null, strNotification, "Calculation Results", JOptionPane.INFORMATION_MESSAGE);
        System.exit(0);
    }
}
