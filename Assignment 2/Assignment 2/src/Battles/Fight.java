package Battles;
import Functionality.*;
import Pets.*;
import Pets.Skills.*;
import Pets.Types.PetTypes;
import Players.Types.PlayerTypes;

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


    private Map<Playable, Skills> usedSkills;
    private Map<Playable, Double> randomDamages;
    private Map<Playable, Double> conditionalDamages;
    private Map<Playable, Double> totalDamages;

    // for assignment #4, reversal of fortune
    private Map<Playable, Double> randomDamageDealt;
    private Map<Playable, Double> randomDamageTaken;


    //Constructor
    // List is more flexible for API's as opposed to just ArrayList, reduced coupling
    // we'll call the reference playables, but remember it is a list of pets that IMPLEMENT playable (promise behavior).
    public Fight(List<Playable> playables) {
        this.playables = new ArrayList<>();
        this.playables.addAll(playables);

        // we need to initialize these lists to avoid indexoutofbounds/NULL stuff
        this.usedSkills = new HashMap<>();
        this.randomDamages = new HashMap<>();
        this.conditionalDamages = new HashMap<>();
        this.totalDamages = new HashMap<>();


        this.randomDamageDealt = new HashMap<>();
        this.randomDamageTaken = new HashMap<>();

        // Initialize all maps so every pet starts with 0 or null-entry
        for (Playable p : playables) {
            usedSkills.put(p, null);
            randomDamages.put(p, 0d);
            randomDamageDealt.put(p, 0d);
            randomDamageTaken.put(p, 0d);
            conditionalDamages.put(p, 0d);
            totalDamages.put(p, 0d);
        }

        this.tiedBatleFlag = new Pet("tieFlag", -1, 1.0, "none", PetTypes.INTELLIGENCE, PlayerTypes.COMPUTER);
        fightWon = false;
    }

    /**
     * Handles all of the logic for a particular round
     *
     * @param roundNumber number of current round
     * @return false if no pet wins
     */
    public boolean playRound(int roundNumber) {

//        // 1. clear last round data.
        randomDamages.clear();
        usedSkills.clear();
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
            randomDamages.put(attacker, random);

            double damageDealt = random + randomDamageDealt.get(attacker);
            randomDamageDealt.put(attacker, damageDealt);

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

            double random = randomDamages.getOrDefault(attacker, 0.0);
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
        return randomDamages.getOrDefault(pet, 0.0);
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

            double random = getPetRandomDamage(attackerPet);
            double conditional = calculateConditionalDamage(attackerPet, targetPet, attackerSkill, targetSkill, random);

            if (attackerSkill == Skills.REVERSAL_OF_FORTUNE) {
                double randomDealt = getPetRandomDamageDealt(attackerPet);
                double damageTaken = getPetRandomDamageTaken(attackerPet);

                conditional = 0 - (randomDealt - damageTaken);

                randomDamages.put(attackerPet, random + conditional);

                random -= (randomDealt - damageTaken);
            }

            setConditionalDamage(attackerPet, conditional);
            totalDamages.put(attacker, random + conditional);


            // Apply damage to target HP
            Playable target = getNextPetInList(attacker);
            double currentHP = target.getCurrentHp();
            target.setCurrentHp(currentHP - (random + conditional));

            // Track total damage received
            double takenSoFar = randomDamageTaken.getOrDefault(target, 0.0);
            randomDamageTaken.put(target, takenSoFar + random);

        }
    }


    /**
     * sets the winning pet
     *
     * @param Winner winning pet
     */
    public void setWinner(Playable Winner) {
        this.Winner = (Pet) Winner;
    }


    //Returns pet object for a perfect tie

    /**
     * gets the pet object for a perfect tie
     *
     * @return pet object for a perfect tie
     */
    public Pet getTiedBattleFlag() {
        return tiedBatleFlag;
    }

    /**
     * gets the winner
     *
     * @return the winner
     */
    public Pet getWinner() {
        return Winner;
    }

    /**
     * gets if the fight was won
     *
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
    public List<Playable> getPlayables() {
        return playables;
    }


    public void clearRoundData() {
        usedSkills.clear();
        randomDamages.clear();
        conditionalDamages.clear();
        totalDamages.clear();
    }

    /**
     * Takes in a move and calculates the damage for it, immediately passes this value to the damage class
     * @param User User of the skill
     * @param Target Target of the pet's skill
     * @param chosenSkill Skill the pet is using
     * @param targetSkillChoice Skill the target is using
     * @param randomDamage Damage that the conditional is applied to
     * @return total damage of skill
     */
    //Method to take in a move and calculate the damage for it, immediately passes this value to damage class
    public static double calculateConditionalDamage(Pet User, Pet Target, Skills chosenSkill, Skills targetSkillChoice, double randomDamage)
    {
        double conditionalDamage = 0;
        switch(chosenSkill) {
            case ROCK_THROW:
                switch (User.getPetType()) {
                    case POWER: {
                        if(targetSkillChoice == Skills.SCISSORS_POKE)
                        {
                            conditionalDamage = randomDamage * 5;
                        }
                        break;
                    }
                    case SPEED: {
                        if(Target.calculateHpPercent() >= 75 && chosenSkill != targetSkillChoice)
                        {
                            conditionalDamage = 12.5;
                        }
                        break;
                    }
                    case INTELLIGENCE: {
                        if (Target.getSkillRechargeTime(Skills.SCISSORS_POKE) > 0) conditionalDamage += 3;
                        if (Target.getSkillRechargeTime(Skills.ROCK_THROW) > 0 || Target.getSkillRechargeTime(Skills.SHOOT_THE_MOON) > 0) conditionalDamage += 2;
                        break;
                    }
                }
                break;

            case PAPER_CUT:
                switch (User.getPetType()) {
                    case POWER: {
                        if(targetSkillChoice == Skills.PAPER_CUT)
                        {
                            conditionalDamage = randomDamage * 5;
                        }
                        break;
                    }
                    case SPEED: {
                        if(Target.calculateHpPercent() >= 25 && Target.calculateHpPercent() <= 75 && chosenSkill != targetSkillChoice)
                        {
                            conditionalDamage = 12.5;
                        }
                        break;
                    }
                    case INTELLIGENCE: {
                        if (Target.getSkillRechargeTime(Skills.ROCK_THROW) > 0) conditionalDamage += 3;
                        if (Target.getSkillRechargeTime(Skills.PAPER_CUT) > 0 || Target.getSkillRechargeTime(Skills.SHOOT_THE_MOON) > 0) conditionalDamage += 2;
                        break;

                    }
                }
                break;

            case SCISSORS_POKE:
                switch (User.getPetType()) {
                    case POWER: {
                        if(targetSkillChoice == Skills.ROCK_THROW)
                        {
                            conditionalDamage = randomDamage * 5;
                        }
                        break;
                    }
                    case SPEED: {
                        if(Target.calculateHpPercent() <= 25 && chosenSkill != targetSkillChoice)
                        {
                            conditionalDamage = 12.5;
                        }
                        break;
                    }
                    case INTELLIGENCE: {
                        if (Target.getSkillRechargeTime(Skills.PAPER_CUT) > 0) conditionalDamage += 3;
                        if (Target.getSkillRechargeTime(Skills.SCISSORS_POKE) > 0 || Target.getSkillRechargeTime(Skills.SHOOT_THE_MOON) > 0) conditionalDamage += 2;
                        break;
                    }
                }
                break;
            case SHOOT_THE_MOON:
                switch (User.getPetType()) {
                    case POWER, SPEED, INTELLIGENCE: {
                        if (User.getSkillPrediction() == targetSkillChoice)
                            conditionalDamage += 20;
                        break;
                    }
                }
                break;
        }

        //Returns total damage dealt by move
        return conditionalDamage;
    }
}