import java.util.Scanner;
import java.math.BigDecimal;
import java.math.RoundingMode;


//Purpose: Compute tax (6.75%), tip (15% of meal + tax), and final total
//Inputs: Meal charge (before tax and tip) (double)
//Output: Meal, tax, tip, final total (2 decimal places)

/*  BigDecimal number = new BigDecimal("123.4567");
// Round to 2 decimal places using HALF_UP (round half up)
BigDecimal roundedNumber = number.setScale(2, RoundingMode.HALF_UP); 
// roundedNumber will be 123.46 */

public class PC13 {
    public static void main(String[] args) {
        //constants
        final double TAX_RATE = 0.0675; //6.75% sales tax
        final double TIP_RATE = 0.20; //15% tip

        //Input
        Scanner in = new Scanner(System.in);
        System.out.print("Enter the meal charge: ");
        double meal = in.nextDouble();

        //Processing
        double tax = meal * TAX_RATE; //compute tax
        //BigDecimal bigDecimalValue = new BigDecimal(Double.toString(tax));
        //BigDecimal taxValue = bigDecimalValue.setScale(2, RoundingMode.HALF_UP); 

        //Math.round(tax);
        double subtotal = meal + tax; //meal + tax
        BigDecimal bigDecimalValue2 = new BigDecimal(Double.toString(subtotal));
        BigDecimal subtotalValue = bigDecimalValue2.setScale(2, RoundingMode.HALF_UP);
        
        //Math.round(subtotal);
        double tip = subtotal * TIP_RATE; //compute tip
        BigDecimal bigDecimalValue3 = new BigDecimal(Double.toString(tip));
        BigDecimal tipValue = bigDecimalValue3.setScale(2, RoundingMode.HALF_UP);

       // double total = subtotal + tip; //final total
        BigDecimal totalSum = subtotalValue.add(tipValue); //final total
        //BigDecimal bigDecimalValue4 = new BigDecimal(Double.toString(totalSum));
        //BigDecimal totalValue = bigDecimalValue4.setScale(2, RoundingMode.HALF_UP);

        //Output
        System.out.printf("Meal: $ %.2f%n", meal);
        System.out.printf("Tax (6.75%%):$ %.2f%n" , tax);
        System.out.printf("Tip (20%%): $ %.2f%n", tip);
        //System.out.println(taxValue);
        System.out.printf("Final total: $ %.2f%n", totalSum);

        in.close(); //close the scanner
    }
}
