import java.util.Scanner;


//---------- task 3

// class Main {
//   public static void main(String[] args) {
//     Scanner myObj = new Scanner(System.in);
//     System.out.println("Enter something");
//     String userName = myObj.nextLine();
//     System.out.println(userName); 
//   }
// }


//---------- task 4

// class notMain {
//   public static void main(String[] args) {
//     Scanner myObj = new Scanner(System.in);
//     System.out.println("Enter a number");
//     String userNumber = myObj.nextLine();
//     int userNum = Integer.parseInt(userNumber);

//     int total = (userNum % 2);

//     if (total == 0){
//         System.out.println(userNum + " is even"); 
//     }
//     else{
//         System.out.println(userNum + " is odd"); 
//     }
//   }
// }

//------------------task 4 with ternary 
class notMain {
  public static void main(String[] args) {
    Scanner myObj = new Scanner(System.in);
    System.out.println("Enter a number");
    String userNumber = myObj.nextLine();
    int userNum = Integer.parseInt(userNumber);

    int total = (userNum % 2);

     String message = (total == 0) ? "Even"
                        : (total != 0) ? "Odd"
        System.out.println(message);
  }
}

