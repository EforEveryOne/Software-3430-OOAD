package Battles;
import Functionality.*;
import Pets.*;
import Pets.Skills.*;

public class Fight {
    private final Pet pet1;
    private final Pet pet2;
    public Pet Winner;
    boolean fightWon;

    //Constructor
    public Fight(Pet pet1, Pet pet2) {
        this.pet1 = pet1;
        this.pet2 = pet2;
        fightWon = false;
    }

    //Method for Fight Logic
    public void performFight() {


        // Use pet1 and pet2 directly, no calls to GameControl.getPet1()

        while(!fightWon)
        {


            // use the private final Pet pet1/2 fields directly instead of local variables.
            Pet turnPet;
            Skills pet1ChosenSkill = null;
            Skills pet2ChosenSkill = null;
            double pet1SkillDamage;
            double pet2SkillDamage;

            //Values that will be used in Fight Logic Loop
//            Pet turnPet;
//            Pet pet1;
//            Pet pet2;
//            Skills pet1ChosenSkill;
//            Skills pet2ChosenSkill;
//            double pet1SkillDamage;
//            double pet2SkillDamage;



            //Insert Fight Logic Here

            // pet classes do not have object references to game-controlling classes. ?? --NFR-PROC-08 elijah 3/29/2025
            // this is breaking EBC, if fight calls gamecontrol, then fight is the one in control, and it should be the other way around (fight is NOT the control class).
            // gamecontrol should construct fight and give it pets directly.
            // so game control is control
            // fight becomes independent
            // pet remains isolated from game control

            // fight should not pull from gamecontrol, game control should push pets into fight.

            //1: Pull Pet info from GameControl to get Pet1 and Pet2
            //pet1 = GameControl.getPet1();
            //pet2 = GameControl.getPet2();

            //2: Set the TurnPet to Pet1 -> DONE
            turnPet = pet1;

            //3: Output Pet Info as needed before move resolution
            //4: Have the turnPets options be displayed to console
            //5: Have the Player controlling the turnPet pick a move and apply move cooldowns
              //5.1: Verify proper move input
            if(turnPet == pet1)
            {
                pet1ChosenSkill = turnPet.chooseSkill();
            }
            if(turnPet == pet2)
            {
                pet2ChosenSkill = turnPet.chooseSkill();
            }

            //6: Store move chosen by the Player
            //7: Repeat steps 3-5 for the other pet

            //8: Calculate damage for both moves
            pet1SkillDamage = GameControl.calculateMoveDamage(pet1, pet1ChosenSkill);
            pet2SkillDamage = GameControl.calculateMoveDamage(pet2, pet2ChosenSkill);

            //9: Apply both moves
            double pet1UpdatedHp = pet1.getCurrentHp() - pet2SkillDamage;
            double pet2UpdatedHp = pet2.getCurrentHp() - pet1SkillDamage;

            pet1.updateHp(pet1UpdatedHp);
            pet2.updateHp(pet2UpdatedHp);
            //10: Display pet output after moves are applied

            //11: Check for Win Conditions and output if win is detected
            //12: Upon winner being detected end fight logic
            //13: Repeat 4-12 with the turnPet being pet1 initially until winner is founded

            //Check for either pet being below 0 HP to set Fight Won to true and end fight logic, end conditions

            //Check for both Pets losing simultaneously
            if(pet1.getCurrentHp() == 0 && pet2.getCurrentHp() == 0) {
                //Formula for Tie-Breaker
                fightWon = true;
            }

            //Check for Pet1 losing, making pet2 the winner
            if(pet1.getCurrentHp() == 0) {
                setWinner(pet2);
                fightWon = true;
            }

            //Check for Pet2 losing, making pet1 the winner
            if(pet2.getCurrentHp() == 0) {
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

    public Pet getWinner() {
        return Winner;
    }

}
