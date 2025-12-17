/*Question: Write a Java program to find the sum of all elements in an integer array.
Sample Input:
Enter number of elements: 5
Enter elements: 1 2 3 4 5
Sample Output: Sum of array elements: 15 */
package Problem_set_2;
import java.util.Scanner;
public class problem1 {
public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
 System.out.print("Enter your numbers of  Element: ");
  int num= input.nextInt();
  int [] arr= new int [num];
        int sum = 0;
        System.out.print("Input Your elements: ");
        

        for ( int i = 0; i <arr.length ; i++) { 
         arr[i]= input.nextInt();
          sum+= arr[i];
        }
        System.out.println(sum);
}
}
