package Functionality;
import java.util.Random;

/*
Randomizer Class implemented with enumeration singleton pattern to quick generate
common needed values
*/
public enum RandomClass {
    INSTANCE; // The single instance of the Randomizer Class

    //Random object used for random value generation
    private Random randomGen = new Random();

    //Method for Generating random damage with base values to save time
    public double generateRandomDamage()
    {
        return randomGen.nextDouble(0,5);
    }

    // so we can set it for user input or testing
    public void setSeed(int seed) {
        this.randomGen = new Random(seed);
    }

}