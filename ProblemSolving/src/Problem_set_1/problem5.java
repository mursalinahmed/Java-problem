/*Problem 5: Swap Two Numbers
Question: Swap two numbers using a temporary variable.
Sample Input: x = 10, y = 20
Sample Output: After swap, x = 20, y = 10 */
package Problem_set_1;
import java.util.Scanner;
public class problem5 {
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        System.out.print("ENter your First Variable 'X' : ");
        double x= input.nextDouble();
        System.out.print("Enter your Second Variable 'Y' : ");
        double y = input.nextDouble();

        double temp;
        System.out.println(" Before Swap Your two numbers are: x= " +x+ " and y= " +y);
       temp=x;
       x=y;
       y=temp;
       System.out.println("After SWap: x ="+x+ ", y= "+y);

    }

}
