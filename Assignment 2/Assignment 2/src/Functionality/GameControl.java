package Functionality;
import Battles.Battle;
import Pets.Pet;
import Pets.Skills.Skills;
import Pets.Types.PetTypes;
import Players.Player;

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
    public static double calculateMoveDamage(Pet User, Skills skill)
    {
        double conditionalDamage = 0;
        switch(skill) {
            case ROCK_THROW:
                switch (User.getPetType()) {
                    case POWER: {

                    }
                    case SPEED: {

                    }
                    case INTELLIGENCE: {

                    }
                }
            case PAPER_CUT:
                switch (User.getPetType()) {
                    case POWER: {

                    }
                    case SPEED: {

                    }
                    case INTELLIGENCE: {

                    }
                }
            case SCISSORS_POKE:
                switch (User.getPetType()) {
                    case POWER: {

                    }
                    case SPEED: {

                    }
                    case INTELLIGENCE: {

                    }
                }
        }

        Damage.INSTANCE.setRandomDamage(RandomClass.INSTANCE.generateRandomDamage());
        Damage.INSTANCE.setConditionalDamage(conditionalDamage);

        //Returns total damage dealt by move
        return Damage.INSTANCE.calculateTotalDamage();
    }
}
