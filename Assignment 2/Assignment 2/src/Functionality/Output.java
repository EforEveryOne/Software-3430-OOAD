package Functionality;

// Boundary

import java.util.Map;

/**
 * Handles the ouput
 */
public enum Output {
    /**
     * Only one instance of this class
     */
    INSTANCE;

    // we need different things at different stages/steps of parts of the game so we can group organize around that.

    // ----- Round-Level Output Methods -----
    // Called at the start of each round
    // Prints round header and information about pet order (ordered by HP descending).

    /**
     * prints the start of the round
     * @param roundNumber number of the current round
     */
    public void printRoundStart(int roundNumber)
    {
        print("\n--- Round " + roundNumber + " ---");
        // how to handle internal list?
    }

    // format stuff

    /**
     * prints the fight header
     * @param fightNumber number of the current fight
     */
    public void printFightHeader(int fightNumber)
    {
        print("Fight:" + fightNumber);
    }

    /**
     * prints the start of a pet's turn
     * @param petName name of pet
     */
    public void printTurnStart(String petName)
    {
        print("\n" + petName + "'s turn begins.");
    }

    /**
     * prints the available skills of the selected pet and the cooldowns
     * @param petName name of the current pet
     * @param skillNames names of the skills of the current pet
     * @param cooldowns cooldowns of each skill
     */
    public void printAvailableSkills(String petName, String[] skillNames, int[] cooldowns) {
        print(petName + "'s available skills:");

        for (int i = 0; i < skillNames.length; i++) {
            String status;

            if (cooldowns[i] == 0) {
                status = "Ready";
            } else {
                status = "Recharge: " + cooldowns[i] + " round(s)";
            }

            print((i + 1) + " - " + skillNames[i] + " [" + status + "]" );
        }
        System.out.println();
    }




    /**
     * prints if a pet skips a turn when they select a skill that was on cooldown
     * @param petName name of current pet
     */
    public void printTurnSkipped(String petName)
    {
        print(petName + " skipped their turn (skill on cooldown).");
    }

    /**
     * prints when player chooses a skill that doesn't exist
     */
    public void printInvalidSkillChoice()
    {
        print("Invalid skill choice. Please choose 1, 2, or 3.");
    }

    /**
     * print when player tries to pick a skill on cooldown
     * @param skillName skill being picked
     * @param cooldown cooldown of skill
     */
    public void printSkillOnCooldown(String skillName, int cooldown) {
        print("That skill (" + skillName + ") is on cooldown for " + cooldown + " more round(s). Please choose a different skill.");
    }


    /**
     * prints the winner of the fight
     * @param winnerName name of the winner
     */
    public void printWinner(String winnerName)
    {
        print("Winner: " + winnerName);
    }



    // ----- Combat Related Output -----

    /**
     * prints the result of a skill being used
     * @param attackerName name of the pet using the skill
     * @param skillName name of the skill being used
     * @param randomDamage randomDamage being dealt
     * @param conditionalDamage conditional damage being built
     * @param totalDamage total damage being dealt
     */
    public void printSkillResult(String attackerName, String skillName, double randomDamage, double conditionalDamage, double totalDamage) {
        print(attackerName + " used " + skillName + "!");
        print("  Random Damage: " + randomDamage);
        print("  Conditional Bonus: " + conditionalDamage);
        print("  Total Damage: " + totalDamage);
    }

    public void printPredictionResult(String predictedSkillName, String actualSkillName, boolean isCorrect) {
        print("  Predicted Opponent’s Move: " + predictedSkillName);
        print("  Actual Opponent’s Move:    " + actualSkillName);

        if (isCorrect) {
            print("  Prediction correct! Bonus applied.");
        } else {
            print("  Prediction incorrect. No bonus.");
        }
    }



    /**
     * prints status of pet
     * @param petName name of pet
     * @param hp hp of pet
     * @param cooldowns current amount of cooldowns
     */
    public void printPetStatus(String petName, double hp, int cooldowns)
    {
        print(petName + " | HP: " + hp + " | Cooldowns: " + cooldowns);
    }


    /**
     * prints pet hp
     * @param petName name of pet
     * @param hp hp of pet
     */
    public void printPetHP(String petName, double hp) {
        print(petName + " | HP: " + hp);
    }


    /**
     * prints summary of battle
     * @param player1Name name of player 1
     * @param wins1 player 1 score
     * @param player2Name player 2 name
     * @param wins2 score of player 2
     * @param overallWinner winner of the fight
     */
//    public void printBattleSummary(String player1Name, int wins1, String player2Name, int wins2, String overallWinner)
//    {
//        print("\n=== Battle Summary ===");
//        print(player1Name + ": " + wins1 + " wins");
//        print(player2Name + ": " + wins2 + " wins");
//        print("Overall Winner: " + overallWinner);
//    }

    public void printBattleSummary(Map<String, Integer> nameToScore) {
        print("\n=== Battle Summary ===");
        for (Map.Entry<String, Integer> entry : nameToScore.entrySet()) {
            print(entry.getKey() + ": " + entry.getValue() + " wins");
        }
    }






    // ----- Utility Output Methods -----

    /**
     * prints names of pets
     * @param petNames names of pets
     */
    public void printInternalPetList(String[] petNames)
    {
        // TODO: Print pets in internal list order
    }

    /**
     * prints pets ordered by hp
     * @param petNames names of pets
     * @param hps hps of pets
     */
    public void printPetsOrderedByHP(String[] petNames, double[] hps)
    {
        // TODO: Print pets ordered by HP
    }

    // probably useful

    /**
     * prints and error message
     * @param message message being printed
     */
    public void printError(String message)
    {
        System.err.println("Error: " + message);
    }

    /**
     * prints a message
     * @param message message being printed
     */
    public void print(String message)
    {
        System.out.println(message);
    }



}
