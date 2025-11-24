import java.util.Scanner;
//----------------------------if else statements----
// public class FizzBuzz{
//     public static void main(String args[]){
//     Scanner myObj = new Scanner(System.in);
//     System.out.println("Enter a number: ");
//     String userNumber = myObj.nextLine();
//     int userNum = Integer.parseInt(userNumber);

//     int three = (userNum % 3);
//     int five = (userNum % 5);
//     int fifteen = three + five;

//     if (three == 0 && five != 0){
//         System.out.println("Fizz"); 
//     }
//     else if (five == 0 && three != 0){
//          System.out.println("Buzz"); 
//     }
//     else if (fifteen == 0){
//             System.out.println("FizzBuzz"); 
//     }
//   }
// }

//----------------------------ternary operator----
public class FizzBuzz{
    public static void main(String args[]){
    Scanner myObj = new Scanner(System.in);
    System.out.println("Enter a number: ");
    String userNumber = myObj.nextLine();
    int userNum = Integer.parseInt(userNumber);

    int three = (userNum % 3);
    int five = (userNum % 5);
    int fifteen = three + five;

    String message = (fifteen == 0) ? "FizzBuzz"
                        : (three == 0) ? "Fizz"
                        : (five == 0) ? "Buzz"
                        : "Your number " + userNum + " is shit";
        System.out.println(message);
    }
}