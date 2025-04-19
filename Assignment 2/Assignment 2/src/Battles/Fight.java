package Battles;
import Functionality.*;
import Pets.*;
import Pets.Skills.*;
import Pets.Types.PetTypes;
import java.util.ArrayList;

// Entity (our fight logic)
// Fight should own and manage state battle logic for a single fight
// store and compare pets involved
// handle turn choices but not control them
// combat resolution such as calculate dmg or update hp, winning logic
// it should not be doing output for EBC since fight is an entity.

/**
 * Handles Fights
 */
public class Fight {

    private final ArrayList<Pet> pets;
    private final Pet tiedBatleFlag; //Pet object that serves as a flag for a perfect tie(I.E both pets are both knocked out and at EXACTLY equal HP values
    /**
     * winning pet
     */
    public Pet Winner; //Pet storage to store winner of fight
    boolean fightWon; //Flag that ends the fight when set true
    private ArrayList<Skills> usedSkills;
    private ArrayList<Double> randomDamages;
    private ArrayList<Double> conditionalDamages;
    private ArrayList<Double> totalDamages;

    private ArrayList<Double> randomDamageDealt;
    private ArrayList<Double> randomDamageTaken;


    //Constructor
    public Fight(ArrayList<Pet> pets) {
        this.pets = pets;
        this.usedSkills = new ArrayList<Skills>(pets.size());
        this.randomDamages = new ArrayList<Double>(pets.size());
        this.conditionalDamages = new ArrayList<Double>(pets.size());
        this.totalDamages = new ArrayList<Double>(pets.size());

        this.randomDamageDealt = new ArrayList<Double>(pets.size());
        this.randomDamageTaken = new ArrayList<Double>(pets.size());
        this.tiedBatleFlag = new Pet("tieFlag", -1, 1.0, "none", PetTypes.INTELLIGENCE);
        fightWon = false;
    }

    /**
     * Handles all of the logic for a particular round
     * @param roundNumber number of current round
     * @return false if no pet wins
     */
    public boolean playRound(int roundNumber) {
        // Skill select
        for (int i = 0; i < pets.size(); i++) {
            usedSkills.set(i, pets.get(i).chooseSkill());
        }

        // random dmg
        for (int i = 0; i < pets.size(); i++) {
            double randomDamage = RandomClass.INSTANCE.generateRandomDamage();
            randomDamages.set(i, randomDamage);
            randomDamageDealt.set(i,randomDamageDealt.get(i) + randomDamage);

            if(i == pets.size() - 1) {
                randomDamageTaken.set(0,randomDamageTaken.get(i) + randomDamage);
            }
            else{
                randomDamageTaken.set(i + 1,randomDamageTaken.get(i) + randomDamage);
            }

        }

        // conditional dmg
        for (int i = 0; i < pets.size(); i++) {
            if (i == pets.size() - 1) {
                if(usedSkills.get(i) == Skills.REVERSAL_OF_FORTUNE) {
                    conditionalDamages.set(i, (randomDamageDealt.get(i) - randomDamageTaken.get(i)) * 2);
                }
                else {
                    conditionalDamages.set(i, GameControl.calculateConditionalDamage(pets.get(i), pets.get(0), usedSkills.get(i), usedSkills.get(0), randomDamages.get(i)));
                }

            }
            else {
                if(usedSkills.get(i) == Skills.REVERSAL_OF_FORTUNE) {
                    conditionalDamages.set(i, (randomDamageDealt.get(i) - randomDamageTaken.get(i)) * 2);
                }
                else {
                    conditionalDamages.set(i, GameControl.calculateConditionalDamage(pets.get(i), pets.get(i + 1), usedSkills.get(i), usedSkills.get(i + 1), randomDamages.get(i)));
                }

            }

        }

        // total dmg for all pets
        for (int i = 0; i < pets.size(); i++) {
            Damage.INSTANCE.setRandomDamage(randomDamages.get(i));
            Damage.INSTANCE.setConditionalDamage(conditionalDamages.get(i));
            totalDamages.set(i, Damage.INSTANCE.calculateTotalDamage());
        }

        // apply dmg for all pets
        for (int i = 0; i < pets.size(); i++) {
            if (i == 0) {
                pets.get(i).setCurrentHp(pets.get(i).getCurrentHp() - totalDamages.get(pets.size() - 1));
            } else {
                pets.get(i).setCurrentHp(pets.get(i).getCurrentHp() - totalDamages.get(i + 1));
            }
        }

        //apply move cooldowns

        // set recharge to 2, then deccrement by 1, this works for round to round logic while keeping INTELLIGENCE
        // capable of conditional dmg to be applied correctly.

        for (int i = 0; i < pets.size(); i++) {
            if(usedSkills.get(i) == Skills.SHOOT_THE_MOON || usedSkills.get(i) == Skills.REVERSAL_OF_FORTUNE){
                pets.get(i).setRechargeTime(usedSkills.get(i), 7);
            }
            pets.get(i).setRechargeTime(usedSkills.get(i), 2);
        }

        //Cooldowns
        for (int i = 0; i < pets.size(); i++) {
            pets.get(i).decrementRechargeTimes();
        }

        // TODO: Save results so GameControl can output

        //Fight end conditions
        //Check for both Pets losing simultaneously

        if (pets.size() == 2) {
            Pet pet1 = pets.get(0);
            Pet pet2 = pets.get(1);

            if (pet1.getCurrentHp() <= 0 && pet2.getCurrentHp() <= 0) {
                //Formula for Tie-Breaker

                //If pet1 is "more" knocked out than pet2
                if (pet1.getCurrentHp() >= pet2.getCurrentHp()) {
                    Winner = pet2;
                }
                //If both pets are equally knocked out
                else if (pet1.getCurrentHp() == pet2.getCurrentHp()) {
                    Winner = tiedBatleFlag;
                }
                //Final Case: If pet2 is "more" knocked out than pet1
                else {
                    Winner = pet1;
                }

                fightWon = true;
            }

            //Check for Pet1 losing, making pet2 the winner
            if (pet1.getCurrentHp() <= 0) {
                setWinner(pet2);
                fightWon = true;
            }

            //Check for Pet2 losing, making pet1 the winner
            if (pet2.getCurrentHp() <= 0) {
                setWinner(pet1);
                fightWon = true;
            }
            return fightWon;
        }

        //Check for removed pets in no fight win condition state
        for(int i = 0; i < pets.size(); i++)
        {
            if(pets.get(i).getCurrentHp() <= 0)
            {
                //Removes a pets data upon it being defeated
                pets.remove(pets.get(i));
                usedSkills.remove(usedSkills.get(i));
                randomDamages.remove(randomDamages.get(i));
                conditionalDamages.remove(conditionalDamages.get(i));
                totalDamages.remove(totalDamages.get(i));
            }
        }

        return false;
    }

    /**
     * sets the winning pet
     * @param Winner winning pet
     */
    public void setWinner(Pet Winner)
    {
        this.Winner = Winner;
    }

    //Returns pet object for a perfect tie

    /**
     * gets the pet object for a perfect tie
     * @return pet object for a perfect tie
     */
    public Pet getTiedBattleFlag()
    {
        return tiedBatleFlag;
    }

    /**
     * gets the winner
     * @return the winner
     */
    public Pet getWinner() {
        return Winner;
    }

    /**
     * gets if the fight was won
     * @return if the fight was won
     */
    public boolean isFightWon() {
        return fightWon;
    }


    public Skills getPetSkillUsed(Playable pet){
        for (int i = 0; i < pets.size(); i++) {
            if(pets.get(i) == pet){
                return usedSkills.get(i);
            }
        }
        return null;
    }

    public double getPetRandomDamage(Playable pet){
        for (int i = 0; i < pets.size(); i++) {
            if(pets.get(i) == pet){
                return randomDamages.get(i);
            }
        }
        return -1;
    }

    public double getPetConditionalDamage(Playable pet){
        for (int i = 0; i < pets.size(); i++) {
            if(pets.get(i) == pet){
                return conditionalDamages.get(i);
            }
        }
        return -1;
    }

    public double getPetTotalDamageDealt(Playable pet){
        for (int i = 0; i < pets.size(); i++) {
            if(pets.get(i) == pet){
                return totalDamages.get(i);
            }
        }
        return -1;
    }



    public double getPetRandomDamageDealt(Playable pet){
        for (int i = 0; i < pets.size(); i++) {
            if(pets.get(i) == pet){
                return randomDamageDealt.get(i);
            }
        }
        return -1;
    }



    public double getPetRandomDamageTaken(Playable pet){
        for (int i = 0; i < pets.size(); i++) {
            if(pets.get(i) == pet){
                return randomDamageTaken.get(i);
            }
        }
        return -1;
    }
}
