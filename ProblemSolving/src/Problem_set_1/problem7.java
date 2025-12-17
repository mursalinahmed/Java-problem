/*Problem 7: Determine Odd or Even
Question: Write a program to check if a number is odd or even.
Sample Input: num = 29
Sample Output: 29 is odd */
package Problem_set_1;
import java.util.Scanner;
public class problem7 {
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        System.out.print("Input a number : ");
        int num= input.nextInt();

    if (num %2 ==0) {
        System.out.println("Your number is EVEN");
    }
    else{
        System.out.println("Your number is ODD");
    }
    }

}
