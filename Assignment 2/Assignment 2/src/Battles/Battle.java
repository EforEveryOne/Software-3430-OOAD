package Battles;
import Pets.*;
import Players.*;


// Entity
// owns an array of Fight(s), tracks number of fights and scores, determines overall battle winner.
// should NOT output, that should be moved to control.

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

        for (int i = 0; i < numberOfFights; i++)
        {
            fights[i] = new Fight(player1.getPet(), player2.getPet());
        }

    }

// trying to handle the output logic issue
    public Fight[] getFights() {
        return fights;
    }

    public int getPlayerOneScore() {
        return playerOneScore;
    }

    public int getPlayerTwoScore() {
        return playerTwoScore;
    }

    public Player getPlayer1() {
        return player1;
    }

    public Player getPlayer2() {
        return player2;
    }





    //Method to begin fights within battle
    public void startFights() {
        //Full Battle Logic


        for (int i = 0; i < numberOfFights; i++) {
            //Output.INSTANCE.printFightHeader(i);
            Fight currentFight = fights[i];
            currentFight.performFight();
            Pet winner = currentFight.getWinner();

            // USE THIS
            // The idea is the player knows their pet, but pet shouldn't know their player. EBC
            // so we avoid pet calling for the player.
            if (winner == player1.getPet()) {
                playerOneScore += 1;
            } else if (winner == player2.getPet()) {
                playerTwoScore += 1;
            } else if (winner == currentFight.getTiedBattleFlag()) //Case for tie
            {
                playerOneScore += 1;
                playerTwoScore += 1;
            } else {

                throw new RuntimeException("Could not determine winner's player.");
            }
        }







        // should be handled in game control. NOT output in battle
        //Output for end of Battle Logic
//        String winner;
//
//        if (playerOneScore > playerTwoScore) {
//            winner = player1.getPlayerName();
//        } else if (playerOneScore < playerTwoScore) {
//            winner = player2.getPlayerName();
//        } else {
//            winner = "Tied Batttle";
//        }
//        Output.INSTANCE.printBattleSummary(player1.getPlayerName(), playerOneScore, player2.getPlayerName(), playerTwoScore, winner);
    }
}
