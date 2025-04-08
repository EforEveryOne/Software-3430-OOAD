package Pets.Types;

import Pets.Pet;
import Pets.Skills.*;
import Players.Player;

/**
 * Speed Type Pet
 */
public class SpeedPet extends Pet {
    private PetTypes petType = PetTypes.SPEED;

    private int UID;
    private double hp;
    private boolean isAwake = true;
    private double currentHp = hp;

    private Skills[] skillOrder;
    private String petName;

    private String playerName;

    /**
     * SpeedPet constructor
     * @param petName pet's name
     * @param UID UID of pet
     * @param hp hp of pet
     * @param playerName name of player that owns the pet
     */
    public SpeedPet(String petName, int UID, double hp, String playerName) {
        super(petName, UID, hp, playerName, PetTypes.SPEED);
    }
}
