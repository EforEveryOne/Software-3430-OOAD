package Pets.Types;

import Pets.Pet;
import Pets.Skills.*;
import Players.Player;

public class PowerPet extends Pet {
    private PetTypes petType = PetTypes.POWER;

    private int UID;
    private double hp;
    private boolean isAwake = true;
    private double currentHp = hp;

    private Skills[] skillOrder;
    private String petName;

    private Player player;

    public PowerPet(String petName, int UID, double hp, Player player) {
        this.petName = petName;
        this.UID = UID;
        this.hp = hp;
        this.player = player;
    }



}
