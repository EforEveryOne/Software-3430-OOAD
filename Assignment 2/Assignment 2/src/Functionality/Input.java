package Functionality;


import java.util.Scanner;

// Boundary
// get and validate user input in a singleton pattern.
// rough draft since we dont have a testable game yet, since input/output is needed to before we can start a battle
// also changed from normal class to ENUM since that is the preferred singleton pattern.

/**
 * Controls input
 */
public enum Input {

    /**
     * Only One Instance of this class
     */
    INSTANCE;


    private final Scanner scanner = new Scanner(System.in);


    // get generic String input (for player or pet name)

    /**
     * gets input from console
     * @param prompt prompt for the user that will be printed
     * @return string that was collected from the console
     */
    private String getNonEmptyString(String prompt)
    {
        String input;
        do
        {
            System.out.print(prompt);
            input = scanner.nextLine().trim();
            if (input.isEmpty())
            {
                System.out.println("Input cannot be empty. Please try again.");
            }
        }
        while (input.isEmpty());
        return input;
    }

    // get pet name input for the game

    /**
     * prompts player to enter a name and gets name
     * @return player's name collected from console
     */
    public String getPlayerName()
    {
        return getNonEmptyString("Enter player name: ");
    }

    /**
     * prompts player to enter a pet name and gets pet name
     * @return pet's name collected from console
     */
    // get pet name input for the game
    public String getPetName()
    {
        return getNonEmptyString("Enter pet name: ");
    }

    // get number of fights input for the game

    /**
     * prompts player to enter number of fights
     * @return number of fights colelcted from console
     */
    public int getNumberOfFights()
    {
        return getValidatedInt("Enter number of fights: ", 1, Integer.MAX_VALUE);
    }

    public int getGameModeChoice() {
        System.out.println("\nSelect a game mode to play: ");
        System.out.println("1. Exhibition Fight (Single Fight)");
        System.out.println("2. Battle (Multiple Fights)");
        System.out.println("3. Season Mode (Round-Robin Tournament)");

        return getValidatedInt("Enter your choice (1-3): ", 1, 3);
    }



    public int getNumberOfPlayers() {
        return getValidatedInt("Enter number of players: ", 0, Integer.MAX_VALUE);
    }


    public int wantAIPlayers() {
        String input;
        while (true) {
            System.out.print("Do you want to include AI players? (y/n): ");
            input = scanner.nextLine().trim().toLowerCase();
            if (input.equals("y") || input.equals("yes")) {
                return getNumberOfAIPlayers();
            } else if (input.equals("n") || input.equals("no")) {
                return 0;
            } else {
                System.out.println("Please enter y or n.");
            }
        }
    }

    public int getNumberOfAIPlayers() {
        return getValidatedInt("Enter the number of AI players (enter 0 for no AI players): ", 0, Integer.MAX_VALUE);
    }




    /**
     * prompts player to enter random seed
     * @return random seed collected from console
     */
    public int getRandomSeed()
    {
        while (true) {
            try {
                System.out.print("Enter random seed (any whole number): ");
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter any valid whole number.");
            }
        }
    }

    // get pet HP input for the game

    /**
     * prompts player to enter pet's hp value
     * @return pet's hp value collected from console
     */
    public double getStartingHP() {
        double hp = -1;
        while (hp <= 0) {
            try {
                System.out.print("Enter pet starting HP (> 0): ");
                hp = Double.parseDouble(scanner.nextLine().trim());
                if (hp <= 0) {
                    System.out.println("HP must be greater than 0. Please try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a numeric value for HP.");
            }
        }
        return hp;
    }

    // get pet type input for the game: 1 = Power, 2 = Speed, 3 = Intelligence

    /**
     * prompts player to enter a number to choose pet's type
     * @return integer collected to determine type of pet
     */
//    public int getPetType() {
//        return getValidatedInt("Choose pet type (1 = Power, 2 = Speed, 3 = Intelligence): ", 1, 3);
//    }

    // Change to accommodate current AI setup
    public int getPetType() {
        return getValidatedInt("Choose pet type (0 = Power, 1 = Speed, 2 = Intelligence): ", 0, 2);
    }


    // get skill choice for the game: 1 = Rock Throw, 2 = Scissors Poke, 3 = Paper Cut,
    // 4 = Shoot The Moon, 5 = Reversal Of Fortune
    /**
     * prompts player to enter an integer for choice of skill
     * @param petName pet that is choosing a skill
     * @return collected integer from console
     */
    public int getSkillChoice(String petName) {
        return getValidatedInt(
                "Choose a skill for " + petName +" (1 = Rock Throw, 2 = Scissors Poke," +
                        "3 = Paper Cut, 4 = Shoot The Moon, 5 = Reversal Of Fortune): ",
                1, 5
        );
    }

    public int getPredictionChoice() {
        return getValidatedInt(
                "Predict your opponent's move (1 = Rock Throw, 2 = Scissors Poke," +
                        "3 = Paper Cut, 4 = Shoot The Moon, 5 = Reversal of Fortune): ",
                1, 5
        );
    }



    // Generic int (for pet type / skill selection)

    /**
     * prompts player to enter an integer
     * @param prompt prompt printed
     * @param min minimum integer
     * @param max maximum integer
     * @return accepted integer
     */
    private int getValidatedInt(String prompt, int min, int max) {
        int input = min - 1;
        while (input < min || input > max) {
            try {
                System.out.print(prompt);
                input = Integer.parseInt(scanner.nextLine().trim());
                if (input < min || input > max) {
                    System.out.println("Invalid choice. Please enter a number between " + min + " and " + max + ".");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a numeric value.");
            }
        }
        return input;
    }

    /**
     * prompts player to enter a letter for whether the wish to play again
     * @return true if player does want to play again
     */
    public boolean playAgain() {
        String input;
        while (true) {
            System.out.print("Do you want to play again? (y/n): ");
            input = scanner.nextLine().trim().toLowerCase();
            if (input.equals("y") || input.equals("yes")) {
                return true;
            } else if (input.equals("n") || input.equals("no")) {
                return false;
            } else {
                System.out.println("Please enter y or n.");
            }
        }
    }


    /**
     * closes scanner
     */
    public void close() {
        scanner.close();
    }
}