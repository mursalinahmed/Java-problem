/*Problem 2: Arithmetic Operations
Question: Write a program that takes two integers, performs addition, subtraction,
multiplication, and division, and displays the results.
Sample Input: a = 10, b = 5
Sample Output:
Addition: 15
Subtraction: 5
Multiplication: 50
Division: 2 */

package Problem_set_1;
import java.util.Scanner;

public class problem2 {
public static void main(String[]args){
    try { Scanner input = new Scanner(System.in);
     System.out.print("Enter first Number: ");
    double a= input.nextDouble();
    System.out.print("Enter your Second Number: ");
    double b= input.nextDouble();

    double sum= a+b;
    double sub= a-b;
    double multi =a*b;
    double div= a/b;

    System.out.println("YOur Adition is: "+sum);
    System.out.println("Your Substraction is: "+sub);
    System.out.println("YOur Multiplication is :"+multi);
    System.out.println("Your Division is: "+div);
        
    } catch (Exception e) {
        System.out.print(e);
    }
   




}
}
