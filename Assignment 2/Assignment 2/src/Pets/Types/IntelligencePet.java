package Pets.Types;

import Pets.Pet;
import Pets.Skills.*;
import Players.Types.PlayerTypes;

/**
 * Intelligence Type Pet
 */
public class IntelligencePet extends Pet {
    private PetTypes petType = PetTypes.INTELLIGENCE;

    private int UID;
    private double hp;
    private boolean isAwake = true;
    private double currentHp = hp;

    private Skills[] skillOrder;
    private String petName;

    private String playerName;
    private PlayerTypes playerType;

    /**
     * intelligence pet constructor
     * @param petName name of pet
     * @param UID uid of pet
     * @param hp hp of pet
     * @param playerName name of player that owns the pet
     */
    public IntelligencePet(String petName, int UID, double hp, String playerName, PlayerTypes playerType) {
        super(petName, UID, hp, playerName, PetTypes.INTELLIGENCE, playerType);

    }
}
