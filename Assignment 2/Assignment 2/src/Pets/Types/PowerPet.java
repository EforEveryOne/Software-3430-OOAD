package Pets.Types;

import Pets.Pet;
import Pets.Skills.*;
import Players.Player;

/**
 * Power Type Pet
 */
public class PowerPet extends Pet {
    private PetTypes petType = PetTypes.POWER;

    private int UID;
    private double hp;
    private boolean isAwake = true;
    private double currentHp = hp;

    private Skills[] skillOrder;
    private String petName;

    private String playerName;

    /**
     * PowerPet constructor
     * @param petName name of pet
     * @param UID uid of pet
     * @param hp hp of pet
     * @param playerName name of player that owns the pet
     */
    public PowerPet(String petName, int UID, double hp, String playerName) {
        super(petName, UID, hp, playerName, PetTypes.POWER);

    }



}
