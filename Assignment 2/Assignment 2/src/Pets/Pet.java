package Pets;

import Pets.Skills.RockThrow;
import Pets.Skills.Skills;
import Pets.Types.PetTypes;
import Players.PlayerTypes;

public class Pet implements Playable{



    int UID;
    double hp;
    boolean isAwake = true;
    double currentHp = hp;

    String petName;
    PetTypes petType;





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
        return "";
    }

    @Override
    public String getPetName() {
        return "";
    }

    @Override
    public PlayerTypes getPlayerType() {
        return null;
    }

    @Override
    public PetTypes getPetType() {
        return petType;
    }

    @Override
    public double getCurrentHp() {
        return 0;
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
        return 0;
    }

    @Override
    public double calculateHpPercent() {
        return 0;
    }

    @Override
    public double getStartingHp() {
        return 0;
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
