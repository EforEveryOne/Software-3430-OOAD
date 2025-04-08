package Functionality;
import java.util.Random;

/*
Randomizer Class implemented with enumeration singleton pattern to quick generate
common needed values
*/

/**
 * Handles tha Random Values
 */
public enum RandomClass {
    /**
     * Only one Instance of this Class
     */
    INSTANCE; // The single instance of the Randomizer Class

    //Random object used for random value generation
    private Random randomGen = new Random();

    //Method for Generating random damage with base values to save time

    /**
     * generates random damage
     * @return random damage
     */
    public double generateRandomDamage()
    {
        return randomGen.nextDouble(0,5);
    }

    // so we can set it for user input or testing

    /**
     * sets random seed
     * @param seed random seed
     */
    public void setSeed(int seed) {
        this.randomGen = new Random(seed);
    }

}