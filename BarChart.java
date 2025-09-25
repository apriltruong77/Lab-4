import java.util.Random;

/**
 * Program Description
 * 1) creates int first, second, third
 * 2) randomNumbers generates a random number assigned to each int
 * 3) System prints "Number _ is: " + int (ex: number 1 is: first) for each int, prints out empty line
 * 4) System prints "NUMBER BAR CHART"
 * 5) System prints "Number 1: " and uses if else loop to determine # of stars printed determined by number of hundreds
 * if no stars print "<100 no stars" otherwise print number of stars for each 100
 * 6) repeat for numbers 2 and 3
 * 
 * @author Name, optional email
 * @version v1.0
 * @since date
 */
public class BarChart{ 
    public static void main (String[] args) {
        ////vars section
        int first, second, third;

        ////generate and assign random numbers section
        Random randomNumbers = new Random();
        
        first = randomNumbers.nextInt(1000);
        second = randomNumbers.nextInt(1000);
        third = randomNumbers.nextInt(1000);
        
        ////Print out numbers
        System.out.println("Number 1 is: " + first);
        System.out.println("Number 2 is: " + second);
        System.out.println("Number 3 is: " + third);
        System.out.println("");

        ////Bar Chart Section
        System.out.println("NUMBER BAR CHART");
        
        ////first stars
        System.out.print("Number 1: ");
        if (first<100)
        {
            System.out.print("<100 no stars");
        }
        else
        {
            for (int i = 0; i<first/100; i++)
            {
                System.out.print("*");
            }
        }
        System.out.println("");
        
        ////second stars
        System.out.print("Number 2: ");
        if (second<100)
        {
            System.out.print("<100 no stars");
        }
        else
        {
            for (int i = 0; i<second/100; i++)
            {
                System.out.print("*");
            }
        }
        System.out.println("");
        ////third stars
        System.out.print("Number 3: ");
        if (third<100)
        {
            System.out.print("<100 no stars");
        }
        else
        {
            for (int i = 0; i<third/100; i++)
            {
                System.out.print("*");
            }
        }
        System.out.println("");
    }////end main ()
}////end class