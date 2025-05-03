package Pets;

import Functionality.AIRandom;
import Functionality.Input;
import Pets.Types.IntelligencePet;
import Pets.Types.PowerPet;
import Pets.Types.SpeedPet;
import Players.Types.PlayerTypes;

/**
 * Creates a Pet
 */
public class PetFactory {
    private String playerName;
    private String petName;
    private double hp;
    private int UID = 0;
    private PlayerTypes playerType;
    private int aiNum = 0;

    /**
     * PetFactory Constructor
     */
    public PetFactory() {

    }

    /**
     * creates a pet object
     * @return finished pet object
     */
    public Pet createPet(String playerName, String petName, double hp, PlayerTypes playerType, int petType) {
        UID++;


        this.hp = hp;
        this.playerType = playerType;
        int choice = 0;

        if(playerType == PlayerTypes.HUMAN){
            this.playerName = playerName;
            this.petName = petName;
            choice = petType;
        }
        else{
            choice = AIRandom.INSTANCE.chooseType();
            aiNum++;
            this.playerName = "AI " + aiNum;
            this.petName = "AI Pet " + aiNum;
        }
        

        if(choice == 1) {
            return new PowerPet(petName, UID, hp, playerName);
        }
        else if(choice == 2) {
            return new SpeedPet(petName, UID, hp, playerName);
        }
        else if(choice == 3) {
            return new IntelligencePet(petName, UID, hp, playerName);
        }
        else{
            return null;
        }
    }
}
