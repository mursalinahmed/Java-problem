/*Problem 10: Sum of Digits
Question: Write a program to calculate the sum of digits of a given number.
Sample Input: number = 1234
Sample Output: Sum of digits: 10 */
package Problem_set_1;
import java.util.Scanner;
public class problem10 {
     public static void main(String[]args){
        Scanner input = new Scanner(System.in);
        int temp, num,r;
        int sum=0;
        System.out.print("Enter your Number: ");
        num= input.nextInt();
        temp = num;
         while(temp!=0){
            r= temp%10;
            sum = sum+r;
            temp=temp/10;
         }
System.out.print(" Your sum of digit is : "+sum);
     }
}
