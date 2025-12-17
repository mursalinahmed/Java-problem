/*Problem 6: Simple Interest Calculator
Question: Calculate the simple interest based on principal, rate, and time.
Sample Input: principal = 10000, rate = 5, time = 3
Sample Output: Simple Interest: 1500.0 */
package Problem_set_1;
import java.util.Scanner;
public class problem6 {
public static void main(String[]args){

    Scanner input = new Scanner(System.in);
    System.out.print(" ENter your principal to Calculate Interest: ");
    double prin= input.nextDouble();
    System.out.println(" ");
    System.out.print("Enter your rate to Calculate Interest: ");
    double rate = input.nextDouble();
    System.out.println("");
    System.out.print("Enter your Time to Calculate Inerest: ");
    double time =input.nextDouble();
    System.out.println("");
    double Interest = prin * rate * time;
    System.out.println("Your Interest is : "+Interest);


}
}
