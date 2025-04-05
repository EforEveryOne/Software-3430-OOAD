package Pets.Types;

import Pets.Pet;
import Pets.Skills.*;
import Players.Player;

public class SpeedPet extends Pet {
    private PetTypes petType = PetTypes.SPEED;

    private int UID;
    private double hp;
    private boolean isAwake = true;
    private double currentHp = hp;

    private Skills[] skillOrder;
    private String petName;

    private String playerName;


    public SpeedPet(String petName, int UID, double hp, String playerName) {
        super(petName, UID, hp, playerName, PetTypes.SPEED);
//        this.petName = petName;
//        this.UID = UID;
//        this.hp = hp;
//        this.playerName = playerName;
    }
}
