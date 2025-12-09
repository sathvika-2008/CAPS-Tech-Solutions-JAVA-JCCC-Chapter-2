import java.util.Scanner;

//Purpose: Build a short story with user-provided words. (Like mad-libs)
//Inputs:name, age, city, college, profession, animal, pet's name
//Outputs: A short story with the user's words inserted.

public class PC18 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        //Prompt for and read inputs
        System.out.print("Enter your name: ");
        String name = in.nextLine();

        System.out.print("Enter your age: ");
        int age = in.nextInt();

        in.nextLine(); //Consume the leftover newline

        System.out.print("Enter the name of a city: ");
        String city = in.nextLine();

        System.out.print("Enter the name of a college: ");
        String college = in.nextLine();

        System.out.print("Enter a profession: ");
        String profession = in.nextLine();

        System.out.print("Enter a type of animal: ");
        String animal = in.nextLine();

        System.out.print("Enter a pet's name: ");
        String petName = in.nextLine();

        // Capitalize proper nouns (first letter upper, rest lower)
        if (name.length() > 0)
            name = name.substring(0, 1).toUpperCase() + name.substring(1).toLowerCase();
        if (city.length() > 0)
            city = city.substring(0, 1).toUpperCase() + city.substring(1).toLowerCase();
        if (college.length() > 0)
            college = college.substring(0, 1).toUpperCase() + college.substring(1).toLowerCase();
        if (petName.length() > 0)
            petName = petName.substring(0, 1).toUpperCase() + petName.substring(1).toLowerCase();

        // Force non-proper nouns to lowercase
        profession = profession.toLowerCase();
        animal = animal.toLowerCase();

        //Build and display the story
        String story = "There once was a person named " + name + " who lived in " + city + ".\n" +
                       "At the age of " + age + ", " + name + " went to college at " + college + ".\n" +
                       name + " graduated and went to work as a " + profession + ".\n" +
                       "Then, " + name + " adopted a(n) " + animal + " named " + petName + ".\n" +
                       "They both lived happily ever after!";

        System.out.println("\n" + story);

        in.close(); //Close the scanner
    }
}