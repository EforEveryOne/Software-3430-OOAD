package Pets.Types;

import Pets.Pet;
import Pets.Skills.*;
import Players.Player;

public class IntelligencePet extends Pet {
    private PetTypes petType = PetTypes.INTELLIGENCE;

    private int UID;
    private double hp;
    private boolean isAwake = true;
    private double currentHp = hp;

    private Skills[] skillOrder;
    private String petName;

    private String playerName;




    public IntelligencePet(String petName, int UID, double hp, String playerName) {
        super(petName, UID, hp, playerName, PetTypes.INTELLIGENCE);
//        this.petName = petName;
//        this.UID = UID;
//        this.hp = hp;
//        this.playerName = playerName;
    }
}
