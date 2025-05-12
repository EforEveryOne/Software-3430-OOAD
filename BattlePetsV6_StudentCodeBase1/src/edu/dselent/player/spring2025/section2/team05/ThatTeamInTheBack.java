package edu.dselent.player.spring2025.section2.team05;

import edu.dselent.event.AttackEvent;
import edu.dselent.event.FightStartEvent;
import edu.dselent.event.PlayerEventInfo;
import edu.dselent.event.RoundStartEvent;
import edu.dselent.player.PetTypes;
import edu.dselent.player.Playable;
import edu.dselent.player.PlayerTypes;
import edu.dselent.settings.PlayerSettings;
import edu.dselent.skill.Skills;

import java.util.ArrayList;
import java.util.List;

//Type we are going to use: Intelligence

public class ThatTeamInTheBack implements Playable {

    //Cooldown ArrayLists
    //0 - ROCK_THROW
    //1 - PAPER_CUT
    //2 - SCISSOR_POKE
    //3 - SHOOT_THE_MOON
    //4 - REVERSAL_OF_FORTUNE
    ArrayList<Integer> ourCooldowns;
    ArrayList<Integer> opponentCooldowns;
    public ThatTeamInTheBack(int playableUid, PlayerSettings playerSettings) {

    }

    @Override
    public void update(Object event) {
        if(event instanceof FightStartEvent fse){
            List<PlayerEventInfo> myList = fse.getPlayerEventInfoList();

        }
        else if(event instanceof AttackEvent ase){

        }
        else if (event instanceof RoundStartEvent rse) {

        }
    }

    @Override
    public int getPlayableUid() {
        return 0;
    }

    @Override
    public void setPlayableUid(int playableUid) {

    }

    @Override
    public String getPlayerName() {
        return null;
    }

    @Override
    public String getPetName() {
        return null;
    }

    @Override
    public PlayerTypes getPlayerType() {
        return null;
    }

    @Override
    public PetTypes getPetType() {
        return null;
    }

    @Override
    public double getStartingHp() {
        return 0;
    }

    @Override
    public void setCurrentHp(double currentHp) {

    }

    @Override
    public double getCurrentHp() {
        return 0;
    }

    @Override
    public Skills chooseSkill() {
        Skills chosenSkill = null;
        return chosenSkill;
    }

    @Override
    public void updateHp(double hp) {

    }

    @Override
    public void resetHp() {

    }

    @Override
    public boolean isAwake() {
        return false;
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
    public void reset() {
        OracleSubroutine.resetSubroutine();
    }

    @Override
    public void decrementRechargeTimes() {

    }

    @Override
    public void setRechargeTime(Skills skill, int rechargeTime) {

    }
}
