package Functionality;
import java.util.Random;

/*
Randomizer Class implemented with enumeration singleton pattern to quick generate
common needed values
*/
public enum RandomClass {
    INSTANCE; // The single instance of the Randomizer Class

    //Random object used for random value generation
    Random Randomgen = new Random();
    public int generateRandomDamage()
    {
        return Randomgen.nextInt(0,5);
    }
}