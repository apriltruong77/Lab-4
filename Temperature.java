import java.util.Scanner;

/**
 * Program Description
 * 1) User inputs a whole number (inputTemp) and C or F (inputUnit) to convert into a different temp, capitizes first character
 * 2) If inputUnit is not C or F, the system keeps them in a while loop until they type C or F 
 * 3) If the inputUnit is F, inputTemp is converted to Celsius and assigned to output, system prints output in degrees Celsius 
 * 4) If the inputUnit is C, inputTemp is converted to Fahrenheit and assigned to output, system prints output in degrees Fahrenheit
 * 5) Do while allows users to continue converting temps if user inputs "yes", otherwise end
 * 
 * @author April Truong, atruong010@student.sdccd.edu
 * @version v1.1
 * @since 9/22/2025
 */

public class Temperature{ 
    public static void main (String[] args){
        ////vars section
        double inputTemp, output;
        char inputUnit;
        String input;

        Scanner keyboard = new Scanner(System.in);
        do{
            System.out.print("Enter a whole number, a space, and C or F: ");

            inputTemp = keyboard.nextDouble();
            inputUnit = keyboard.next().toUpperCase().charAt(0);

            while (!(inputUnit == 'C' || inputUnit =='F')) 
            ////while loop pit.  You want a 'C' OR 'F', if a user enters this
            ////you want to keep them out.  So how do you do the opposite?
            ////How about using !
            {
                System.out.print("Enter C or F: ");
                inputUnit = keyboard.next().toUpperCase().charAt(0);
                ////If a user is in the while pit, tell them want you want to get
                ////them out by entering 'C' OR 'F'.  Grab the char, just like above
                ////before the while pit.     
            }
 
            ////compute output (F->C).  Assuming you collected an int from the user, you will need
            ////to cast part of the equation as a double or using a double in the equation (ie 5.0).
            ////then nicely format (think printf here) the output to one decimal place.  
            ////%d is for int, %c is for char, %f along with precision for double
            if (inputUnit == 'F')
            {
               output = (inputTemp - 32) * 5/9;
               System.out.printf("%.1f C\n", output);
            }
            else
            ////You will need to cast part of the equation as a double or use a double (ie 5.0).
            ////then nicely format (think printf here) the output to one decimal place.  
            ////%d is for int, %c is for char, %f along with precision for double
            {
                output = inputTemp * 9/5 + 32;
                System.out.printf("%.1f F\n", output);
            }
            System.out.println("Enter yes to calculate another tempurature");
            input = keyboard.next();
        }while(input.equalsIgnoreCase("yes"));
    }//// end main ()
}//// end class