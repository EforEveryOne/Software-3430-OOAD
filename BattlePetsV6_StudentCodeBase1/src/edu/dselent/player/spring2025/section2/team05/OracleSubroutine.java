package edu.dselent.player.spring2025.section2.team05;

import edu.dselent.player.PetTypes;
import edu.dselent.skill.Skills;

/*
Class for calculating what opponent is based on information, uses statics as it just stores information
without being instantiated
 */

public class OracleSubroutine {
    static PetTypes opposingPetType = null;

    /*
    METHOD Idea
    Utilize an inputting move that is the opponents last used move along with the random and conditional damages
    of that move and run through the calculations required to verify the type based on the move and damage values
    returns NULL if no type can be determined from that move. Also, will store an opposing petType in this class.
    Can use any saved information about the opponent as well.
     */

    /**
     *
     * @param usedSkill skill that the pet controlled by the AI used
     * @param opponentUsedSkill the skill the opponent used
     * @param randomDamage the random damage dealt by the opponents skill
     * @param conditionalDamage the conditional damage dealt by the opponents skill
     * @return
     */
    public static PetTypes predictPowerType(Skills usedSkill, Skills opponentUsedSkill, double randomDamage, double conditionalDamage)
    {
        /*
        Power Pet Predictions
        Can only predict power pets using the three BASIC skills(Rock Throw, Paper Cut, Scissors Poke)

        Conditional Damage is 5 times the random damage of the skill
        indicating a power pet used it

        Case Statement with IF conditions checks all possible scenarios of this occuring
         */
        switch(opponentUsedSkill)
        {
            case ROCK_THROW:
            {
                if(usedSkill == Skills.SCISSORS_POKE)
                {
                    if(conditionalDamage == randomDamage*5)
                    {
                        return PetTypes.POWER;
                    }
                }
            }
            case SCISSORS_POKE:
            {
                if(usedSkill == Skills.PAPER_CUT)
                {
                    if(conditionalDamage == randomDamage*5)
                    {
                        return PetTypes.POWER;
                    }
                }
            }
            case PAPER_CUT:
            {
                if(usedSkill == Skills.ROCK_THROW)
                {
                    if(conditionalDamage == randomDamage*5)
                    {
                        return PetTypes.POWER;
                    }
                }
            }
            return null;
        }

    /**
     * Method to predict the opponents skill by using all stored information about the opposing pet
     */
    public static void predictOpponentSkill()
    {

    }
}
