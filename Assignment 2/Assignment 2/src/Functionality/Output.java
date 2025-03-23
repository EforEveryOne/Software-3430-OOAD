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
        // TODO: Print round start header and any required context
    }

    // format stuff
    public void printFightHeader(int fightNumber)
    {
        print("Fight:" + fightNumber);
    }


    public void printTurnStart(String petName)
    {
        // TODO: Print message indicating pet's turn
    }


    // not sure what data types exactly.
    public void printAvailableSkills(String petName, String skills, int cooldowns)
    {
        // TODO: Show skill list, highlighting available/unavailable ones

        print("Choose a skill:\n1 - Rock Throw\n2 - Scissors Poke\n3 - Paper Cut");
    }




    public void printTurnSkipped(String petName)
    {
        // TODO: Indicate that the turn was skipped due to cooldown
    }


    public void printInvalidSkillChoice()
    {
        // TODO: Prompt user to enter a valid skill choice again
    }


    public void printWinner(String winnerName)
    {
        print("Winner: " + winnerName);
    }







    // ----- Combat-Related Output -----

    public void printSkillResult(String attackerName, String skillName, double baseDamage, double conditionalDamage, double totalDamage)
    {
        // TODO: Summarize skill usage and total damage
    }

    public void printPetStatus(String petName, double hp, int cooldowns)
    {
        // TODO: Print pet HP and skill cooldowns
    }


    public void printBattleSummary(String player1Name, int wins1, String player2Name, int wins2, String overallWinner)
    {
        // TODO: Display overall battle results
    }

    public void promptPlayAgain()
    {
        // TODO: Ask user if they want to start a new battle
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
