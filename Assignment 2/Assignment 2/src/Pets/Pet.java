package Pets;

import Pets.Skills.*;
import Pets.Types.*;
import Players.*;
import Players.Types.PlayerTypes;

/**
 * Pet Entity
 */
// Entity
public class Pet implements Playable {

    // Pet shouldn't know who controls it (the player, but player can know their pet).
    // which is to say, control -> entity is the way
    // entity -> control is not the way

    // the example i found is a book has a title and author
    // a book gets borrowed by a user
    // but the book doesnt know who borrowed it.
    // the control handles assigning books to user.
    private String playerName;
    private PlayerTypes playerType;


    private int UID;
    private double hp;
    private boolean isAwake = true;
    private double currentHp = hp;

    private String petName;
    private PetTypes petType;

    //0 = ROCK_THROW
    //1 = PAPER_CUT
    //2 = SCISSORS_POKE
    private int[] skillCooldowns;

    private Skills[] skillOrder;



// pet needs a constructor still

    /**
     * Pet constructor
     * @param petName name of pet
     * @param UID UID of pet
     * @param hp health
     * @param playerName player's name
     * @param petType type of pet
     */
    public Pet(String petName, int UID, double hp, String playerName, PetTypes petType) {
        this.petName = petName;
        this.UID = UID;
        this.hp = hp;
        this.currentHp = hp;
        this.playerName = playerName;
        this.petType = petType;
        this.skillCooldowns = new int[5];
    }


    /**
     * gets player's name
     * @return palyer's name
     */
    @Override
    public String getPlayerName()
    {
        return playerName;
    }

    /**
     * gets player's type
     * @return player's type
     */
    @Override
    public PlayerTypes getPlayerType()
    {
        return playerType;
    }






    //UID

    /**
     * gets the UID
     * @return UID
     */
    @Override
    public int getPlayableUid() {
        return UID;
    }

    /**
     * set's UID
     * @param playableUid The unique id to assign to the current playable object
     */
    @Override
    public void setPlayableUid(int playableUid) {
        this.UID = playableUid;
    }


    /**
     * gets name of pet
     * @return name of pet
     */
    //Pet Name and Type
    @Override
    public String getPetName() {
        return petName;
    }

    /**
     * gets type of pet
     * @return type of pet
     */
    @Override
    public PetTypes getPetType() {
        return petType;
    }


    //HP methods

    /**
     * gets starting hp
     * @return starting hp
     */
    @Override
    public double getStartingHp() {
        return hp;
    }

    /**
     * updates the hp
     * @param hp The hp which will be subtracted from the current hp
     */
    @Override
    public void updateHp(double hp) {

        this.hp = hp;
    }

    /**
     * gets current hp
     * @return current hp
     */
    @Override
    public double getCurrentHp() {
        return currentHp;
    }

    /**
     * sets current hp
     * @param currentHp current hp the pet has
     */
    @Override
    public void setCurrentHp(double currentHp) {

        this.currentHp = currentHp;
    }

    /**
     * calculates percent of hp out of 100
     * @return hp percentage
     */
    @Override
    public double calculateHpPercent() {
        return currentHp / hp * 100;
    }

    /**
     * resets the HP to the starting value
     */
    @Override
    public void resetHp() {

        this.currentHp = hp;
    }


    //is pet "Awake" (Dead)

    /**
     *
     * @return whether the pet is asleep
     */
    @Override
    public boolean isAwake() {
//        return isAwake;
        return currentHp > 0;
    }






    @Override
    public Skills getSkillPrediction() {
        return skillPrediction;
    }

    private Skills skillPrediction;

    // setter for prediction
    public void setSkillPrediction(Skills prediction) {
        this.skillPrediction = prediction;
    }





// trying to fix null issue so we can test the game.
    private Skills nextSkillChoice; // temporarily holds skill for chooseSkill()





    /**
     * sets next skill choice
     * @param skill skill that is being chosen
     */
    public void setNextSkillChoice(Skills skill) {
        this.nextSkillChoice = skill;
    }

    /**
     * chooses skill
     * @return chosen skill
     */
    @Override
    public Skills chooseSkill() {
        return nextSkillChoice;
    }





    //Skill Recharge Time

    /**
     * gets recharge time of the skill
     * @param skill skill
     * @return recharge time
     */
    @Override
    public int getSkillRechargeTime(Skills skill) {
        switch(skill){
            case ROCK_THROW -> {
                return skillCooldowns[0];
            }
            case PAPER_CUT -> {
                return skillCooldowns[1];
            }
            case SCISSORS_POKE -> {
                return skillCooldowns[2];
            }
            case SHOOT_THE_MOON -> {
                return skillCooldowns[3];
            }
            case REVERSAL_OF_FORTUNE -> {
                return skillCooldowns[4];
            }
            default -> {
                return 0;
            }
        }
    }

    /**
     * sets recharge time
     * @param skill skill
     * @param rechargeTime recharge time of skill
     */
    @Override
    public void setRechargeTime(Skills skill, int rechargeTime) {
        switch(skill){
            case ROCK_THROW ->
                skillCooldowns[0] = rechargeTime;
            case PAPER_CUT ->
                skillCooldowns[1] = rechargeTime;
            case SCISSORS_POKE ->
                skillCooldowns[2] = rechargeTime;
            case SHOOT_THE_MOON ->
                skillCooldowns[3] = rechargeTime;
            case REVERSAL_OF_FORTUNE ->
                skillCooldowns[4] = rechargeTime;

        }


    }

    /**
     * order of recharge times
     */
    @Override
    public void decrementRechargeTimes() {
        for (int i = 0; i < skillCooldowns.length; i++) {
            if (skillCooldowns[i] > 0) {
                skillCooldowns[i]--;
            }
        }

    }

    //Resets the pet between fights, hp/cooldowns

    /**
     * resets pet between fights, hp/cooldowns
     */
    @Override
    public void reset() {
        // heal pet
        resetHp();

        // Reset skill cooldowns
        for (Skills skill : Skills.values()) {
            this.setRechargeTime(skill, 0);
        }

        // Any other flags if necessary
        this.isAwake = true;
    }
}
