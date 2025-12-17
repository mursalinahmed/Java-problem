/*Problem 2:
Question: Write a Java program to find the largest element in an integer array.
Sample Input:
Enter number of elements: 4
Enter elements: 3 5 9 2
Sample Output: Largest element: 9
 */
package Problem_set_2;
import java.util.*;
public class Problem2 {
    public static void main(String[]args){
        Scanner input= new Scanner (System.in);
        System.out.print("Enter your 4 elements: ");
       
        int[] arr = new int[4];
        for( int i=0; i<4; i++){
            arr[i]=input.nextInt();
        }
int larg = arr[0];
for (int i = 0; i <4; i++) {
    if( arr[i]> larg ){
        larg = arr[i];
    }
} System.out.println("largets num: "+larg);
    }

 }
