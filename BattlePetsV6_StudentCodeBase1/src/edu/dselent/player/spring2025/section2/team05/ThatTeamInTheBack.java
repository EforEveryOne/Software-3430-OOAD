package edu.dselent.player.spring2025.section2.team05;

import edu.dselent.event.*;
import edu.dselent.player.PetInstance;
import edu.dselent.player.PetTypes;
import edu.dselent.settings.PlayerSettings;
import edu.dselent.skill.Skills;
import edu.dselent.skill.instances.ShootTheMoonInstance;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


//Type we are going to use: Intelligence
public class ThatTeamInTheBack extends PetInstance {


    //Cooldown ArrayLists
    //0 - ROCK_THROW
    //1 - PAPER_CUT
    //2 - SCISSOR_POKE
    //3 - SHOOT_THE_MOON
    //4 - REVERSAL_OF_FORTUNE


    // declare and initialise stuff
    private final ArrayList<Integer> selfCd = new ArrayList<>(List.of(0,0,0,0,0));
    private final ArrayList<Integer> opponentCd = new ArrayList<>(List.of(0,0,0,0,0));
    private int selfUid = -1;
    private int opponentUid = -1;
    private PetTypes opponentType = null;


    // for us when fighting against another INT pet
    // we want to remember after each round.
    private Skills lastCoreSkillUsed = null; // ACTUALLY idk about this anymore...

    private Skills oppLastCore = null;

    private double opponentHp;



    public ThatTeamInTheBack(int playableUid, PlayerSettings playerSettings) {
        super(playableUid, playerSettings);

    }

    // so the idea here that update will be used to build our information which we will use inside oraclesubroutine, etc
    @Override
    public void update(Object event) {

        if (event instanceof FightStartEvent fightStartEvent) {

            // figure out our index and the first opponent we’ll face
            // should be this way so we can fight 1v1 or other game modes
            for (PlayerEventInfo p : fightStartEvent.getPlayerEventInfoList()) {
                if (p.getPetName().equals(getPetName())) {
                    selfUid = p.getPlayableUid();
                    opponentUid = (selfUid + 1) % fightStartEvent.getPlayerEventInfoList().size();
                }


                // how to get opp hp
                opponentHp = fightStartEvent.getPlayerEventInfoList().get(opponentUid).getStartingHp();

            }
            opponentType = fightStartEvent.getPlayerEventInfoList().get(opponentUid).getPetType();
            OracleSubroutine.resetSubroutine();
            OracleSubroutine.updateOpponentPetType(opponentType);
            Collections.fill(selfCd, 0);
            Collections.fill(opponentCd, 0);
        }


        else if (event instanceof AttackEvent attackEvent) {

//            attackEvent.getAttackingSkillChoice();
//            attackEvent.getVictimPlayableUid();
//            attackEvent.getAttackingSkillChoice();

            // trying to get our hp and enemy hp to work correctly, my otherway was NOT working.
            double dmg = attackEvent.getDamage().getRandomDamage() + attackEvent.getDamage().getConditionalDamage();
            if (attackEvent.getVictimPlayableUid() == opponentUid) {
                // keep enemy HP total correct (been having issues with tracking this, so hope this one works)
                opponentHp -= dmg;
            }

            // find out who is attacking
            // find out who is attacking
            if (attackEvent.getAttackingPlayableUid() == opponentUid) {
                stampCooldown(opponentCd, attackEvent.getAttackingSkillChoice());
            }
//            if (attackEvent.getAttackingPlayableUid() == opponentUid)
//            {
//                stampCooldown(opponentCd, attackEvent.getAttackingSkillChoice());
//            }
//            else if (attackEvent.getAttackingPlayableUid() == selfUid)
//            {
//                stampCooldown(selfCd, attackEvent.getAttackingSkillChoice());
//            }

            // our HP
            OracleSubroutine.cacheHp(getCurrentHp(), opponentHp);


        }

        else if (event instanceof RoundStartEvent roundStartEvent) {
            // think we only need this for opp since we have our recharge from petinstance?
            tickDown(opponentCd);
        }
    }

    // hmmmmmmmmm im confused now. having issues, might be here...
    // keep our own track of the cooldowns.
    private void tickDown(ArrayList<Integer> cd) {
        for (int i = 0; i < cd.size(); i++) {
            if (cd.get(i) > 0) cd.set(i, cd.get(i) - 1);
        }
    }


    // so ordinal can return the position of an enum constants based on its declaration. 0 based index
    private void stampCooldown(ArrayList<Integer> cd, Skills skill) {
        if(skill == Skills.SHOOT_THE_MOON || skill == Skills.REVERSAL_OF_FORTUNE) {
            //  6 turn CD
            cd.set(skill.ordinal(), 7); // 6
        } else {
            // 1 turn CD
            cd.set(skill.ordinal(), 2); // 1
        }
    }


    private Skills chooseLastCore() {
        if (getSkillRechargeTime(Skills.ROCK_THROW) > 0)
        {
            return Skills.ROCK_THROW;
        }
        if (getSkillRechargeTime(Skills.PAPER_CUT) > 0)
        {
            return Skills.PAPER_CUT;
        }
        if (getSkillRechargeTime(Skills.SCISSORS_POKE)> 0)
        {
            return Skills.SCISSORS_POKE;
        }
        return null;
    }




    // abstract class method must be implemented/used idk why.
    @Override
    public Skills chooseSkill() {
        // refresh our own cooldowns straight from PetInstance
        // this should be what we use to refresh cooldowns, not the other thing i was doing before (wasn't an issue vs SPEED, is vs INT).
        for (Skills s : Skills.values()) {
            selfCd.set(s.ordinal(), getSkillRechargeTime(s));
        }

        Skills predicted = OracleSubroutine.predictOpponentSkill(getCurrentHp(), selfCd, opponentCd);
        Skills chosenSkill = OracleSubroutine.getOracleSkillRecommendation(getCurrentHp(), predicted, opponentCd, selfCd);


        // just to be safe but, for testing with implementation -- i think it's fine tho, game ran
        if (chosenSkill == null || getSkillRechargeTime(chosenSkill) > 0) {
            for (Skills s : Skills.values())
                if (getSkillRechargeTime(s) == 0)
                {
                    chosenSkill = s;
                    break;
                }
        }


        // if we chose shoot the moon, record our prediction
        // so basically, we also need to tell the game what we predict with shoot the moon.
        if (chosenSkill == Skills.SHOOT_THE_MOON) {
            ((ShootTheMoonInstance) getSkillInstanceMap().get(Skills.SHOOT_THE_MOON)).setPredictedSkillEnum(predicted);
        }

        return chosenSkill;
    }
}
