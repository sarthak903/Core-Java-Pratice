import java.util.Scanner;

class BitwiseAND {
     static void main() {
         Scanner input = new Scanner(System.in);
         System.out.println("Showcasing bitwise AND operator\n");
         System.out.print("Please enter the first number:");
         int first = input.nextInt();
         System.out.print("Please enter the second number:");
         int second = input.nextInt();

         int result = first&second;
         System.out.println("result is "+result);
     }
}
