package Functionality;
import Battles.Battle;
import Battles.Fight;
import Pets.Pet;
import Pets.Playable;
import Pets.Skills.Skills;
import Pets.Types.IntelligencePet;
import Pets.Types.PetTypes;
import Pets.Types.SpeedPet;
import Players.Player;
import Players.Types.PlayerTypes;
import java.util.List;


// Control
public class GameControl {
    public GameControl()
    {
        // Constructor
    }


    // Input collection to start the game
    public void setupGame()
    {
        Output.INSTANCE.print("Inside GameControl -- testing");
        Output.INSTANCE.print("Battle Pets initializing . . .");

        int numberOfFights = Input.INSTANCE.getNumberOfFights();

        // number of players?

        int seed = Input.INSTANCE.getRandomSeed();
        // TODO: Store seed using a Random utility class
        Output.INSTANCE.print("Seed set to: " + seed);
        Output.INSTANCE.print("Number of fights: " + numberOfFights);


        // Setup player 1
        Player player1 = setupPlayer(1);

        // Setup player 2
        Player player2 = setupPlayer(2);



        // Initialize Battle and begin fights using player1 and player2
        Battle battle = new Battle(numberOfFights, player1, player2);
        //battle.startFights();
        // TODO: Will need to update this with the flow from the hardcode test values

    }

    private Player setupPlayer(int playerNumber)
    {
        Output.INSTANCE.print("Setting up Player " + playerNumber);


        String playerName = Input.INSTANCE.getPlayerName();
        String petName = Input.INSTANCE.getPetName();
        int petTypeIndex = Input.INSTANCE.getPetType();
        double startingHP = Input.INSTANCE.getStartingHP();

        PetTypes petType = PetTypes.values()[petTypeIndex - 1];


        // TODO: Create Player using PlayerFactory

        // TODO: Create Pet using PetFactory

        // need the player and pet factory
        return null;
    }






    //Method to take in a move and calculate the damage for it, immediately passes this value to damage class
    public static double calculateConditionalDamage(Pet User, Pet Target, Skills chosenSkill, Skills targetSkillChoice, double randomDamage)
    {
        double conditionalDamage = 0;
        switch(chosenSkill) {
            case ROCK_THROW:
                switch (User.getPetType()) {
                    case POWER: {
                        if(targetSkillChoice == Skills.SCISSORS_POKE)
                        {
                            conditionalDamage = randomDamage * 5;
                        }
                    }
                    case SPEED: {
                        if(Target.calculateHpPercent() >= 75 && chosenSkill != targetSkillChoice)
                        {
                            conditionalDamage = 12.5;
                        }
                    }
                    case INTELLIGENCE: {

                    }
                }
            case PAPER_CUT:
                switch (User.getPetType()) {
                    case POWER: {
                        if(targetSkillChoice == Skills.PAPER_CUT)
                        {
                            conditionalDamage = randomDamage * 5;
                        }
                    }
                    case SPEED: {
                        if(Target.calculateHpPercent() >= 25 && Target.calculateHpPercent() <= 75 && chosenSkill != targetSkillChoice)
                        {
                            conditionalDamage = 12.5;
                        }
                    }
                    case INTELLIGENCE: {

                    }
                }
            case SCISSORS_POKE:
                switch (User.getPetType()) {
                    case POWER: {
                        if(targetSkillChoice == Skills.ROCK_THROW)
                        {
                            conditionalDamage = randomDamage * 5;
                        }
                    }
                    case SPEED: {
                        if(Target.calculateHpPercent() <= 25 && chosenSkill != targetSkillChoice)
                        {
                            conditionalDamage = 12.5;
                        }
                    }
                    case INTELLIGENCE: {

                    }
                }
        }

        //Returns total damage dealt by move
        return conditionalDamage;
    }

    public void showSkillOptions(Playable pet) {
        String petName = pet.getPetName();
        Skills[] skills = Skills.values();
        String[] skillNames = new String[skills.length];
        int[] cooldowns = new int[skills.length];

        for (int i = 0; i < skills.length; i++) {
            skillNames[i] = formatSkillName(skills[i]);
            cooldowns[i] = pet.getSkillRechargeTime(skills[i]);
        }

        Output.INSTANCE.printAvailableSkills(petName, skillNames, cooldowns);
    }

    public void printRoundStartDetails(int round, List<Playable> sortedPets) {
        Output.INSTANCE.printRoundStart(round);

        for (Playable pet : sortedPets) {
            Output.INSTANCE.printPetHP(pet.getPetName(), pet.getCurrentHp());
            showSkillOptions(pet);
        }
    }


    private String formatSkillName(Skills skill) {
        return switch (skill) {
            case ROCK_THROW -> "Rock Throw";
            case PAPER_CUT -> "Paper Cut";
            case SCISSORS_POKE -> "Scissors Poke";
        };
    }


    // Scalable
    public void preparePetForTurn(Playable pet) {
        Skills[] allSkills = Skills.values();

        while (true) {
            int choice = Input.INSTANCE.getSkillChoice(pet.getPetName());
            Skills selected = allSkills[choice - 1];
            int cooldown = pet.getSkillRechargeTime(selected);

            if (cooldown == 0) {
                ((Pet) pet).setNextSkillChoice(selected); // Control still manages input
                break;
            } else {
                String skillName = formatSkillName(selected);
                Output.INSTANCE.printSkillOnCooldown(skillName, cooldown);
            }
        }
    }


    private String determineWinner(String p1, int score1, String p2, int score2) {
        if (score1 > score2) return p1;
        else if (score2 > score1) return p2;
        else return "Tied Battle";
    }



    // TODO: make sure game works then go back to manual input!
    // for testing
    public void setupGameWithHardcodedValues()
    {
        Output.INSTANCE.print("Battle Pets initializing with hardcoded values...");

        int numberOfFights = 1;
        int seed = 434139;
        RandomClass.INSTANCE.setSeed(seed);

        Output.INSTANCE.print("Using seed: " + seed);
        Output.INSTANCE.print("Number of fights: " + numberOfFights);

        // Player 1 with INTELLIGENCE pet
        Player player1 = new Player("player1", PlayerTypes.HUMAN);
        Pet pet1 = new IntelligencePet("pet_01", 1, 50, "player1");
        player1.setPet(pet1);

        // Player 2 with SPEED pet
        Player player2 = new Player("player2", PlayerTypes.HUMAN);
        Pet pet2 = new SpeedPet("pet_02", 2, 50, "player2");
        player2.setPet(pet2);

        Battle battle = new Battle(numberOfFights, player1, player2);



        // Loop through fights so GameControl can handle input
        for (int i = 0; i < numberOfFights; i++) {
            Output.INSTANCE.printFightHeader(i);

            Fight fight = battle.getFights()[i];


            int round = 1;
            while (!fight.isFightWon()) {

                // round stuff
                printRoundStartDetails(round, battle.getPlayablesSortedByHP());

                // turn stuff
                for (Playable pet : battle.getAllPlayables()) {
                    Output.INSTANCE.printTurnStart(pet.getPetName());
                    showSkillOptions((Pet) pet);
                    preparePetForTurn((Pet) pet);
                }

                // updates damage, winner flags, etc.
                fight.playRound(round);

                for (Playable pet : battle.getAllPlayables()) {
                    Output.INSTANCE.printSkillResult(
                            pet.getPetName(),
                            fight.getPetSkillUsed(pet).toString(),
                            fight.getPetRandomDamage(pet),
                            fight.getPetConditionalDamage(pet),
                            fight.getPetTotalDamageDealt(pet)
                    );
                }
                round++;
            }

            Pet winner = fight.getWinner();

            battle.updateScore(winner);
        }


        // handling output
        String player1Name = player1.getPlayerName();
        String player2Name = player2.getPlayerName();
        int score1 = battle.getPlayerOneScore();
        int score2 = battle.getPlayerTwoScore();

        String overallWinner = determineWinner(player1Name, score1, player2Name, score2);
        Output.INSTANCE.printBattleSummary(player1Name, score1, player2Name, score2, overallWinner);

        if (Input.INSTANCE.playAgain()) {
            setupGameWithHardcodedValues();
        } else {
            Output.INSTANCE.print("Thanks for playing!");
        }

    }
}
