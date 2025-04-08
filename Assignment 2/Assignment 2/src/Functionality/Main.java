package Functionality;

/**
 * Runs the game
 */
// Entity
public class Main {


    /**
     * main method
     * @param args (no clue)
     */
    public static void main(String[] args)
    {

        Output.INSTANCE.print("Inside main -- testing");

        GameControl gameControl = new GameControl();
        gameControl.setupGame(); // this is manual input mode for user input to setup the game

        //gameControl.setupGameWithHardcodedValues(); // this is for the hardcoded tests the prof will use. for testing

        Output.INSTANCE.print("Game setup test completed. (much still not implemented yet)");

    }
}