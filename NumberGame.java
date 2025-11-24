import java.util.Scanner;
//-------------------------------task------------------------------------//
// Programmai jālasa un jāsaskaita veseli skaitļi, līdz lietotājs ievada 0 
//(0 kalpo kā “beigu” signāls).
//Lietotājs var ievadīt arī negatīvus skaitļus; tie tiek ignorēti, 
//bet neaptur programmu.
//  continue: Ja ievadītais skaitlis ir negatīvs, izvadīt ziņojumu 
//“Negatīvs skaitlis ignorēts” un turpināt nākamo iterāciju, 
//nepievienojot šo skaitli summai.
// break: Ja ievadītais skaitlis ir lielāks par 100, 
//izvadīt ziņojumu “Skaitlis > 100 – cikls apturēts” un pārtraukt ciklu, 
//neatverot turpmāku ievadi.
//-------------------------------task------------------------------------//

    // plan:
    // name user number set as 0 originally, then each time input is given, 
    // transfer it to a separate class which you add to the original 0/number,
    // then allow the user to input again to rewrite the previous value,
    // and repeat with the addition -- unless special events are triggered, such as
    // 0, >100 and negative numbers.


public class Main{
    public static void main(String[] args){
        int sum = 0;
        while(true){
            Scanner calc = new Scanner(System.in);
            System.out.println("Enter number: ");
            
            int ans = calc.nextInt();
            if(ans == 0){
                break;
            }else if(ans < 0){
                System.out.println("I will pretend I do not see.");
                continue;
            }else if(ans > 100){
                System.out.println("More than 100, that is illegal");
                break;
            }else{
                System.out.println("Number " + ans + " added");
                sum += ans;
                System.out.println("Total: " + sum);
                continue;
            }
        }
    }
}
