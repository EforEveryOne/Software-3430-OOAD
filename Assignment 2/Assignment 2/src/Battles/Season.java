package Battles;

import java.util.*;

import Functionality.Output;
import Pets.Playable;
import Players.Player;

public class Season implements Iterable<Fight> {
    public final List<Player> players; //List of pets in the Season
    public final Map<Playable, Integer> petScore;  //Map to map score values to pets
    public ArrayList<Fight> fights; //Fights for the season

    /**
     * Constructor for a Season Object
     * @param players
     */
    public Season(List<Player> players) {
        this.players = new ArrayList<>();
        this.players.addAll(players);
        this.fights = new ArrayList<>();
        this.petScore = new HashMap<>();

        for(Player player : this.players) {
            petScore.put(player.getPet(), 0);
        }
    }

    /**
     * Method to create an ArrayList of Fight objects using the Iterator design pattern that
     * compose the round robin tournament for season mode
     * @param players
     * @return an ArrayList<Fight> that contains a series of fights in which each pet from
     * each player in the players List fights each other pet from each other player exactly
     * once, utilizing BYES when needed for an odd amount of players within a tournament
     */
    public ArrayList<Fight> formRoundRobin(List<Player> players) {
        ArrayList<Fight> fightOrder = new ArrayList<>();
        Iterator<Fight> iterator = iterator();

        int n = players.size();
        if (n % 2 != 0) {
            n++; //Adds a round for in case a BYE is needed, which does not exist in the initial players list for the season
        }

        int matchesPerRound = n / 2; //Players/2 = Total Matches in a round(Each player has a match)
        int totalRounds = n - 1; //Total rounds needed in a round robin tournament equals the players minus one when accounting for BYE rounds


        Output.INSTANCE.print("\nRound Robin Schedule:");
        int roundCounter = 1;

        while (roundCounter <= totalRounds && iterator.hasNext()) {
            Output.INSTANCE.print("\nRound " + roundCounter + ":");

            for (int i = 0; i < matchesPerRound && iterator.hasNext(); i++) {
                Fight fight = iterator.next();

                String name1 = fight.getPlayables().get(0).getPetName();
                String name2 = fight.getPlayables().get(1).getPetName();

                if (Objects.equals(name1, "BYE")) {
                    Output.INSTANCE.print(name2 + " has a BYE");
                }
                else if (Objects.equals(name2, "BYE")) {
                    Output.INSTANCE.print(name1 + " has a BYE");
                }
                else {
                    Output.INSTANCE.print(name1 + " vs " + name2);
                }

                fightOrder.add(fight);
            }
            roundCounter++;
        }

        return fightOrder;
    }

    /**
     * Getter for the players list
     * @return the list of players in the season
     */
    public List<Player> getPlayers() {
        return players;
    }

    /**
     * Method that increases the score of the "winner" pet
     * @param winner
     */
    public void incrementPetScore(Playable winner)
    {
        if(petScore.containsKey(winner))
        {
            petScore.put(winner, petScore.get(winner)+1);
        }
        else
        {
            throw new RuntimeException("Winner not found in score HashMap");
        }
    }

    public void setFights(ArrayList<Fight> newFights) {
        fights.addAll(newFights);
    }

    /**
     * Method to get a specific fight in the fights arrayList
     * @param index
     * @return the fight in the fight array located at index
     */
    public Fight getFight(int index) {
        return fights.get(index);
    }

    /**
     * Method to get the total number of fights in the season
     * @return the total number of fights in the season
     */
    public int getNumberOfFights(){
        return fights.size();
    }

    /**
     * Method to create an iterator object for the iterator pattern
     * @return creates a SeasonIterator that stores the players from the season for usage
     * in forming the round robin
     */
    @Override
    public Iterator<Fight> iterator() {
        return new SeasonIterator(players);
    }
}
