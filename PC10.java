import java.util.Scanner;

//purpose: Read 3 test scores and display each score and the average.
//Inputs: 3 test scores (double)
//Outputs: Each test score and the average (2 decimal places)

public class PC10 {
    public static void main(String[] args) {
        // Create a Scanner to read user input
        Scanner in = new Scanner(System.in);

        //Ask for three test scores
        System.out.print("Enter score 1: ");
        double score1 = in.nextDouble();
        System.out.print("Enter score 2: ");
        double score2 = in.nextDouble();
        System.out.print("Enter score 3: ");
        double score3 = in.nextDouble();

        //Calculate the average
        double average = (score1 + score2 + score3) / 3;

        //Display the average with two decimal places
        System.out.printf("Score 1: %.2f%n", score1);
        System.out.printf("Score 2: %.2f%n", score2);
        System.out.printf("Score 3: %.2f%n", score3);
        System.out.printf("Average: %.2f%n", average);

        in.close();//Close the scanner

    }
}
