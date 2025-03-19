package Pets;

import Pets.Skills.*;
import Pets.Types.*;
import Players.*;
import Players.Types.PlayerTypes;

public class Pet implements Playable{



    private int UID;
    private double hp;
    private boolean isAwake = true;
    private double currentHp = hp;

    private String petName;
    private PetTypes petType;

    private Player player;

    private Skills[] skillOrder;

    @Override
    public int getPlayableUid() {
        return UID;
    }

    @Override
    public void setPlayableUid(int playableUid) {
        this.UID = playableUid;
    }

    @Override
    public String getPlayerName() {
        return player.getPlayerName();
    }

    @Override
    public String getPetName() {
        return petName;
    }

    @Override
    public PlayerTypes getPlayerType() {
        return player.getPlayerType();
    }

    @Override
    public PetTypes getPetType() {
        return petType;
    }

    @Override
    public double getCurrentHp() {
        return currentHp;
    }

    @Override
    public Skills chooseSkill() {
        return null;

    }

    @Override
    public void updateHp(double hp) {

        this.hp = hp;
    }

    @Override
    public void resetHp() {

        this.currentHp = hp;
    }

    @Override
    public void setCurrentHp(double currentHp) {

        this.currentHp = currentHp;
    }

    @Override
    public boolean isAwake() {
        return isAwake;
    }

    @Override
    public Skills getSkillPrediction() {
        return null;
    }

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
    public double calculateHpPercent() {
        return 0;
    }

    @Override
    public double getStartingHp() {
        return hp;
    }

    @Override
    public void reset() {

    }

    @Override
    public void decrementRechargeTimes() {

    }

    @Override
    public void setRechargeTime(Skills skill, int rechargeTime) {

    }
}
