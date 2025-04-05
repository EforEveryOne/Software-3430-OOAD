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

// Control



// so... actually control should use playable
// like playable.chooseSkill() without know the concrete class.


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



    // Ask user for skill choices and assign them to pets before the round
    // i think this isnt right with SRS and needs different output
    public void preparePetsForRound(Pet pet1, Pet pet2) {
        int skillChoice1 = Input.INSTANCE.getSkillChoice(pet1.getPetName());
        pet1.setNextSkillChoice(Skills.values()[skillChoice1 - 1]);

        int skillChoice2 = Input.INSTANCE.getSkillChoice(pet2.getPetName());
        pet2.setNextSkillChoice(Skills.values()[skillChoice2 - 1]);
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

//            preparePetsForRound(player1.getPet(), player2.getPet());

            Fight fight = battle.getFights()[i];


            int round = 1;
            while (!fight.isFightWon()) {
                Output.INSTANCE.printRoundStart(round);

                preparePetsForRound(player1.getPet(), player2.getPet());

                Output.INSTANCE.printTurnStart(player1.getPet().getPetName());


                Output.INSTANCE.printTurnStart(player2.getPet().getPetName());

                fight.playRound(round); // updates damage, winner flags, etc.

                // does output order matter? what about other damage types? what about "internal pet list"?
                // Output damage results after fight finishes logic
                Output.INSTANCE.printSkillResult(
                        player1.getPet().getPetName(),
                        fight.getPet1SkillUsed().toString(),
                        fight.getPet1RandomDamage(),
                        fight.getPet1ConditionalDamage(),
                        fight.getPet1DamageDealt()
                );

                Output.INSTANCE.printSkillResult(
                        player2.getPet().getPetName(),
                        fight.getPet2SkillUsed().toString(),
                        fight.getPet2RandomDamage(),
                        fight.getPet2ConditionalDamage(),
                        fight.getPet2DamageDealt()
                );

                // FOR LATER
                // something like this for the internal pet list for scalability, will need to make methods in Fight
//                for (Playable pet : battle.getAllPlayables()) {
//                    Output.INSTANCE.printSkillResult(
//                            pet.getPetName(),
//                            fight.getPetSkillUsed(pet),
//                            fight.getPetRandomDamage(pet),
//                            fight.getPetConditionalDamage(pet),
//                            fight.getPetTotalDamageDealt(pet)
//                    );
//                }











                round++;
            }



//            // Output round start
//            Output.INSTANCE.printRoundStart(i + 1);
//
//            // Output turn start
//            Output.INSTANCE.printTurnStart(player1.getPet().getPetName());
//            Output.INSTANCE.printTurnStart(player2.getPet().getPetName());
//
//            fight.performFight();
//
//            // does output order matter? what about other damage types? what about "internal pet list"?
//            // Output damage results after fight finishes logic
//            Output.INSTANCE.printSkillResult(
//                    player1.getPet().getPetName(),
//                    fight.getPet1SkillUsed().toString(),
//                    fight.getPet1RandomDamage(),
//                    fight.getPet1ConditionalDamage(),
//                    fight.getPet1DamageDealt()
//            );
//
//            Output.INSTANCE.printSkillResult(
//                    player2.getPet().getPetName(),
//                    fight.getPet2SkillUsed().toString(),
//                    fight.getPet2RandomDamage(),
//                    fight.getPet2ConditionalDamage(),
//                    fight.getPet2DamageDealt()
//            );



            Pet winner = fight.getWinner();

            battle.updateScore(winner);
        }

        // handling output
        String player1Name = player1.getPlayerName();
        String player2Name = player2.getPlayerName();
        int score1 = battle.getPlayerOneScore();
        int score2 = battle.getPlayerTwoScore();

        String overallWinner;
        if (score1 > score2)
        {
            overallWinner = player1Name;
        }
        else if (score2 > score1)
        {
            overallWinner = player2Name;
        }
        else
        {
            overallWinner = "Tied Battle";
        }

        // this is the play again logic
        // add w/e else is needed
        Output.INSTANCE.printBattleSummary(player1Name, score1, player2Name, score2, overallWinner);

        if (Input.INSTANCE.playAgain()) {
            setupGameWithHardcodedValues();
        } else {
            Output.INSTANCE.print("Thanks for playing!");
        }

    }
}
