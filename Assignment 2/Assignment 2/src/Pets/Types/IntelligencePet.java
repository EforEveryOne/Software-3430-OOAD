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

    private Player player;

    public IntelligencePet(String petName, int UID, double hp, Player player) {
        this.petName = petName;
        this.UID = UID;
        this.hp = hp;
        this.player = player;
    }
}
