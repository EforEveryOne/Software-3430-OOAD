package Battles;
import Pets.Pet;
import Pets.Skills.*;

//Round Class to handle logic
public class Round {
    private final Pet pet;
    private Skills chosenSkill;

    public Round(Pet pet) {
        this.pet = pet;
        chosenSkill = null;
    }

    //Sets the skill choice
    public Skills getSkillChoice()
    {
        return pet.chooseSkill();
    }
}
