/*Problem 9: Compute Average of Three Numbers
Question: Write a Java program to compute the average of three numbers.
Sample Input: num1 = 8.5, num2 = 7.3, num3 = 9.8
Sample Output: Average: 8.533333333333333 */
package Problem_set_1;
import java.util.Scanner;
public class problem9 {
    public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
        System.out.print("Enter how much number you want to avarage: ");
        int n= input.nextInt();
        double sum=0;
  
      for (int i = 1; i < n+1; i++) {
       System.out.print("Please ENter your "+i+"th number: ");
            double num= input.nextDouble();
            sum+=num;
        }
      
        double avg = sum/n;
        System.out.println("Your avarage is : "+avg);

    }

}
