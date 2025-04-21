package Battles;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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

// keep list of playables

/**
 * Handles Battles
 */
public class Battle {
    /**
     * Fight Array
     */
    public Fight[] fights;
    /**
     * Number of fights in the battle
     */
    public int numberOfFights;
    /**
     * score of player 1
     */
    public int playerOneScore;
    /**
     * score of player 2
     */
    public int playerTwoScore;
    /**
     * Winner of the battle
     */
    public Pet winner;



//    private final Player player1;
//    private final Player player2;
    private final List<Player> players;

    // Internal pet list (Playables)
    // ideally so GameControl can interact with any playable pet without needing to know type
    // to be clear this is a list of objects that implement our Playable.java interface (pets implement it)
    private final List<Playable> allPlayables;

    // scalable scores can be done like this unless, we want to store them on the player or pet class?
    // but really they should belong in Battle I think, since it's not really an attribute of a pet or player
    // like a player/pet should never leave a battle and still have a score, even if 0
    private final Map<Player, Integer> playerScores = new HashMap<>();
    // mapping player to a score

//    /**
//     * Battle Constructor
//     * @param numberOfFights number of fights in the battle
//     * @param player1 player 1
//     * @param player2 player 2
//     */
//    public Battle(int numberOfFights, Player player1, Player player2)
    public Battle(int numberOfFights, List<Player> players) {
        this.numberOfFights = numberOfFights;
        this.players = players;
        this.fights = new Fight[numberOfFights];
//        this.player1 = player1;
//        this.player2 = player2;

        // initialize playables from players
        // add internal list of pets (Playables)
        this.allPlayables = new ArrayList<Playable>();
        for (Player player : players) {
            // put the player pets into the Playables list.
            // this is what I think Fight should use, but it is stored here.
            allPlayables.add(player.getPet());
            // players start with 0 score
            playerScores.put(player, 0);
        }


//        this.allPlayables.add(player1.getPet());
//        this.allPlayables.add(player2.getPet());
//        this.playerOneScore = 0;
//        this.playerTwoScore = 0;


        for (int i = 0; i < numberOfFights; i++)
        {
            // Pass list of playables to each fight
            // the playables instead of array of pets decouples fight from the pets
            // i know it might seem weird but think of scalability.
            // if another team wanted to bring their pets to our game it wouldn't work, but it might if it's just playables.
            // because playables, pets that implement the interface, promise certain behaviors that Fight should utilize

            // if we use an ArrayList<Pet> it becomes hardcoded to the current pet system, not scalable.
            // gamecontrol would break with an ArrayList<pet> due to pet types.
            // Fight should only care about if something is a Playable (which is something that promised to implement the behavior required for a fight).
            fights[i] = new Fight((allPlayables));
//            fights[i] = new Fight(player1.getPet(), player2.getPet());
        }

    }

    /**
     * gets fights array
     * @return fights array
     */
    public Fight[] getFights() {
        return fights;
    }

//    /**
//     * gets score of player 1
//     * @return score of player 1
//     */
//    public int getPlayerOneScore() {
//        return playerOneScore;
//    }
//
//    /**
//     * gets score of player 2
//     * @return score of player 2
//     */
//    public int getPlayerTwoScore() {
//        return playerTwoScore;
//    }

//    /**
//     * gets player 1
//     * @return player 1
//     */
//    public Player getPlayer1() {
//        return player1;
//    }
//
//    /**
//     * gets player 2
//     * @return player 2
//     */
//    public Player getPlayer2() {
//        return player2;
//    }

    // list of players.
    // technically if we wanted we could get list of players then just call their pets or just use the playables which is a list of their pets anyway.
    // but fight doesnt care about who owns what.
    public List<Player> getPlayers()
    {
        return players;
    }

    // get scores
    public Map<Player, Integer> getScores() {
        return playerScores;
    }



    /**
     * gets the list of active playables
     * @return list of active playables
     */
    public List<Playable> getAllPlayables() {
        return allPlayables;
    }


    // i really do think gamecontrol should be able to do stuff like this from what is stored in battle, and fight should just do the logic w/o storing things.
    /**
     * gets the list of playables but sorted by hp value
     * @return list of playables but sorted by hp value
     */
    public List<Playable> getPlayablesSortedByHP() {
        List<Playable> sorted = new ArrayList<>(allPlayables);
        sorted.sort((p1, p2) -> Double.compare(p2.getCurrentHp(), p1.getCurrentHp()));
        return sorted;
    }


//    /**
//     * updates the score of the winning pet
//     * @param winner winning pet
//     */
//    public void updateScore(Pet winner)
//    {
//        if (winner == player1.getPet()) {
//            playerOneScore += 1;
//        } else if (winner == player2.getPet()) {
//            playerTwoScore += 1;
//        } else if (winner == fights[0].getTiedBattleFlag()) //Case for tie
//        {
//            playerOneScore += 1;
//            playerTwoScore += 1;
//        } else {
//
//            throw new RuntimeException("Could not determine winner's player.");
//        }
//    }

    // pass winner as an arg
    // so Fight find a winner, and then we give the winning player matched to the winning pet, a point
    public void updateScore(Pet winnerPet) {
        if (winnerPet.getPetName().equals("tieFlag")) {

            // tied fight. find pets with max hp who were awake at start of last round
            double maxHp = -Double.MAX_VALUE;
            List<Playable> topPets = new ArrayList<>();

            for (Playable pet : allPlayables) {
                // must be awake to count
                if (!pet.isAwake()) continue;
                double hp = pet.getCurrentHp();

                if (hp > maxHp) {
                    topPets.clear();
                    topPets.add(pet);
                    maxHp = hp;
                } else if (hp == maxHp) {
                    topPets.add(pet);
                }
            }

            // each tied pet's player gets 1 point
            for (Playable pet : topPets) {
                for (Player player : players) {
                    if (player.getPet().equals(pet)) {
                        playerScores.put(player, playerScores.get(player) + 1);
                    }
                }
            }

        } else {
            // normal win. find the owner and increment score
            for (Player player : players) {
                if (player.getPet().equals(winnerPet)) {
                    playerScores.put(player, playerScores.get(player) + 1);
                }
            }
        }
    }


    // get player scores
    public Map<Player, Integer> getPlayerScores() {
        return playerScores;
    }
}
