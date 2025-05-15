package edu.dselent.player.spring2025.section2.team05;
import edu.dselent.player.PetTypes;
import edu.dselent.skill.Skills;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/*
Class for calculating what opponent is based on information, uses statics as it just stores information
without being instantiated
*/

public class OracleSubroutine {
    static PetTypes opposingPetType = null;
    static ArrayList<Skills> skillsUsed = new ArrayList<>(); //ArrayList to attempt to think of opponent pattern
    static Random random = new Random(2005);



    // for ROF logic
    private static double cachedOurHp  = 100.0;
    private static double cachedOppHp = 100.0;
    // for ROF logic
    public static void cacheHp(double our, double opp) {
        cachedOurHp  = our;
        cachedOppHp = opp;
    }

    private static double ourTotalHp()
    {
        return cachedOurHp;
    }

    private static double opponentTotalHp()
    {
        return cachedOppHp;
    }




    /**
     * A method to predict an opponents skill based upon there cooldowns, our cooldowns, our HP, and any other information we have on the opposing pet
     * @param ourHP our currnet HP
     * @param ourCooldowns our current move cooldowns
     * @param opponentCooldowns our opponents move cooldowns
     * @return a prediction of what move the opponent will use next
     */
    public static Skills predictOpponentSkill(Double ourHP, ArrayList<Integer> ourCooldowns,  ArrayList<Integer> opponentCooldowns)
    {
        /*
        ROCK_THROW_Available = 0;
        PAPER_CUT = 1;
        SCISSOR_POKE_Available = 2;
        SHOOT_THE_MOON_Available = 3;
        REVERSAL_OF_FORTUNE_Available = 4;
        */

        ArrayList<Skills> usableSkills = new ArrayList<>();
        usableSkills.add(Skills.ROCK_THROW);
        usableSkills.add(Skills.PAPER_CUT);
        usableSkills.add(Skills.SCISSORS_POKE);
        usableSkills.add(Skills.SHOOT_THE_MOON);
        usableSkills.add(Skills.REVERSAL_OF_FORTUNE);

        ArrayList<Skills> ourUsableSkills = new ArrayList<>();
        ourUsableSkills.add(Skills.ROCK_THROW);
        ourUsableSkills.add(Skills.PAPER_CUT);
        ourUsableSkills.add(Skills.SCISSORS_POKE);
        ourUsableSkills.add(Skills.SHOOT_THE_MOON);
        ourUsableSkills.add(Skills.REVERSAL_OF_FORTUNE);

        //Checks for what opponent moves are on cooldown
        for(int i = 0; i < usableSkills.size(); i++) {
            if (opponentCooldowns.get(i) != 0) {
                usableSkills.remove(i);
                i--;
            }
        }

        for(int i = 0; i < ourUsableSkills.size(); i++) {
            if (ourCooldowns.get(i) != 0) {
                ourUsableSkills.remove(i);
                i--;
            }
        }

        if(ourHP < 20 && usableSkills.contains(Skills.SHOOT_THE_MOON))
        {
            return Skills.SHOOT_THE_MOON;
        }

        switch(opposingPetType) {
            case POWER: {
                // rock throw on cooldown so they assume we use paper cut so they use scissors poke
                if (!usableSkills.contains(Skills.ROCK_THROW)) {
                    if (usableSkills.contains(Skills.SCISSORS_POKE)) {
                        return Skills.SCISSORS_POKE;
                    }
                    else if (usableSkills.contains(Skills.PAPER_CUT)) {
                        return Skills.PAPER_CUT;
                    }
                    else {
                        return Skills.SHOOT_THE_MOON;
                    }
                }

                if (!usableSkills.contains(Skills.SCISSORS_POKE)) {
                    if (usableSkills.contains(Skills.PAPER_CUT)) {
                        return Skills.PAPER_CUT;
                    }
                    else if (usableSkills.contains(Skills.ROCK_THROW)) {
                        return Skills.ROCK_THROW;
                    }
                    else {
                        return Skills.SHOOT_THE_MOON;
                    }
                }
                if (!usableSkills.contains(Skills.PAPER_CUT)) {
                    if (usableSkills.contains(Skills.ROCK_THROW)) {
                        return Skills.ROCK_THROW;
                    }
                    else if (usableSkills.contains(Skills.SCISSORS_POKE)) {
                        return Skills.SCISSORS_POKE;
                    }
                    else {
                        return Skills.SHOOT_THE_MOON;
                    }
                }
            }

            // there is a good case that the speed opponent doesnt use shoot the moon vs an int pet
            case SPEED: {

                if (ourHP >= 75) {
                    if (usableSkills.contains(Skills.ROCK_THROW)) {
                        return Skills.ROCK_THROW;
                    }
                    else if (usableSkills.contains(Skills.SHOOT_THE_MOON) && ourUsableSkills.contains(Skills.PAPER_CUT)) {
                        return Skills.SHOOT_THE_MOON;
                    }
                    else {
                        int choice = random.nextInt(0, 1);
                        if (choice == 1) {
                            return Skills.SCISSORS_POKE;
                        }
                        else {
                            return Skills.PAPER_CUT;
                        }
                    }
                }
                if (ourHP >= 25 && ourHP < 75) {
                    if (usableSkills.contains(Skills.SCISSORS_POKE)) {
                        return Skills.SCISSORS_POKE;
                    }
                    else if (usableSkills.contains(Skills.SHOOT_THE_MOON) && ourUsableSkills.contains(Skills.ROCK_THROW)) {
                        return Skills.SHOOT_THE_MOON;
                    }
                    else {
                        int choice = random.nextInt(0, 1);
                        if (choice == 1) {
                            return Skills.ROCK_THROW;
                        }
                        else {
                            return Skills.PAPER_CUT;
                        }
                    }
                }
                if (ourHP < 25) {
                    if (usableSkills.contains(Skills.PAPER_CUT)) {
                        return Skills.PAPER_CUT;
                    } else if (usableSkills.contains(Skills.SHOOT_THE_MOON) && ourUsableSkills.contains(Skills.SCISSORS_POKE)) {
                        return Skills.SHOOT_THE_MOON;
                    }
                    else {
                        int choice = random.nextInt(0, 1);
                        if (choice == 1) {
                            return Skills.SCISSORS_POKE;
                        }
                        else {
                            return Skills.ROCK_THROW;
                        }
                    }
                }

            }
            // we assume they wont use shoot the moon because bigger risk but punishing vs an INT pet which we are
            case INTELLIGENCE: {
                double RockThrowConditionalDamage = OracleSubroutine.calculateCoreConditionalMoveDamage(Skills.ROCK_THROW, ourCooldowns);
                double ScissorPokeConditionalDamage = OracleSubroutine.calculateCoreConditionalMoveDamage(Skills.SCISSORS_POKE, ourCooldowns);
                double PaperCutConditionalDamage = OracleSubroutine.calculateCoreConditionalMoveDamage(Skills.PAPER_CUT, ourCooldowns);

                if (!usableSkills.contains(Skills.ROCK_THROW)) {
                    if (ScissorPokeConditionalDamage > PaperCutConditionalDamage && opponentCooldowns.get(2) == 0) {
                        return Skills.SCISSORS_POKE;
                    }
                    else if (opponentCooldowns.get(1) == 0) {
                        return Skills.PAPER_CUT;
                    }
                    else {
                        return Skills.REVERSAL_OF_FORTUNE; //SHOULD NEVER OCCUR
                    }
                } else if (!usableSkills.contains(Skills.SCISSORS_POKE)) {
                    if (RockThrowConditionalDamage > PaperCutConditionalDamage && opponentCooldowns.get(0) == 0) {
                        return Skills.ROCK_THROW;
                    }
                    else if (opponentCooldowns.get(1) == 0) {
                        return Skills.PAPER_CUT;
                    }
                    else {
                        return Skills.REVERSAL_OF_FORTUNE; //SHOULD NEVER OCCUR
                    }
                } else if (!usableSkills.contains(Skills.PAPER_CUT)) {
                    if (RockThrowConditionalDamage > ScissorPokeConditionalDamage && opponentCooldowns.get(0) == 0) {
                        return Skills.ROCK_THROW;
                    }
                    else if (opponentCooldowns.get(2) == 0) {
                        return Skills.PAPER_CUT;
                    }
                    else {
                        return Skills.REVERSAL_OF_FORTUNE; //SHOULD NEVER OCCUR
                    }
                } else {
                    ArrayList<Double> conditionalDamages = new ArrayList<>();

                    conditionalDamages.add(RockThrowConditionalDamage);
                    conditionalDamages.add(ScissorPokeConditionalDamage);
                    conditionalDamages.add(PaperCutConditionalDamage);

                    int maxIndex = -1;
                    double maxValue = 0;

                    //Searches for highest damage move
                    for (int i = 0; i < 2; i++) {
                        if (conditionalDamages.get(i) > maxValue) {
                            maxIndex = i;
                            maxValue = conditionalDamages.get(i);
                        }
                    }

                    if (maxIndex == -1) {
                        maxIndex = 0;
                    }

                    switch (maxIndex) {
                        case (0): {
                            if (opponentCooldowns.get(0) == 0) {
                                return Skills.ROCK_THROW;
                            }
                            else {
                                if (ScissorPokeConditionalDamage > PaperCutConditionalDamage) {
                                    return Skills.SCISSORS_POKE;
                                }
                                else {
                                    return Skills.PAPER_CUT;
                                }
                            }
                        }
                        case (1): {
                            if (opponentCooldowns.get(1) == 0) {
                                return Skills.PAPER_CUT;
                            }
                            else {
                                if (RockThrowConditionalDamage > PaperCutConditionalDamage) {
                                    return Skills.ROCK_THROW;
                                }
                                else {
                                    return Skills.PAPER_CUT;
                                }
                            }
                        }
                        case (2): {
                            if (opponentCooldowns.get(2) == 0) {
                                return Skills.SCISSORS_POKE;
                            }
                            else {
                                if (RockThrowConditionalDamage > PaperCutConditionalDamage) {
                                    return Skills.ROCK_THROW;
                                }
                                else {
                                    return Skills.PAPER_CUT;
                                }
                            }
                        }
                    }
                }
            }
        }
        return null; //If no skill prediction is made, SHOULD NEVER OCCUR
    }

    /**
     * Method to reccomend what skill to use with the Oracle subroutines information
     * @param predictedSkill skill we predict the opponent will use
     * @param opponentCooldowns cooldowns of our opponent
     * @param ourCooldowns cooldowns of our moves
     * @return
     */


    public static Skills getOracleSkillRecommendation(Double ourHP, Skills predictedSkill, ArrayList<Integer> opponentCooldowns, ArrayList<Integer> ourCooldowns)
    {
        /*
        Skill Index Key
        ROCK_THROW_Available = 0;
        PAPER_CUT = 1;
        SCISSOR_POKE_Available = 2;
        SHOOT_THE_MOON_Available = 3;
        REVERSAL_OF_FORTUNE_Available = 4;
        */

        Skills recommendation = null;
        double RockThrowConditionalDamage = OracleSubroutine.calculateCoreConditionalMoveDamage(Skills.ROCK_THROW, opponentCooldowns);
        double ScissorPokeConditionalDamage = OracleSubroutine.calculateCoreConditionalMoveDamage(Skills.SCISSORS_POKE, opponentCooldowns);
        double PaperCutConditionalDamage =  OracleSubroutine.calculateCoreConditionalMoveDamage(Skills.PAPER_CUT, opponentCooldowns);
        switch(opposingPetType)
        {
            case POWER:
            {
//                return chooseVsPower(ourHP, opponentCooldowns, ourCooldowns);
//                if(predictedSkill == Skills.ROCK_THROW) {
//                    if(RockThrowConditionalDamage > PaperCutConditionalDamage && ourCooldowns.get(0) == 0)
//                    {
//                        return Skills.ROCK_THROW;
//                    }
//                    else
//                    {
//                        return Skills.PAPER_CUT;
//                    }
//                }
//                else if (predictedSkill == Skills.PAPER_CUT) {
//                    if(ScissorPokeConditionalDamage > PaperCutConditionalDamage  && ourCooldowns.get(1) == 0)
//                    {
//                        return Skills.SCISSORS_POKE;
//                    }
//                    else
//                    {
//                        return Skills.PAPER_CUT;
//                    }
//                }
//                else if(predictedSkill == Skills.SCISSORS_POKE && ourCooldowns.get(2) == 0) {
//                    if(ScissorPokeConditionalDamage > RockThrowConditionalDamage)
//                    {
//                        return Skills.SCISSORS_POKE;
//                    }
//                    else
//                    {
//                        return Skills.ROCK_THROW;
//                    }
//                }
                 /*
                    Shoot the Moon and Reversal of Fortune do not impact predicting against a POWER
                    type opponent
                 */
//                else {
//                    ArrayList<Double> conditionalDamages = new ArrayList<>();
//
//                    conditionalDamages.add(RockThrowConditionalDamage);
//                    conditionalDamages.add(ScissorPokeConditionalDamage);
//                    conditionalDamages.add(PaperCutConditionalDamage);
//
//                    int maxIndex = -1;
//                    double maxValue = 0;
//
//                    //Searches for highest damage move
//                    for(int i = 0; i < 2; i++)
//                    {
//                        if(conditionalDamages.get(i) > maxValue)
//                        {
//                            maxIndex = i;
//                            maxValue = conditionalDamages.get(i);
//                        }
//                    }
//
//                    if(maxIndex == -1)
//                    {
//                        maxIndex = 0;
//                    }
//
//                    switch(maxIndex)
//                    {
//                        case(0):
//                        {
//                            if(ourCooldowns.get(0) == 0)
//                            {
//                                return Skills.ROCK_THROW;
//                            }
//                            else
//                            {
//                                if(ScissorPokeConditionalDamage > PaperCutConditionalDamage)
//                                {
//                                    return Skills.SCISSORS_POKE;
//                                }
//                                else
//                                {
//                                    return Skills.PAPER_CUT;
//                                }
//                            }
//                        }
//                        case(1):
//                        {
//                            if(ourCooldowns.get(1) == 0)
//                            {
//                                return Skills.PAPER_CUT;
//                            }
//                            else
//                            {
//                                if(RockThrowConditionalDamage > PaperCutConditionalDamage)
//                                {
//                                    return Skills.ROCK_THROW;
//                                }
//                                else
//                                {
//                                    return Skills.PAPER_CUT;
//                                }
//                            }
//                        }
//                        case(2):
//                        {
//                            if(ourCooldowns.get(2) == 0)
//                            {
//                                return Skills.SCISSORS_POKE;
//                            }
//                            else
//                            {
//                                if(RockThrowConditionalDamage > PaperCutConditionalDamage)
//                                {
//                                    return Skills.ROCK_THROW;
//                                }
//                                else
//                                {
//                                    return Skills.PAPER_CUT;
//                                }
//                            }
//                        }
//                    }
//                }

            }
            case INTELLIGENCE:
            {

//                return chooseVsIntelligence(ourHP, opponentCooldowns, ourCooldowns);
                return chooseVsIntelligence(predictedSkill, opponentCooldowns, ourCooldowns);


            }
            case SPEED:
            {
                // logic for VS default speed pet.
                // idk about you guys but much easier for me to follow the logic being outside the cases.
                // also allows for easier bug fixing with methods instead of hardcoded logic built into cases.
                return chooseVsSpeed(ourHP, opponentCooldowns, ourCooldowns);


            }
        }

        return null;
    }









    public static Skills chooseVsIntelligence(Skills predictedSkill, ArrayList<Integer> opponentCooldowns, ArrayList<Integer> ourCooldowns) {

        // STM ready
        if (ourCooldowns.get(Skills.SHOOT_THE_MOON.ordinal()) == 0 && predictedSkill != null) {
            return Skills.SHOOT_THE_MOON;
        }

        // DefaultIntelligence plays the counter to whichever core of ours is on cooldown.
        // So we throw their counter.
        // we're recharging rock
        if (ourCooldowns.get(Skills.ROCK_THROW.ordinal()) > 0) {
            // beats their PAPER
            return Skills.SCISSORS_POKE;
        }
        if (ourCooldowns.get(Skills.PAPER_CUT.ordinal()) > 0) {
            // beats their SCISSORS
            return Skills.ROCK_THROW;
        }
        if (ourCooldowns.get(Skills.SCISSORS_POKE.ordinal()) > 0) {
            // beats their ROCK
            return Skills.PAPER_CUT;
        }
        // same as vs speed, use w/e is ready
        for (Skills core : List.of(Skills.ROCK_THROW,
                Skills.PAPER_CUT,
                Skills.SCISSORS_POKE)) {
            if (ourCooldowns.get(core.ordinal()) == 0) {
                return core;
            }
        }

        // default
        return Skills.REVERSAL_OF_FORTUNE;
    }






















    // currently like 68% WR. More than enough.
    //===============VS SPEED========== stuff
    // ideally core skill beats the other
    private static Skills counterCore(Skills skill) {
        if (skill == Skills.ROCK_THROW)
            // paper beats rock
            return Skills.PAPER_CUT;

        if (skill == Skills.PAPER_CUT)
            // scissors beat paper
            return Skills.SCISSORS_POKE;

        if (skill == Skills.SCISSORS_POKE)
            // rock beats scissors
            return Skills.ROCK_THROW;

        // fallback
        return Skills.ROCK_THROW;
    }


    // what defaultspeed is probably doing next -- idk about what player speed pets will do
    private static Skills predictSpeed(double ourHp, ArrayList<Integer> opponentCooldowns, ArrayList<Integer> ourCooldowns)
    {
        // stm = shoot the moon
        boolean theirStmReady = opponentCooldowns.get(Skills.SHOOT_THE_MOON.ordinal()) == 0;

        int ourSkillsOnCd = 0;
        for (int cd : ourCooldowns) {
            if (cd > 0) { ourSkillsOnCd++; }
        }

        // defaultspeed condition, stm ready and we have skills on cd or round 1
        // so they have 50/50 chance to hit it, very reasonable for them i think
        if (theirStmReady && (ourSkillsOnCd >= 3 || ourHp == 100.0)) {
            return Skills.SHOOT_THE_MOON;
        }

        // otherwise base off our hp for their bonuses
        if (ourHp >= 75.0) {
            // their hp high  ---> ROCK_THROW bias
            return Skills.ROCK_THROW;
        }
        if (ourHp > 25.0) {
            // their mid hp ---> SCISSORS_POKE bias
            return Skills.SCISSORS_POKE;
        }
        // their low hp ---> PAPER_CUT bias
        return Skills.PAPER_CUT;
    }

    private static Skills predictIntelligence(double ourHp, ArrayList<Integer> opponentCooldowns, ArrayList<Integer> ourCooldowns){

        Skills chosenSkill = null;
        if(ourCooldowns.get(Skills.SCISSORS_POKE.ordinal()) != 0 && opponentCooldowns.get(Skills.ROCK_THROW.ordinal()) == 0){
            chosenSkill = Skills.ROCK_THROW;

        } else if (ourCooldowns.get(Skills.PAPER_CUT.ordinal()) != 0 && opponentCooldowns.get(Skills.SCISSORS_POKE.ordinal()) == 0) {
            chosenSkill = Skills.SCISSORS_POKE;

        }
        else if (ourCooldowns.get(Skills.ROCK_THROW.ordinal()) != 0 && opponentCooldowns.get(Skills.PAPER_CUT.ordinal()) == 0) {
            chosenSkill = Skills.PAPER_CUT;

        }
        else if(ourCooldowns.get(Skills.SHOOT_THE_MOON.ordinal()) != 0){
            if(ourCooldowns.get(Skills.SCISSORS_POKE.ordinal()) !=0 && opponentCooldowns.get(Skills.SCISSORS_POKE.ordinal()) == 0){
                chosenSkill = Skills.SCISSORS_POKE;
            }
            else if(ourCooldowns.get(Skills.PAPER_CUT.ordinal()) != 0 && opponentCooldowns.get(Skills.PAPER_CUT.ordinal()) == 0){
                chosenSkill = Skills.PAPER_CUT;
            }
            else if(ourCooldowns.get(Skills.ROCK_THROW.ordinal()) != 0 && opponentCooldowns.get(Skills.ROCK_THROW.ordinal()) == 0){
                chosenSkill = Skills.ROCK_THROW;
            }
        }
        else if(opponentCooldowns.get(Skills.REVERSAL_OF_FORTUNE.ordinal()) == 0){
            chosenSkill = Skills.REVERSAL_OF_FORTUNE;
        }
        return chosenSkill;

    }

    private static Skills chooseVsPower(double ourhp, ArrayList<Integer> opponentCooldowns, ArrayList<Integer> ourCooldowns){
        Skills chosenSkill = null;
        if(opponentCooldowns.get(Skills.ROCK_THROW.ordinal()) != 0){
            if(ourCooldowns.get(Skills.PAPER_CUT.ordinal())==0){
               chosenSkill = Skills.PAPER_CUT;
            }
            else if(ourCooldowns.get(Skills.ROCK_THROW.ordinal()) == 0){
                chosenSkill = Skills.ROCK_THROW;
            }
        }
        else if(opponentCooldowns.get(Skills.PAPER_CUT.ordinal()) != 0){
            if(ourCooldowns.get(Skills.SCISSORS_POKE.ordinal()) == 0){
                chosenSkill = Skills.SCISSORS_POKE;
            }
            else if(ourCooldowns.get(Skills.PAPER_CUT.ordinal()) == 0){
                chosenSkill = Skills.PAPER_CUT;
            }
        }
        else if(opponentCooldowns.get(Skills.SCISSORS_POKE.ordinal()) != 0){
            if(ourCooldowns.get(Skills.ROCK_THROW.ordinal()) == 0){
                chosenSkill = Skills.ROCK_THROW;
            }
            else if(ourCooldowns.get(Skills.SCISSORS_POKE.ordinal())==0){
                chosenSkill = Skills.SCISSORS_POKE;
            }
        }
        return chosenSkill;
    }


    // our move choices vs default speed
    private static Skills chooseVsSpeed(double ourHp, ArrayList<Integer> opponentCooldowns, ArrayList<Integer> ourCooldowns)
    {
        Skills opponentLikelyMove = predictSpeed(ourHp, opponentCooldowns, ourCooldowns);

        // opp trys to shoot the moon
        if (opponentLikelyMove == Skills.SHOOT_THE_MOON) {

            // metagame what they will think sort of thing... but's the default speed so not very meta
            Skills theyWillPredict;

            int cdRock = ourCooldowns.get(Skills.ROCK_THROW.ordinal());
            int cdScissors = ourCooldowns.get(Skills.SCISSORS_POKE.ordinal());
            int cdPaper = ourCooldowns.get(Skills.PAPER_CUT.ordinal());

            if (cdRock == 0 && cdScissors == 0 && cdPaper == 0) {
                // they guess ROCK_THROW when our cores are not on cd
                theyWillPredict = Skills.ROCK_THROW;
            } else if (cdRock > 0) {

                // they guess the first core that IS on cd
                theyWillPredict = Skills.PAPER_CUT;

            } else if (cdScissors > 0) {
                theyWillPredict = Skills.ROCK_THROW;
            } else {
                // last choice
                theyWillPredict = Skills.SCISSORS_POKE;
            }

            // now we pick a core skill that doesnt match that
            if (theyWillPredict == Skills.ROCK_THROW && cdScissors == 0) {
                return Skills.SCISSORS_POKE;
            }
            if (theyWillPredict == Skills.PAPER_CUT  && cdRock == 0) {
                return Skills.ROCK_THROW;
            }
            //default
            return Skills.PAPER_CUT;
        }

        // other case, core skills
        Skills counterMove = counterCore(opponentLikelyMove);

        // if a counter is off cooldown use it
        if (ourCooldowns.get(counterMove.ordinal()) == 0) {
            return counterMove;
        }

        //shoot the moon attempt from OUR pet
        boolean ourStmReady = ourCooldowns.get(Skills.SHOOT_THE_MOON.ordinal()) == 0;
        if (ourStmReady) {
            /* favour STM 70 % of the time if our chosen counter is on cd */
            double roll = Math.random();
            if (roll < 0.70) {
                // chooseSkill() will record the prediction inside ThatTeamInTheBack.java
                return Skills.SHOOT_THE_MOON;
            }
        }

        // find the first core skill that is not on cd
        for (Skills core : List.of(Skills.ROCK_THROW,
                Skills.SCISSORS_POKE,
                Skills.PAPER_CUT)) {
            if (ourCooldowns.get(core.ordinal()) == 0) {
                return core;
            }
        }
        // ROF
        return Skills.REVERSAL_OF_FORTUNE;
    }

    private static Skills chooseVsIntelligence(double ourHp, ArrayList<Integer> opponentCooldowns, ArrayList<Integer> ourCooldowns){
        Skills opponentLikelyMove = predictIntelligence(ourHp, opponentCooldowns, ourCooldowns);

        // other case, core skills
        Skills counterMove = counterCore(opponentLikelyMove);

        // if a counter is off cooldown use it
        if (ourCooldowns.get(counterMove.ordinal()) == 0) {
            return counterMove;
        }
        else if (ourCooldowns.get(opponentLikelyMove.ordinal()) == 0) {
            return opponentLikelyMove;
        }


        // find the first core skill that is not on cd
        for (Skills core : List.of(Skills.ROCK_THROW,
                Skills.SCISSORS_POKE,
                Skills.PAPER_CUT)) {
            if (ourCooldowns.get(core.ordinal()) == 0) {
                return core;
            }
        }

        return Skills.REVERSAL_OF_FORTUNE;
    }


















    /**
     * Returns the ConditionalDamage of a move for an INT pet(Our pet type) based on opponents cooldowns pulled from main class
     * @param moveOfChoice move to be used
     * @return the conditionalDamage of the moveOfChoice param.
     */
    public static double calculateCoreConditionalMoveDamage(Skills moveOfChoice, ArrayList<Integer> opponentCooldowns)
    {

        // i am so defeated by these out of bounds but i will try to fix...
        // so issue was when the method returns to caller, this method reuses the same list instance of paper_cut and scissors_poke
        // the 2nd time through the method, the list length is 3... and it breaks afaik.
        // i'm not great with the index stuff, so i just try to avoid removing stuff because of all that.
        // like you need to do safety checks and consider where things are deleted and what other components of the system expect/require.

        // so basically, the this mutates the list that the caller (our pet) intends to read multiple times.
        // so i am just refactoring to use ordinal. it plays very nice with enums which the skills are.

        double damage = 0;
        switch(moveOfChoice)
        {
            case ROCK_THROW -> {
                if (opponentCooldowns.get(Skills.SCISSORS_POKE.ordinal())    > 0) damage += 3;
                else if (opponentCooldowns.get(Skills.ROCK_THROW.ordinal())       > 0) damage += 2;
                else if (opponentCooldowns.get(Skills.SHOOT_THE_MOON.ordinal())   > 0) damage += 2;
            }
            case PAPER_CUT -> {
                if (opponentCooldowns.get(Skills.ROCK_THROW.ordinal())       > 0) damage += 3;
                else if (opponentCooldowns.get(Skills.PAPER_CUT.ordinal())        > 0) damage += 2;
                else if (opponentCooldowns.get(Skills.SHOOT_THE_MOON.ordinal())   > 0) damage += 2;
            }
            case SCISSORS_POKE -> {
                if (opponentCooldowns.get(Skills.PAPER_CUT.ordinal())        > 0) damage += 3;
                else if (opponentCooldowns.get(Skills.SCISSORS_POKE.ordinal())    > 0) damage += 2;
                else if (opponentCooldowns.get(Skills.SHOOT_THE_MOON.ordinal())   > 0) damage += 2;
            }
        }
        return damage;
    }



//        opponentCooldowns.remove(4); //Reversal of Fortune value not used in calculations

//        {
//            case ROCK_THROW:
//            {
//                /*
//                Skill Index Key post removal of PAPER_CUT and ROF
//                ROCK_THROW = 0;
//                SCISSOR_POKE = 1;
//                SHOOT_THE_MOON = 2;
//                */
//                opponentCooldowns.remove(1);
//                if(opponentCooldowns.get(0) > 0)
//                {
//                    damage += 2;
//                }
//                if(opponentCooldowns.get(1) > 0)
//                {
//                    damage += 3;
//                }
//                if(opponentCooldowns.get(2) > 0)
//                {
//                    damage += 2;
//                }
//            }
//            case PAPER_CUT:
//            {
//                /*
//                Skill Index Key post removal of SCISSOR_POKE and ROF
//                ROCK_THROW = 0;
//                PAPER_CUT = 1;
//                SHOOT_THE_MOON = 2;
//                */
//                opponentCooldowns.remove(2);
//                if(opponentCooldowns.get(0) > 0)
//                {
//                    damage += 3;
//                }
//                if(opponentCooldowns.get(1) > 0)
//                {
//                    damage += 2;
//                }
//                if(opponentCooldowns.get(2) > 0)
//                {
//                    damage += 2;
//                }
//            }
//            case SCISSORS_POKE:
//            {
//                /*
//                Skill Index Key post removal of ROCK_THROW and ROF
//                PAPER_CUT = 0;
//                SCISSOR_POKE = 1;
//                SHOOT_THE_MOON = 2;
//                */
//                opponentCooldowns.remove(0);
//                if(opponentCooldowns.get(0) > 0)
//                {
//                    damage += 3;
//                }
//                if(opponentCooldowns.get(1) > 0)
//                {
//                    damage += 2;
//                }
//                if(opponentCooldowns.get(2) > 0)
//                {
//                    damage += 2;
//                }
//            }
//            return damage;
//        }

    //        return damage;
//    }
    public static void updateOpponentPetType(PetTypes type)
    {
        opposingPetType = type;
    }

    public static PetTypes getOpposingPetType()
    {
        return opposingPetType;
    }

    //Resets this class
    public static void resetSubroutine()
    {
        opposingPetType = null;
        skillsUsed.clear();
        random = new Random(2005);
    }
}
