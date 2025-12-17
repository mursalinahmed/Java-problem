/*Problem 8: Find Maximum of Two Numbers
Question: Write a program to find the maximum of two numbers.
Sample Input: a = 15, b = 25
Sample Output: The maximum number is: 25 */
package Problem_set_1;
import java.util.Scanner;
public class problem8 {
public static void main(String[] args) {
    Scanner input= new Scanner(System.in);
    System.out.print("Enter your First number 'a' = ");
    int a= input.nextInt();
    System.out.print("ENter your Second number 'b' = ");
    int b= input.nextInt();
    if(a>b){
        System.out.println("The maximum number is :"+a);
    }
    else{
        System.out.println("The meximum number is : "+b);
    }

}

}
