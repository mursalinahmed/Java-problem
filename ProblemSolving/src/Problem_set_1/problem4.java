/*Problem 4: Temperature Conversion
Question: Convert temperature from Celsius to Fahrenheit using the formula F = (C * 9/5) +32.
Sample Input: Celsius = 25
Sample Output: Temperature in Fahrenheit: 77.0
 */
package Problem_set_1;
import java.util.Scanner;
public class problem4 {
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        System.out.print("Please Enter your Temperature in Celsius: ");
        double C = input.nextDouble();
        double Fahrenheit= (C* 9/5) +32;
        
        System.out.println("Your Temperature in Farenheit is : "+Fahrenheit);
    }

}
