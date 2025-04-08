package Battles;
import Pets.Pet;
import Pets.Skills.*;

/**
 * Handles Rounds
 */
//Round Class to handle logic
public class Round {
    private final Pet pet;
    private Skills chosenSkill;

    /**
     * Round Constructor
     * @param pet pet of which turn it is
     */
    public Round(Pet pet) {
        this.pet = pet;
        chosenSkill = null;
    }

    //Sets the skill choice

    /**
     * gets the skill choice
     * @return the skill choice
     */
    public Skills getSkillChoice()
    {
        return pet.chooseSkill();
    }
}
