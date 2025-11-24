import java.util.Scanner;
import java.lang.Math;

// plan:
// create random numbers and user input number. 
// create try attempts
// add if..else, where the programm analyzes is the input is less or more than
// the random number. Each guess, you -1 from the attempts.
// while attempts > 0, continue

public class myClass{
    public static void main(String args[]){
        int attempts = 10;
        int randomNum = (int)(Math.random()*101);

            while(attempts > 0){
                Scanner calc = new Scanner(System.in);
                System.out.println("Guess number: ");
                int guess = calc.nextInt();
            
                if (guess < randomNum){
                    attempts = attempts - 1;
                    System.out.println("You number is smaller than the randee");
                    System.out.println(attempts + " attempts remaining.");
                    continue;
                }
                else if (guess > randomNum){
                    attempts = attempts - 1;
                    System.out.println("You number is bigger than the randee");
                    System.out.println(attempts + " attempts remaining.");
                    continue;
                }
                else{
                    System.out.println("You guessed!");
                    int points = attempts * 10;
                    System.out.println("You have " + points + " points");
                    attempts = 0;
                    break;
                }
            }

            while(attempts == 0){
                int points = attempts * 10;
                System.out.println("Game Over!");
                Scanner question = new Scanner(System.in);
                System.out.println("Try again? Y/N: ");
                String yn = question.nextLine();
                if (yn.equals("Y")){
                    attempts = 10;
                    randomNum = (int)(Math.random()*101);
                    continue;
                }
                else{
                    break;
                }
            }
        }
    }