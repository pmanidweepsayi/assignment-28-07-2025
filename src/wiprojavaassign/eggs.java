package wiprojavaassign;

public class eggs {
    public static void main(String[] args) {
        // Check if user has given a command-line argument
        if (args.length != 1) {
            System.out.println("Usage: java EggCounter <number_of_eggs>");
            System.out.println(args.length);
        }

        try {
            // Parse the input argument
            int totalEggs = Integer.parseInt(args[0]);

            // Calculate gross, dozen and leftover eggs
            int gross = totalEggs / 144;
            int remainingAfterGross = totalEggs % 144;

            int dozen = remainingAfterGross / 12;
            int leftover = remainingAfterGross % 12;

            // Output the result
            System.out.println("Your number of eggs is: " + gross + " gross, " +
                               dozen + " dozen, and " + leftover + " eggs.");

        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid integer number of eggs.");
        }
    }
}
