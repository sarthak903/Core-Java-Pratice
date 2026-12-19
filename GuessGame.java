import java.util.Scanner;

public class GuessGame {
    int random;
     GuessGame(){
         random =(int)Math.ceil(Math.random()*100);

         }

    int guess(int guessNumeber){
         return guessNumeber-random;
         }

    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
GuessGame game = new GuessGame();
        System.out.println("Welcoemm to the game of guessint the numebrs");
int guess;
int result;
do{
    System.out.println("Guess the numebr");
    guess= input.nextInt();
    result = game.guess(guess);
    if(result==0){
        System.out.println("Your guess is correct");
    }
    else if (result > 0) {
        System.out.println("Your guess is higher");

    }
    else {
        System.out.println("Your guess is lower");
    }

}while(result!=0);
    }
     }

