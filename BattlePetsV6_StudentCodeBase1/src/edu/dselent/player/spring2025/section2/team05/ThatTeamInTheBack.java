package edu.dselent.player.spring2025.section2.team05;

import edu.dselent.event.*;
import edu.dselent.player.PetInstance;
import edu.dselent.player.PetTypes;
import edu.dselent.player.Playable;
import edu.dselent.player.PlayerTypes;
import edu.dselent.settings.PlayerSettings;
import edu.dselent.skill.Skills;

import java.util.ArrayList;
import java.util.List;

//Type we are going to use: Intelligence

public class ThatTeamInTheBack extends PetInstance{

    //Cooldown ArrayLists
    //0 - ROCK_THROW
    //1 - PAPER_CUT
    //2 - SCISSOR_POKE
    //3 - SHOOT_THE_MOON
    //4 - REVERSAL_OF_FORTUNE
    ArrayList<Integer> ourCooldowns;
    ArrayList<Integer> opponentCooldowns;
    public ThatTeamInTheBack(int playableUid, PlayerSettings playerSettings) {
        super(playableUid, playerSettings);

    }

    // construct the AI logic

    // so the idea here that update will be used to build our information list which we will use inside oracle
    @Override
    public void update(Object event) {

        if(event instanceof FightStartEvent){
            FightStartEvent fse = (FightStartEvent) event;
            List<PlayerEventInfo> myList = fse.getPlayerEventInfoList();
            myList.addAll(fse.getPlayerEventInfoList());
        }

        else if (event instanceof AttackEvent) {

            AttackEvent ase = (AttackEvent) event;
           ase.getAttackingSkillChoice();
           ase.getVictimPlayableUid();
           ase.getAttackingSkillChoice();



        }

        else if (event instanceof RoundStartEvent) {
            RoundStartEvent rse = (RoundStartEvent) event;




        }




    }


    // abstract class method must be implemented/used
    @Override
    public Skills chooseSkill() {
        Skills chosenSkill = null;

        // will use orcle to help determine our skill to use along with other logic
        return chosenSkill;
    }


    //this is where we will use our skill prediction, find a place to store cooldowns with the AI
    @Override
    public Skills getSkillPrediction(){
        Skills prediction = null;
        return prediction;
    }
}
