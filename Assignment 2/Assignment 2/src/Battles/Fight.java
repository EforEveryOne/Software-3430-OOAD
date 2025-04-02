package Battles;
import Functionality.*;
import Pets.*;
import Pets.Skills.*;

public class Fight {
    private final Pet pet1;
    private final Pet pet2;
    private final Pet nullPetFlag; //Pet object that serves as a flag for a perfect tie(I.E both pets are both knocked out and at EXACTLY equal HP values
    public Pet Winner; //Pet storage to store winner of fight
    boolean fightWon; //Flag that ends the fight when set true

    //Constructor
    public Fight(Pet pet1, Pet pet2) {
        this.pet1 = pet1;
        this.pet2 = pet2;
        this.nullPetFlag = new Pet();
        fightWon = false;
    }

    //Method for Fight Logic
    public void performFight() {
        while(!fightWon)
        {
            //Round classes used to allow for both pets to be chosen and act "simultaneously"
            Round turn1turn = new Round(pet1);
            Round turn2turn = new Round(pet2);

            Skills pet1ChosenSkill = null;
            Skills pet2ChosenSkill = null;

            //0 as default damage value
            double pet1SkillDamage = 0;
            double pet2SkillDamage = 0;

            //Skills are chosen
            pet1ChosenSkill = turn1turn.getSkillChoice();
            pet2ChosenSkill = turn2turn.getSkillChoice();

            //Damage calculations
            pet1SkillDamage = GameControl.calculateMoveDamage(pet1, pet1ChosenSkill);
            pet2SkillDamage = GameControl.calculateMoveDamage(pet2, pet2ChosenSkill);

            //Move applications
            double pet1UpdatedHp = pet1.getCurrentHp() - pet2SkillDamage;
            double pet2UpdatedHp = pet2.getCurrentHp() - pet1SkillDamage;

            pet1.updateHp(pet1UpdatedHp);
            pet2.updateHp(pet2UpdatedHp);

            //10: Display pet output after moves are applied NEED IMPLEMENT

            //Fight end conditions
            //Check for both Pets losing simultaneously
            if(pet1.getCurrentHp() <= 0 && pet2.getCurrentHp() <= 0) {
                //Formula for Tie-Breaker
                if(pet1.getCurrentHp() >= pet2.getCurrentHp()) //If pet1 is "more" knocked out than pet2
                {
                    Winner = pet2;
                }
                else if (pet1.getCurrentHp() == pet2.getCurrentHp())//If both pets are equally knocked out
                {
                    Winner = nullPetFlag;
                }
                else //Final Case: If pet2 is "more" knocked out than pet1
                {
                    Winner = pet1;
                }

                fightWon = true;
            }

            //Check for Pet1 losing, making pet2 the winner
            if(pet1.getCurrentHp() <= 0) {
                setWinner(pet2);
                fightWon = true;
            }

            //Check for Pet2 losing, making pet1 the winner
            if(pet2.getCurrentHp() <= 0) {
                setWinner(pet1);
                fightWon = true;
            }
        }

        //Code for post Fight Logic operations needed insert here
    }

    public void setWinner(Pet Winner)
    {
        this.Winner = Winner;
    }

    //Returns pet object for a perfect tie
    public Pet getNullPetFlag()
    {
        return nullPetFlag;
    }

    public Pet getWinner() {
        return Winner;
    }

}
