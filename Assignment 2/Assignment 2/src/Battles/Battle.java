package Battles;
import Pets.*;
import Players.*;

public class Battle {
    public Fight[] fights;
    public int numberOfFights;
    public int playerOneScore;
    public int playerTwoScore;
    public Pet winner;


    private final Player player1;
    private final Player player2;

    public Battle(int numberOfFights, Player player1, Player player2)
    {
        this.fights = new Fight[numberOfFights];
        this.numberOfFights = numberOfFights;
        this.player1 = player1;
        this.player2 = player2;
        this.playerOneScore = 0;
        this.playerTwoScore = 0;
    }

    //Method to begin fights within battle
    public void startFights()
    {
        //Full Battle Logic
        for(int i = 0; i < numberOfFights; i++)
        {
            Fight currentFight = fights[i];
            currentFight.performFight();
            winner = currentFight.getWinner();




            // USE THIS
            // The idea is the player knows their pet, but pet shouldn't know their player. EBC
            // so we avoid pet calling for the player.
            if (winner == player1.getPet()) {
                playerOneScore += 1;
            } else if (winner == player2.getPet()) {
                playerTwoScore += 1;
            } else {
                throw new RuntimeException("Could not determine winner's player.");
            }

            //Need getter for the player of a pet
           // Player playerWinner = winner.getPlayer();


            //Need to be able to get Player number
//            if(playerWinner.getPlayerNumber() == 1)
//            {
//                playerOneScore += 1;
//            }
//            else if(playerWinner.getPlayerNumber() == 2)
//            {
//                playerTwoScore += 1;
//            }
//            else
//            {
//                //Throw Exception Code Here
//                throw new RuntimeException("Invalid Player Number");
//            }
        }

        //Output for end of Battle Logic
    }
}
