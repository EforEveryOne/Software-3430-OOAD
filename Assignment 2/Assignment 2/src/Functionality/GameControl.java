package Functionality;


import Players.Player;
import Pets.Types.PetTypes;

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

        // TODO: Initialize Battle and begin fights using player1 and player2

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


}
