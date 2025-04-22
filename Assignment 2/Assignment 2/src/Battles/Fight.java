package Battles;
import Functionality.*;
import Pets.*;
import Pets.Skills.*;
import Pets.Types.PetTypes;

import java.util.*;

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

    private final List<Playable> playables;
    private final Pet tiedBatleFlag; //Pet object that serves as a flag for a perfect tie(I.E both pets are both knocked out and at EXACTLY equal HP values
    /**
     * winning pet
     */
    public Pet Winner; //Pet storage to store winner of fight
    boolean fightWon; //Flag that ends the fight when set true


    private Map<Playable, Skills> usedSkills = new HashMap<>();
    private Map<Playable, Double> conditionalDamages = new HashMap<>();
    private Map<Playable, Double> totalDamages = new HashMap<>();

    // for assignment #4, reversal of fortune
    private Map<Playable, Double> randomDamageDealt;
    private Map<Playable, Double> randomDamageTaken;



    //Constructor
    // List is more flexible for API's as opposed to just ArrayList, reduced coupling
    // we'll call the reference playables, but remember it is a list of pets that IMPLEMENT playable (promise behavior).
    public Fight(List<Playable> playables) {
        this.playables = playables; // is this right?

        // we need to initialize these lists to avoid indexoutofbounds/NULL stuff
        this.usedSkills = new HashMap<>();
        this.conditionalDamages = new HashMap<>();
        this.totalDamages = new HashMap<>();

        this.randomDamageDealt = new HashMap<>();
        this.randomDamageTaken = new HashMap<>();

        // Initialize all maps so every pet starts with 0 or null-entry
        for (Playable p : playables) {
            usedSkills.put(p, null);
            randomDamageDealt.put(p, 0d);
            randomDamageTaken.put(p, 0d);
            conditionalDamages.put(p, 0d);
            totalDamages.put(p, 0d);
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

//        // 1. clear last round data.
        usedSkills.clear();
        randomDamageDealt.clear();
        randomDamageTaken.clear();
        conditionalDamages.clear();
        totalDamages.clear();

        // 2. each pet chooses its skill (happens in gamecontrol with prepareforround but we manage the consequences here)
        for (Playable attacker : playables) {
            if (!attacker.isAwake()) continue;
            Skills choice = attacker.chooseSkill();
            usedSkills.put(attacker, choice);
        }


        // 3. pick targets, the next awake pet in the list.
        Map<Playable, Playable> targets = new LinkedHashMap<>();
        for (Playable attacker : playables) {
            if (!attacker.isAwake()) continue;
            Playable target = getNextPetInList(attacker);
            targets.put(attacker, target);
        }


        // 4. random damage roll
        for (Playable attacker : playables) {
            if (!attacker.isAwake()) continue;
            double random = RandomClass.INSTANCE.generateRandomDamage();
            randomDamageDealt.put(attacker, random);
        }


//        // 5. apply damage and record dealt/taken
//        for (Playable attacker : playables) {
//            Playable target = getNextPetInList(attacker);
//            double dmg = totalDamages.get(attacker);
//            // subtract from target
//            target.setCurrentHp(target.getCurrentHp() - dmg);
//            // record splits
////            randomDamageDealt.put(attacker, randomDamages.get(attacker));
////            randomDamageTaken.put(target, randomDamages.get(attacker));
//        }

        // Step 5: Calculate total damage
        for (Playable attacker : playables) {
            if (!attacker.isAwake()) continue;

            Playable target = getNextPetInList(attacker);

            double random = randomDamageDealt.getOrDefault(attacker, 0.0);
            double conditional = conditionalDamages.getOrDefault(attacker, 0.0);
            double total = random + conditional;

            totalDamages.put(attacker, total);

//            // apply damage to target
//            double currentHP = target.getCurrentHp();
//            target.setCurrentHp(currentHP - total);
//
//            // track damage received
//            double takenSoFar = randomDamageTaken.getOrDefault(target, 0.0);
////            randomDamageTaken.put(target, takenSoFar + random);
//            randomDamageTaken.put(target, takenSoFar + total);

        }


        // 7. set cooldowns
        for (Playable pet : playables) {
            Skills skill = usedSkills.get(pet);
            if (skill == null) continue;

            if (skill == Skills.SHOOT_THE_MOON || skill == Skills.REVERSAL_OF_FORTUNE) {
                pet.setRechargeTime(skill, 7);
            } else {
                pet.setRechargeTime(skill, 2);
            }

            pet.decrementRechargeTimes();
        }


        // 8. determine if fight is over
        int awakeCount = 0;
        Playable lastAwake = null;

        for (Playable pet : playables) {
            if (pet.isAwake()) {
                awakeCount++;
                lastAwake = pet;
            }
        }

        if (awakeCount <= 1) {
            Winner = (awakeCount == 1) ? (Pet) lastAwake : tiedBatleFlag;
            fightWon = true;
        }
        return fightWon;
    }






    public Playable getNextPetInList(Playable attacker) {
        int index = playables.indexOf(attacker);
        for (int offset = 1; offset < playables.size(); offset++) {
            int targetIndex = (index + offset) % playables.size();
            Playable possibleTarget = playables.get(targetIndex);
            if (possibleTarget.isAwake()) return possibleTarget;
        }
        // fallback if no other target
        return attacker;
    }




    public Skills getPetSkillUsed(Playable pet) {
        return usedSkills.getOrDefault(pet, Skills.ROCK_THROW); // or any safe fallback
    }
    public double getPetRandomDamage(Playable pet) {
        return randomDamageDealt.getOrDefault(pet, 0.0);
    }

    public double getPetConditionalDamage(Playable pet) {
        return conditionalDamages.getOrDefault(pet, 0.0);
    }

    public double getPetTotalDamageDealt(Playable pet) {
        return totalDamages.getOrDefault(pet, 0.0);
    }




    public void applyConditionalBonuses() {
        for (Playable attacker : playables) {
            if (!attacker.isAwake()) continue;
            if (!(attacker instanceof Pet attackerPet)) continue;

            Pet targetPet = (Pet) getNextPetInList(attackerPet);
            Skills attackerSkill = getPetSkillUsed(attackerPet);
            Skills targetSkill = getPetSkillUsed(targetPet);

            double random = getPetRandomDamageDealt(attackerPet);
            double conditional = GameControl.calculateConditionalDamage(attackerPet, targetPet, attackerSkill, targetSkill, random);

            if (attackerSkill == Skills.REVERSAL_OF_FORTUNE) {
                double randomDealt = getPetRandomDamageDealt(attackerPet);
                double damageTaken = getPetRandomDamageTaken(attackerPet);
                conditional = (randomDealt - damageTaken) * 2;
            }

            setConditionalDamage(attackerPet, conditional);
            totalDamages.put(attacker, random + conditional);


            // Apply damage to target HP
            Playable target = getNextPetInList(attacker);
            double currentHP = target.getCurrentHp();
            target.setCurrentHp(currentHP - (random + conditional));

            // Track total damage received
            double takenSoFar = randomDamageTaken.getOrDefault(target, 0.0);
            randomDamageTaken.put(target, takenSoFar + (random + conditional));

        }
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


    // trying to solve fight logic issues
    public void setConditionalDamage(Playable pet, double value) {
        conditionalDamages.put(pet, value);
    }

    public void setSkillUsed(Playable pet, Skills skill) {
        usedSkills.put(pet, skill);
    }






    public double getPetRandomDamageDealt(Playable pet) {
        return randomDamageDealt.getOrDefault(pet, 0.0);
    }

    public double getPetRandomDamageTaken(Playable pet) {
        return randomDamageTaken.getOrDefault(pet, 0.0);
    }


    public void clearRoundData() {
        usedSkills.clear();
        randomDamageDealt.clear();
        randomDamageTaken.clear();
        conditionalDamages.clear();
        totalDamages.clear();
    }


//    public double getPetRandomDamageDealt(Playable pet){
//        for (int i = 0; i < playables.size(); i++) {
//            if(playables.get(i) == pet){
//                return randomDamageDealt.get(i);
//            }
//        }
//        return -1;
//    }
//
//
//    public double getPetRandomDamageTaken(Playable pet){
//        for (int i = 0; i < playables.size(); i++) {
//            if(playables.get(i) == pet){
//                return randomDamageTaken.get(i);
//            }
//        }
//        return -1;
//    }
}
