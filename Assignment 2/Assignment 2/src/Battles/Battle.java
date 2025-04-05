package Battles;

import java.util.ArrayList;
import java.util.List;
import Pets.*;
import Players.*;


// Right now battle tracks player objects which each have one pet, and it uses those to create a Fight[] fights array.
// but it doesnt have a stored internal list of pets or playables.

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

    // Internal pet list (Playables)
    // i think we need this for scalability
    // and not use pet1, pet2 later on
    private final List<Playable> allPlayables;
    // This way I think we can do it like our prof said by having a list, but from here we could make a new one
    // and order by whatever we want, such as sort by current HP


    public Battle(int numberOfFights, Player player1, Player player2)
    {
        this.fights = new Fight[numberOfFights];
        this.numberOfFights = numberOfFights;
        this.player1 = player1;
        this.player2 = player2;
        this.playerOneScore = 0;
        this.playerTwoScore = 0;

        // add internal list of pets (Playables)
        this.allPlayables = new ArrayList<>();
        this.allPlayables.add(player1.getPet());
        this.allPlayables.add(player2.getPet());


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

    public List<Playable> getAllPlayables() {
        return allPlayables;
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
