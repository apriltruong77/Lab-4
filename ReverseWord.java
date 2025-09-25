import java.util.Scanner;

/**
 * Program Description
 * 1) User inputs list of words ending with quit
 * 2) users input (separated by a space) is assigned to word
 * 3) while loop runs until it hits quit (runs for every one except quit)
 * 4) remaining and firstLetter assigned to combined (ex: if word was java, combined is avaj)
 * 5) for loop flips combined and assigns it to flipped, continues until all characters flip
 * 6) if flipped equal word, system prints (word + " works");
 * 7) if flipped doesn't equal word, system prints (word + " does not works");
 * 8) String word is assigned the next word in the users input separated by a space
 * 
 * @author April Truong, atruong010@student.sdccd.edu
 * @version v1.1
 * @since 9/22/2025
 */

public class ReverseWord{
    public static void main (String[] args){
        ////vars section
        String word, remaining, combined, flipped;
        char firstLetter;

        Scanner keyboard = new Scanner(System.in);
        
        System.out.print("Enter words separated by a space ending with the word quit: ");
        word = keyboard.next().toLowerCase();
            ////this program allows for adding all words with quit as last word
            ////you can get the first word using .next() and forcing .toLowerCase();
            ////Since we don't know how many words, best to use a while. Create while loop (pit) looking
            ////for the word quit, since we don't want "quit' to work, think ! here
            while (!(word.equals("quit")))
                {
                combined = "";
                flipped = "";
                firstLetter = word.charAt(0);
                remaining = word.substring(1);
                combined = remaining + firstLetter;
                for (int i = combined.length()-1; i >= 0; i--)
                {
                    flipped += combined.charAt(i);
                }
                if (flipped.equals(word))
                    {
                        ////Print out <word> works
                        System.out.println(word + " works");
                    }
                    else
                    {
                        ////Print out <word> does not work
                        System.out.println(word + " does not work");
                    }
                word = keyboard.next().toLowerCase();
            } ////end while
        }
    }////end main ()
////end class