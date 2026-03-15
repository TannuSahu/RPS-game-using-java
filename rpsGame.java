import java.util.Random;
import java.util.Scanner;
public class lec20_RockPaperScissor {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 0 for rock , 1 for Paper , 2 for Scissor ");

        //take input from the user
        int userInput = sc.nextInt();
        if (userInput==0){
            System.out.println("user choice : ROCK");
        }
        else  if (userInput==1){
            System.out.println("user choice : PAPER");
        }
        else if (userInput == 2){
            System.out.println("user choice : SCISSOR");
        }

        //computer's choice
        Random random = new Random();
        int computerInput = random.nextInt(3);

        if (computerInput==0){
            System.out.println("computer choice : ROCK");
        }
        else  if (computerInput==1){
            System.out.println("computer choice : PAPER");
        }
         else if (computerInput == 2){
            System.out.println("computer choice : SCISSOR");
        }

         //check for the RESULTS
        if (userInput==computerInput){
            System.out.println("DRAW");
        }
        else if(userInput == 0 && computerInput== 2 || userInput == 1 && computerInput== 0 || userInput == 2 && computerInput== 1  ){
            System.out.println("YOU WIN!");
        }
        else if(userInput == 0 && computerInput== 1 || userInput == 1 && computerInput== 2 || userInput == 2 && computerInput== 0 ){
            System.out.println("COMPUTER WIN!");
        }

    }
}
