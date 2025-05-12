package edu.dselent.player.spring2025.section2.team05;
import edu.dselent.player.PetTypes;
import edu.dselent.player.defaultintelligence.PaperCut;
import edu.dselent.skill.Skill;
import edu.dselent.skill.Skills;

import java.awt.print.Paper;
import java.util.ArrayList;
import java.util.Random;

/*
Class for calculating what opponent is based on information, uses statics as it just stores information
without being instantiated
*/

public class OracleSubroutine {
    static PetTypes opposingPetType = null;
    static ArrayList<Skills> skillsUsed = new ArrayList<>(); //ArrayList to attempt to think of opponent pattern
    static Random random = new Random(2005);
    /**
     * Method to predict the opponents skill by using all stored information about the opposing pet
     */
    public static Skills predictOpponentSkill(Skills lastUsedSkill, Double ourHP, ArrayList<Integer> ourCooldowns,  ArrayList<Integer> opponentCooldowns)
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

        switch(opposingPetType)
        {
            case POWER:
            {

//                if(lastUsedSkill == Skills.ROCK_THROW)
//                {
//                    usableSkills.remove(Skills.PAPER_CUT);
//                }
//                else if(lastUsedSkill == Skills.PAPER_CUT)
//                {
//                    usableSkills.remove(Skills.SCISSORS_POKE);
//                }
//                else if(lastUsedSkill == Skills.SCISSORS_POKE)
//                {
//                    usableSkills.remove(Skills.ROCK_THROW);
//                }

                // rock throw on cooldown so they assume we use paper cut so they use scissors poke
                if(!usableSkills.contains(Skills.ROCK_THROW))
                {
                    if(usableSkills.contains(Skills.SCISSORS_POKE))
                    {
                        return Skills.SCISSORS_POKE;
                    }
                    else if(usableSkills.contains(Skills.PAPER_CUT))
                    {
                        return Skills.PAPER_CUT;
                    }
                    else
                    {
                        return Skills.SHOOT_THE_MOON;
                    }
                }

               if(!usableSkills.contains(Skills.SCISSORS_POKE))
               {
                   if(usableSkills.contains(Skills.PAPER_CUT))
                   {
                       return Skills.PAPER_CUT;
                   }
                   else if(usableSkills.contains(Skills.ROCK_THROW))
                   {
                       return Skills.ROCK_THROW;
                   }
                   else
                   {
                       return Skills.SHOOT_THE_MOON;
                   }
               }
                if(!usableSkills.contains(Skills.PAPER_CUT))
                {
                    if(usableSkills.contains(Skills.ROCK_THROW))
                    {
                        return Skills.ROCK_THROW;
                    }
                    else if(usableSkills.contains(Skills.SCISSORS_POKE))
                    {
                        return Skills.SCISSORS_POKE;
                    }
                    else
                    {
                        return Skills.SHOOT_THE_MOON;
                    }
                }
            }

            // there is a good case that the speed opponent doesnt use shoot the moon vs an int pet
            case SPEED:
            {

                if(ourHP >= 75)
                {
                    if(usableSkills.contains(Skills.ROCK_THROW))
                    {
                        return Skills.ROCK_THROW;
                    }
                    else if(usableSkills.contains(Skills.SHOOT_THE_MOON) && ourUsableSkills.contains(Skills.PAPER_CUT))
                    {
                        return Skills.SHOOT_THE_MOON;
                    }
                    else
                    {
                        int choice = random.nextInt(0,1);
                        if(choice == 1)
                        {
                            return Skills.SCISSORS_POKE;
                        }
                        else
                        {
                            return Skills.PAPER_CUT;
                        }
                    }
                }
                if(ourHP >= 25 && ourHP < 75)
                {
                    if(usableSkills.contains(Skills.SCISSORS_POKE))
                    {
                        return Skills.SCISSORS_POKE;
                    }
                    else if(usableSkills.contains(Skills.SHOOT_THE_MOON) && ourUsableSkills.contains(Skills.ROCK_THROW) )
                    {
                        return Skills.SHOOT_THE_MOON;
                    }
                    else{
                        int choice = random.nextInt(0,1);
                        if(choice == 1)
                        {
                            return Skills.ROCK_THROW;
                        }
                        else
                        {
                            return Skills.PAPER_CUT;
                        }
                    }
                }
                if(ourHP < 25)
                {
                    if(usableSkills.contains(Skills.PAPER_CUT))
                    {
                        return Skills.PAPER_CUT;
                    }
                    else if(usableSkills.contains(Skills.SHOOT_THE_MOON) && ourUsableSkills.contains(Skills.SCISSORS_POKE))
                    {
                        return Skills.SHOOT_THE_MOON;
                    }
                    else{
                        int choice = random.nextInt(0,1);
                        if(choice == 1)
                        {
                            return Skills.SCISSORS_POKE;
                        }
                        else
                        {
                            return Skills.ROCK_THROW;
                        }
                    }
                }

            }
            // we assume they wont use shoot the moon because bigger risk but punishing vs an INT pet which we are
            case INTELLIGENCE:
            {

            }
        }
        return null; //If no skill prediction is made, SHOULD NEVER OCCUR
    }

    //Resets this class
    public static void resetSubroutine()
    {
        opposingPetType = null;
        skillsUsed.clear();
    }
}
