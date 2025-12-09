//This program will displau a symmetrical star pattern
public class PC4 {
    public static void main(String[] args) {
        int maxStars = 7; //Widest row in the pattern

        //The first loop prints the top half of the pattern
        for(int stars = 1; stars <= maxStars; stars += 2){
            int spaces = (maxStars - stars) / 2; //# of spaces before stars

            //Print the spaces
            for(int s = 0; s < spaces; s++)
                System.out.print(" ");

            //Print the stars
            for(int k = 0; k < stars; k++)
                System.out.print("*");

            //Move to the next line
            System.out.println();
            
        }

        //The second loop prints the bottom half of the pattern
        for(int stars = maxStars - 2; stars >= 1; stars -= 2){
            int spaces = (maxStars - stars) / 2; //# of spaces before stars

            //Print the spaces
            for(int s = 0; s < spaces; s++)
                System.out.print(" ");

            //Print the stars
            for(int k = 0; k < stars; k++)
                System.out.print("*");

            //Move to the next line
            System.out.println();
            
        }
    }

}
