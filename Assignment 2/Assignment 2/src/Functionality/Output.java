package Functionality;

// Boundary


public enum Output {
    INSTANCE;

    // we need different things at different stages/steps of parts of the game so we can group organize around that.

    // ----- Round-Level Output Methods -----
    // Called at the start of each round
    // Prints round header and information about pet order (ordered by HP descending).
    public void printRoundStart(int roundNumber)
    {
        print("\n--- Round " + roundNumber + " ---");
        // how to handle internal list?
    }

    // format stuff
    public void printFightHeader(int fightNumber)
    {
        print("Fight:" + fightNumber);
    }


    public void printTurnStart(String petName)
    {
        print("\n" + petName + "'s turn begins.");
    }







    // not sure what data types exactly.
//    public void printAvailableSkills(String petName, String skills, int cooldowns)
//    {
//        // TODO: Show skill list, highlighting available/unavailable ones
//
//        print("Choose a skill:\n1 - Rock Throw\n2 - Scissors Poke\n3 - Paper Cut");
//    }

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



















    public void printTurnSkipped(String petName)
    {
        print(petName + " skipped their turn (skill on cooldown).");
    }


    public void printInvalidSkillChoice()
    {
        print("Invalid skill choice. Please choose 1, 2, or 3.");
    }

    public void printSkillOnCooldown(String skillName, int cooldown) {
        print("That skill (" + skillName + ") is on cooldown for " + cooldown + " more round(s). Please choose a different skill.");
    }



    public void printWinner(String winnerName)
    {
        print("Winner: " + winnerName);
    }



    // ----- Combat Related Output -----
    public void printSkillResult(String attackerName, String skillName, double randomDamage, double conditionalDamage, double totalDamage) {
        print(attackerName + " used " + skillName + "!");
        print("  Random Damage: " + randomDamage);
        print("  Conditional Bonus: " + conditionalDamage);
        print("  Total Damage: " + totalDamage);
    }



    public void printPetStatus(String petName, double hp, int cooldowns)
    {
        print(petName + " | HP: " + hp + " | Cooldowns: " + cooldowns);
    }



    // just hp
    public void printPetHP(String petName, double hp) {
        print(petName + " | HP: " + hp);
    }



    public void printBattleSummary(String player1Name, int wins1, String player2Name, int wins2, String overallWinner)
    {
        print("\n=== Battle Summary ===");
        print(player1Name + ": " + wins1 + " wins");
        print(player2Name + ": " + wins2 + " wins");
        print("Overall Winner: " + overallWinner);
    }




    // ----- Utility Output Methods -----

    public void printInternalPetList(String[] petNames)
    {
        // TODO: Print pets in internal list order
    }
    public void printPetsOrderedByHP(String[] petNames, double[] hps)
    {
        // TODO: Print pets ordered by HP
    }

    // probably useful
    public void printError(String message)
    {
        System.err.println("Error: " + message);
    }

    public void print(String message)
    {
        System.out.println(message);
    }



}
