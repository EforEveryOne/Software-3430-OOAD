package Battles;
import Pets.*;
import Players.*;


// Entity
// Store Fight [] fights
// Initialize them in a constructor.
// Track scores. playerOneScore playerTwoScore
// Decide who won each fight.
// Store winner and update scores after each fight.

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


    public void updateScore(Pet winner)
    {
        if (winner == player1.getPet()) {
            playerOneScore += 1;
        } else if (winner == player2.getPet()) {
            playerTwoScore += 1;
        } else if (winner == fights[0].getTiedBattleFlag()) //Case for tie
        {
            playerOneScore += 1;
            playerTwoScore += 1;
        } else {

            throw new RuntimeException("Could not determine winner's player.");
        }
    }
}
