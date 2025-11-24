import java.util.Scanner;

public class myClass{
    public static void main(String args[]){
        int summ = 0;

          while(true){
            Scanner calc = new Scanner(System.in);
            System.out.println("Enter number: ");
            int answer = calc.nextInt();

            if(answer == 0){
                summ += answer;
                System.out.println("Total: " + summ);
                System.out.println("Game Over");
                break;
            }
            else if(answer > 100){
                summ += answer;
                System.out.println("Total: " + summ);
                System.out.println("Bigger than 100, game over");
                break;
            }
            else if(answer < 0){
                System.out.println("I do not see.");
                continue;
            }
            else{
                summ += answer;
                System.out.println("Total: " + summ);
                continue;
            }
          }
    }
}