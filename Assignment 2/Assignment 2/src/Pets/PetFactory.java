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
    public Pet createPet() {
        UID++;

        this.playerName = Input.INSTANCE.getPlayerName();
        this.petName = Input.INSTANCE.getPetName();
        this.hp = Input.INSTANCE.getStartingHP();
        this.playerType = PlayerTypes.HUMAN;

        int choice = Input.INSTANCE.getPetType();
        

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

    public Pet createAiPet(){
        UID++;
        aiNum++;
        this.playerName = "AI " + aiNum;
        this.petName = "AI Pet " + aiNum;
        this.hp = 100; // elijah add stuff to make player choose it I guess
        this.playerType = PlayerTypes.COMPUTER;
        int choice = AIRandom.INSTANCE.chooseType();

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
