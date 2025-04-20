package Battles;
import Functionality.*;
import Pets.*;
import Pets.Skills.*;
import Pets.Types.PetTypes;
import java.util.ArrayList;
import java.util.List;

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

    private final List<Playable> pets;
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
    // List is more flexible for API's as opposed to just ArrayList, reduced coupling
    // we'll call the reference playables, but remember it is a list of pets that IMPLEMENT playable (promise behavior).
    public Fight(List<Playable> playables) {
        this.pets = playables;


        // we need to initialize these lists to avoid indexoutofbounds/NULL stuff
        this.usedSkills = new ArrayList<Skills>(pets.size());
        this.randomDamages = new ArrayList<Double>(pets.size());
        this.conditionalDamages = new ArrayList<Double>(pets.size());
        this.totalDamages = new ArrayList<Double>(pets.size());
        this.randomDamageDealt = new ArrayList<Double>(pets.size());
        this.randomDamageTaken = new ArrayList<Double>(pets.size());
        System.out.println("====INSIDE FIGHT CONSTRUCTOR=======TESTING=====");

        // placeholder values
        for (int i = 0; i < pets.size(); i++) {
            this.usedSkills.add(null);
            this.randomDamages.add(0.0);
            this.randomDamageDealt.add(0.0);
            this.randomDamageTaken.add(0.0);
            this.conditionalDamages.add(0.0);
            this.totalDamages.add(0.0);
        }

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
        System.out.println("1ST=====INSIDE PLAY ROUND INSIDE FIGHT=======testing!!!!   !!!");
        for (int i = 0; i < pets.size(); i++) {
            usedSkills.set(i, pets.get(i).chooseSkill());
        }

        System.out.println("2nd=====INSIDE PLAY ROUND INSIDE FIGHT=======testing!!!!   !!!");
        // random dmg
        for (int i = 0; i < pets.size(); i++) {

            System.out.println("================Random damage loop index: " + i);


            double randomDamage = RandomClass.INSTANCE.generateRandomDamage();
            randomDamages.set(i, randomDamage);
            randomDamageDealt.set(i,randomDamageDealt.get(i) + randomDamage);

            if(i == pets.size() - 1) {
                randomDamageTaken.set(0,randomDamageTaken.get(i) + randomDamage);
            }
            else{
                randomDamageTaken.set(i + 1,randomDamageTaken.get(i) + randomDamage);
            }

            System.out.println("==================randomDamageTaken size: " + randomDamageTaken.size());
            System.out.println("===============pets.size: " + pets.size());


        }

        System.out.println("\n===============Entering conditional damage phase...");

        // conditional dmg
        for (int i = 0; i < pets.size(); i++) {

            System.out.println("Checking skill for pet " + i + ": " + usedSkills.get(i));


            if(usedSkills.get(i) == Skills.REVERSAL_OF_FORTUNE) {
                conditionalDamages.set(i, (randomDamageDealt.get(i) - randomDamageTaken.get(i)) * 2);


                System.out.println("====== inside REVERSE_OF_FORTUNE if block ROF damage set for " + i);

            }
            else {

                // current issue afaik is that Fight should NOT be calling GameControl
                conditionalDamages.set(i, GameControl.calculateConditionalDamage((Pet) pets.get(i), (Pet) findTarget(pets.get(i)), usedSkills.get(i), usedSkills.get(pets.indexOf(findTarget(pets.get(i)))), randomDamages.get(i)));


                System.out.println("=========  inside else block Calculating conditional for " + i);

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

        //Workaround method for all awake pets being found for current win logic
        ArrayList<Playable> awakePets = new ArrayList<>();
        for(int i = 0; i < pets.size(); i++)
        {
            if(pets.get(i).isAwake())
            {
                awakePets.add(pets.get(i));
            }
        }

        if (awakePets.size() == 2) {
            Playable pet1 = pets.get(0);
            Playable pet2 = pets.get(1);

            if (pet1.getCurrentHp() <= 0 && pet2.getCurrentHp() <= 0) {
                //Formula for Tie-Breaker

                //If pet1 is "more" knocked out than pet2
                if (pet1.getCurrentHp() >= pet2.getCurrentHp()) {
                    Winner = (Pet) pet2;
                }
                //If both pets are equally knocked out
                else if (pet1.getCurrentHp() == pet2.getCurrentHp()) {
                    Winner = tiedBatleFlag;
                }
                //Final Case: If pet2 is "more" knocked out than pet1
                else {
                    Winner = (Pet) pet1;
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
        return false;
    }

    /**
     * Finds the target for the pets next attack
     * @param attacker The pet that is attacking
     */
    public Playable findTarget(Playable attacker) {
        boolean targetFound = false;
        while(!targetFound)
        {
            //Searches the "front" side of the arrayList, I.E every pet "right" of the attacker first as attack flow left to right
            for(int i = pets.indexOf(attacker)+1; i<pets.size()-1; i++)
            {
                if(pets.get(i).isAwake())
                {
                    targetFound = true;
                    return pets.get(i);
                }
            }
            //Searches the "left" side of the arrayList, I.E every pet "right" of the attacker first as attack flow left to right
            for(int i = 0; i<pets.indexOf(attacker)-1; i++)
            {
                if(pets.get(i).isAwake())
                {
                    targetFound = true;
                    return pets.get(i);
                }
            }
        }
        throw new RuntimeException("Attack target not found");
    }

    /**
     * sets the winning pet
     * @param Winner winning pet
     */
    public void setWinner(Playable Winner)
    {
        this.Winner = (Pet)Winner;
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
        for (int i = 0; i < pets.size()-1; i++) {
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
