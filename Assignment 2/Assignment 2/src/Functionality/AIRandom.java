package Functionality;

import java.util.Random;

public enum AIRandom {
    /**
     * Only one Instance of this Class
     */
    INSTANCE; // The single instance of the Randomizer Class

    //Random object used for random value generation
    private Random randomGen = new Random(7);

    public int chooseType(){
        return randomGen.nextInt(4);
    }
    public int chooseSkill(){
        return randomGen.nextInt(6);
    }

}
