public class PC2 {

        public static void main(String[] args) {
        //Declare variables to hold the first, middle, and last name.
        String firstName = "Shreya";
        String middleName = "Sathvika";
        String lastName = "Ella";

        //Extract the first letter of each name to form initials.
        char firstInitial = firstName.charAt(0);
        char middleInitial = middleName.charAt(0);
        char lastInitial = lastName.charAt(0);

        //Display the full names on seperate lines.
        System.out.println("First Name: " + firstName);
        System.out.println("Middle Name: " + middleName);
        System.out.println("Last Name: " + lastName);

        //Display the initials (with periods).
        System.out.println("Initials: " + firstInitial + "." + middleInitial + "." + lastInitial + ".");

    }
}
