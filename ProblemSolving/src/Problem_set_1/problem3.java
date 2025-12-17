/*Problem 3: Area of a Circle
Question: Write a Java program to calculate the area of a circle with a given radius.
Sample Input: radius = 7.5
Sample Output: Area of Circle: 176.71 */
package Problem_set_1;
import java.util.Scanner;
public class problem3 {
public static void main(String[]args){

    Scanner input = new Scanner(System.in);
    System.out.print(" Please Enter your Circle Redius: ");
    double radius= input.nextDouble();
    double area= 3.1416* radius* radius;
    
    System.out.println("ARea is: "+area);
}

}
