package Functionality;

import java.util.Map;

/**
 * Handles the output
 */
public enum Output {
    /**
     * Only one instance of this class
     */
    INSTANCE;

    /**
     * prints the fight header
     * @param fightNumber number of the current fight
     */
    public void printFightHeader(int fightNumber)
    {
        print("=== Fight Mode === ");
        print("Fight: " + fightNumber);
    }

    public void printExhibitionHeader()
    {
        print("=== Exhibition Mode === ");
//        print("Fight: " + fightNumber);
    }

    // if you want specific language for season
    public void printSeasonHeader(int fightNumber) {
        print("=== Season Mode (Round Robin) === ");
        print("Match: " + fightNumber);
    }

    /**
     * prints the start of the round
     * @param roundNumber number of the current round
     */
    public void printRoundStart(int roundNumber)
    {
        print("\n--- Round " + roundNumber + " --- ");
    }

    // Specific for Season, round robin style of duels.
    public void printSeasonFightIntro(int fightNumber, String pet1, String pet2) {
        print("\n--- Match " + (fightNumber) + " --- ");
        print(pet1 + " vs " + pet2);
    }

    /**
     * prints the winner of the fight
     * @param winnerName name of the winner
     */
    public void printWinner(String winnerName)
    {
        print("Winner: " + winnerName + "! ");
    }



    // This should be used and called in gamecontrol as required in the runseasonmode()
    // for the game and not be inside the Season object.
    public void printByeMessage(String petName) {
        print(petName + " has a BYE this round. ");
    }

    // After a match (between two pets that duel), but before moving onto the next match, print the scores.
    public void printSeasonScoreboard(Map<String, Integer> scoreboard) {
        print("\n=== Current Season Scores === ");
        for(Map.Entry<String, Integer> entry : scoreboard.entrySet()) {
            if(!entry.getKey().equals("BYE")) {
                print(entry.getKey() + ": " + entry.getValue() + " wins ");
            }
        }

    }

    // This should be the final summary.
    public void printSeasonSummary(Map<String, Integer> nameToWins) {
        print("\n=== Final Season Standings === ");
        for (Map.Entry<String, Integer> entry : nameToWins.entrySet()) {
            if (!entry.getKey().equals("BYE")) {
                print(entry.getKey() + ": " + entry.getValue() + " match wins ");

            }
        }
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
     * print when player tries to pick a skill on cooldown
     * @param skillName skill being picked
     * @param cooldown cooldown of skill
     */
    public void printSkillOnCooldown(String skillName, int cooldown) {
        print("That skill (" + skillName + ") is on cooldown for " + cooldown + " more round(s). Please choose a different skill.");
    }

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
     * prints pet hp
     * @param petName name of pet
     * @param hp hp of pet
     */
    public void printPetHP(String petName, double hp) {
        print(petName + " | HP: " + hp);
    }


    public void printBattleSummary(Map<String, Integer> nameToScore) {
        print("\n=== Battle Summary ===");
        for (Map.Entry<String, Integer> entry : nameToScore.entrySet()) {
            print(entry.getKey() + ": " + entry.getValue() + " wins");
        }
    }






    // ----- Utility Output Methods -----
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



}