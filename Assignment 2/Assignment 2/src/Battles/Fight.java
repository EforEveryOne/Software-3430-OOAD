package Battles;
import Functionality.*;
import Pets.*;
import Pets.Skills.*;
import Pets.Types.PetTypes;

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

    private final Pet pet1;
    private final Pet pet2;
    private final Pet tiedBatleFlag; //Pet object that serves as a flag for a perfect tie(I.E both pets are both knocked out and at EXACTLY equal HP values
    /**
     * winning pet
     */
    public Pet Winner; //Pet storage to store winner of fight
    boolean fightWon; //Flag that ends the fight when set true
    private Skills pet1SkillUsed;
    private Skills pet2SkillUsed;
    private double pet1DamageDealt;
    private double pet2DamageDealt;

    private double pet1RandomDamage;
    private double pet1ConditionalDamage;

    private double pet2RandomDamage;
    private double pet2ConditionalDamage;

    /**
     * Fight Constructor
     * @param pet1 pet 1
     * @param pet2 pet 2
     */
    //Constructor
    public Fight(Pet pet1, Pet pet2) {
        this.pet1 = pet1;
        this.pet2 = pet2;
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
        Skills pet1ChosenSkill = pet1.chooseSkill();
        Skills pet2ChosenSkill = pet2.chooseSkill();

        // random dmg
        double pet1RandomDamage = RandomClass.INSTANCE.generateRandomDamage();
        double pet2RandomDamage = RandomClass.INSTANCE.generateRandomDamage();

        // conditional dmg
        double pet1ConditionalDamage = GameControl.calculateConditionalDamage(pet1, pet2, pet1ChosenSkill, pet2ChosenSkill, pet1RandomDamage);
        double pet2ConditionalDamage = GameControl.calculateConditionalDamage(pet2, pet1, pet2ChosenSkill, pet1ChosenSkill, pet2RandomDamage);

        // total dmg pet 1
        Damage.INSTANCE.setRandomDamage(pet1RandomDamage);
        Damage.INSTANCE.setConditionalDamage(pet1ConditionalDamage);
        double pet1TotalDamage = Damage.INSTANCE.calculateTotalDamage();

        // total dmg pet 2
        Damage.INSTANCE.setRandomDamage(pet2RandomDamage);
        Damage.INSTANCE.setConditionalDamage(pet2ConditionalDamage);
        double pet2TotalDamage = Damage.INSTANCE.calculateTotalDamage();

        // apply dmg
        pet1.setCurrentHp(pet1.getCurrentHp() - pet2TotalDamage);
        pet2.setCurrentHp(pet2.getCurrentHp() - pet1TotalDamage);

        //apply move cooldowns

        // set recharge to 2, then deccrement by 1, this works for round to round logic while keeping INTELLIGENCE
        // capable of conditional dmg to be applied correctly.

        //Pet1
        pet1.setRechargeTime(pet1ChosenSkill, 2);

        //Pet2
        pet2.setRechargeTime(pet2ChosenSkill, 2);

        //Cooldowns
        pet1.decrementRechargeTimes();
        pet2.decrementRechargeTimes();

        // Save results so GameControl can output
        this.pet1SkillUsed = pet1ChosenSkill;
        this.pet2SkillUsed = pet2ChosenSkill;
        this.pet1DamageDealt = pet1TotalDamage;
        this.pet2DamageDealt = pet2TotalDamage;
        this.pet1RandomDamage = pet1RandomDamage;
        this.pet2RandomDamage = pet2RandomDamage;
        this.pet1ConditionalDamage = pet1ConditionalDamage;
        this.pet2ConditionalDamage = pet2ConditionalDamage;

        //Fight end conditions
        //Check for both Pets losing simultaneously
        if (pet1.getCurrentHp() <= 0 && pet2.getCurrentHp() <= 0) {
            //Formula for Tie-Breaker

            //If pet1 is "more" knocked out than pet2
            if (pet1.getCurrentHp() >= pet2.getCurrentHp()) {
                Winner = pet2;
            }
            //If both pets are equally knocked out
            else if (pet1.getCurrentHp() == pet2.getCurrentHp())
            {
                Winner = tiedBatleFlag;
            }
            //Final Case: If pet2 is "more" knocked out than pet1
            else{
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

    /**
     * gets skill used by pet
     * @param pet pet that is using the skill
     * @return the skill that was used
     */
    public Skills getPetSkillUsed(Playable pet) {
        if (pet == pet1) return pet1SkillUsed;
        if (pet == pet2) return pet2SkillUsed;
        throw new IllegalArgumentException("Unknown pet in fight.");
    }

    /**
     * gets the random damage value
     * @param pet pet that we want the value from
     * @return random damage value of selected pet
     */
    public double getPetRandomDamage(Playable pet) {
        if (pet == pet1) return pet1RandomDamage;
        if (pet == pet2) return pet2RandomDamage;
        throw new IllegalArgumentException("Unknown pet in fight.");
    }

    /**
     * gets the selected pet's conditional damage
     * @param pet selected pet
     * @return conditional damage of selected pet
     */
    public double getPetConditionalDamage(Playable pet) {
        if (pet == pet1) return pet1ConditionalDamage;
        if (pet == pet2) return pet2ConditionalDamage;
        throw new IllegalArgumentException("Unknown pet in fight.");
    }

    /**
     * gets total damage dealt by selected pet
     * @param pet selected pet
     * @return total damage dealt by selected pet
     */
    public double getPetTotalDamageDealt(Playable pet) {
        if (pet == pet1) return pet1DamageDealt;
        if (pet == pet2) return pet2DamageDealt;
        throw new IllegalArgumentException("Unknown pet in fight.");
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


}
