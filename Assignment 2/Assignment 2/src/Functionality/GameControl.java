package Functionality;
import Battles.Battle;
import Pets.Pet;
import Pets.Skills.Skills;
import Pets.Types.IntelligencePet;
import Pets.Types.PetTypes;
import Pets.Types.SpeedPet;
import Players.Player;
import Players.Types.PlayerTypes;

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
        battle.startFights();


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
        battle.startFights();

    }
}
