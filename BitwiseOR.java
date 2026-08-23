import java.util.Scanner;

class BitwiseOR {
     static void main() {
         Scanner input = new Scanner(System.in);
         System.out.println("Showcasing Bitwise OR operator\n");
         System.out.print("Please enter the First number: ");
         int first = input.nextInt();
         System.out.print("Please enter the Second number: ");
         int second = input.nextInt();


         int result = first|second;
         System.out.println("result is "+result);
     }
}
