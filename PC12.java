import java.util.Scanner;

//Purpose: For a given city name, show length, uppercase, lowercase, and first character.
//Inputs: City name (String)
//Outputs: Length, uppercase, lowercase, first character

public class PC12 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        //Ask user for favorite city
        System.out.print("Enter the name of your favorite city: ");
        String city = in.nextLine();

        //String operations
        int length = city.length(); //character count
        String upper = city.toUpperCase(); //uppercase
        String lower = city.toLowerCase(); //lowercase
        String first; 
        if (length > 0){
            first = String.valueOf(city.charAt(0)); //first character
        } else {
            first = "(none)";

        }

        //Display results
        System.out.println("Number of characters: " + length);
        System.out.println("Uppercase: " + upper);
        System.out.println("Lowercase: " + lower);
        System.out.println("First character: " + first);

        in.close(); //Close the scanner
    }
}
