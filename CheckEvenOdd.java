import java.util.Scanner;

class CheckEvenOdd {
     static void main() {
         Scanner input =new Scanner(System.in);
         System.out.println("Welcome to check Even or Odd using the Bistiwse Operators\n");
         System.out.print("Enter the First numeber: ");
         int num =input.nextInt();
         if ((num &1) ==1){
             System.out.println("Your number is odd");

         }
         else{
             System.out.println("Your number is even");
         }


     }
}
