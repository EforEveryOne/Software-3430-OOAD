package edu.dselent.player.spring2025.section2.team05;

import edu.dselent.player.PetTypes;
import edu.dselent.skill.Skills;
import java.util.ArrayList;
import java.util.HashMap;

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
    public static PetTypes predictOpposingType(Skills usedSkill, double randomDamage, double conditionalDamage)
    {

        return null;
    }

    /**
     * Method to predict the opponents skill by using all stored information about the opposing pet
     */
    public static void predictOpponentSkill()
    {

    }
}
