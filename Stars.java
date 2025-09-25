import java.util.Scanner;

/**
 * Program Description
 * 1) int width, line, spaces, stars created
 * 2) User inputs max width for stars, assigned to width
 * 3) if width is an even number, add one
 * 4) for loop creates top half of star, determines number of lines created, lines increase by 1 and spaces decrease 
 * by 1 per every iteration
 * 5) inner for loop determines number of spaces per line, prints " " until int i is less than spaces
 * 6) inner for loop determines number of stars printed, increases stars every iteration
 * 7) prints a new line after printing spaces and stars
 * 8) for loop creates bottom half of star, loops until lines > 0 and decreases lines by 1 and increases stars by 1
 * 9) inner for loop loops i = 1 up to spaces, prints " " every iteration
 * 10) inner for loop loops stars = 1 up to line*2-1, adds stars by 1 
 * 11) for loop prints out next line
 * 
 * @author April Truong, atruong010@student.sdccd.edu
 * @version v1.3
 * @since 9/22/2025
 */

public class Stars{
    public static void main (String args[]){
        ////vars section
        int width, line, spaces, stars;
        
        Scanner keyboard = new Scanner(System.in);
        
        System.out.print("Enter max width for stars: ");
        width = keyboard.nextInt();
        
        if (width%2==0)
        {
            width += 1;
        }

        ////top half section
        for (line=1,spaces=width/2;line<=width/2+1;line++,spaces--){ ////how many lines should be based on width
            for (int i=1;i<=spaces;i++){ 
                System.out.print(" ");
            }
            for (stars=1;stars<=line*2-1;stars++){ 
                System.out.print("*");
            }
            System.out.println(""); 
        }
        
        for (line=width/2,spaces=1;line>0;line--,spaces++){ 
            for (int i=1;i<=spaces;i++){ 
                System.out.print(" ");
            }
            for (stars=1;stars<=line*2-1;stars++){  
                System.out.print("*");
            }
            System.out.println(""); 
        }
        
        ////bottom half
    }  ////end main()
} ////end class