package Pets;

import Pets.Skills.*;
import Pets.Types.*;
import Players.*;
import Players.Types.PlayerTypes;


// Entity
public class Pet implements Playable{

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




// pet needs a constructor still
    public Pet(String petName, int UID, double hp, String playerName, PetTypes petType) {
        this.petName = petName;
        this.UID = UID;
        this.hp = hp;
        this.currentHp = hp;
        this.playerName = playerName;
        this.petType = petType;
    }



    @Override
    public String getPlayerName()
    {
        return playerName;
    }

    @Override
    public PlayerTypes getPlayerType()
    {
        return playerType;
    }


    // pet should not have a player
    //private Player player;

    //Player name and type
//    @Override
//    public String getPlayerName() {
//        return player.getPlayerName();
//    }
//
//    @Override
//    public PlayerTypes getPlayerType() {
//        return player.getPlayerType();
//    }
//






    private Skills[] skillOrder;

    //UID
    @Override
    public int getPlayableUid() {
        return UID;
    }

    @Override
    public void setPlayableUid(int playableUid) {
        this.UID = playableUid;
    }


    //Pet Name and Type
    @Override
    public String getPetName() {
        return petName;
    }

    @Override
    public PetTypes getPetType() {
        return petType;
    }


    //HP methods
    @Override
    public double getStartingHp() {
        return hp;
    }

    @Override
    public void updateHp(double hp) {

        this.hp = hp;
    }

    @Override
    public double getCurrentHp() {
        return currentHp;
    }

    @Override
    public void setCurrentHp(double currentHp) {

        this.currentHp = currentHp;
    }

    @Override
    public double calculateHpPercent() {
        return currentHp / hp * 100;
    }

    @Override
    public void resetHp() {

        this.currentHp = hp;
    }


    //is pet "Awake" (Dead)
    @Override
    public boolean isAwake() {
        return isAwake;
    }


    //AI
    @Override
    public Skills getSkillPrediction() {
        return null;
    }



// trying to fix null issue so we can test the game.
    private Skills nextSkillChoice; // temporarily holds skill for chooseSkill()

    public void setNextSkillChoice(Skills skill) {
        this.nextSkillChoice = skill;
    }

    @Override
    public Skills chooseSkill() {
        return nextSkillChoice;
    }



    // pet should NOT be asking user for input.
    //Returns a skill based on user input
//    @Override
//    public Skills chooseSkill() {
//        int choice = -1; //Method in player will give choice value
//
//        if(choice == 0){
//
//            return Skills.ROCK_THROW;
//        }
//        else if(choice == 1){
//
//            return Skills.PAPER_CUT;
//        }
//        else if(choice == 2){
//
//            return Skills.SCISSORS_POKE;
//
//        }
//        else{
//            return null;
//        }
//
//    }

    //Skill Recharge Time
    @Override
    public int getSkillRechargeTime(Skills skill) {

        if(skill == Skills.ROCK_THROW){

        }
        else if(skill == Skills.PAPER_CUT){

        }
        else if (skill == Skills.SCISSORS_POKE){

        }
        return 0;
    }

    @Override
    public void setRechargeTime(Skills skill, int rechargeTime) {

    }

    @Override
    public void decrementRechargeTimes() {

    }

    //RESETS THE WHOLE PET
    @Override
    public void reset() {
        this.hp = 0;
        this.currentHp = hp;
        //this.player = null;
        this.petType = null;
        this.skillOrder = null;
        this.isAwake = true;
    }
}
