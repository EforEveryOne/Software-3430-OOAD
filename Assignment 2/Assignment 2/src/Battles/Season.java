package Battles;

import java.util.*;

import Functionality.Output;
import Pets.Playable;
import Players.Player;

public class Season implements Iterable<Fight> {
    public final List<Player> players; //List of pets in the Season
    public final Map<Playable, Integer> petScore;  //Map to map score values to pets
    public ArrayList<Fight> fights; //Fights for the season
    public Season(List<Player> players) {
        this.players = new ArrayList<>();
        this.players.addAll(players);
        this.fights = new ArrayList<>();
        this.petScore = new HashMap<>();

        for(Player player : this.players) {
            petScore.put(player.getPet(), 0);
        }
    }

    //Method to use iterator to make round robin tournament in the form of a list of fights
    public ArrayList<Fight> formRoundRobin(List<Player> players) {
        ArrayList<Fight> fightOrder = new ArrayList<>();
        Iterator<Fight> iterator = iterator();

        int n = players.size();
        // for the BYE the iterator will add
        if (n % 2 != 0) n++;

        //  6/2 = 3
        int matchesPerRound = n / 2;
        //  6‑1 = 5
        int totalRounds = n - 1;


        Output.INSTANCE.print("\nRound Robin Schedule:");
        int roundCounter = 1;



        while (roundCounter <= totalRounds && iterator.hasNext()) {
            Output.INSTANCE.print("\nRound " + roundCounter + ":");


            for (int i = 0; i < matchesPerRound && iterator.hasNext(); i++) {
//            for (int i = 0; i < players.size() / 2; i++) {
                if (!iterator.hasNext()) {
                    break;
                }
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




    public List<Player> getPlayers() {
        return players;
    }

    //Method to increase a players score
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

    //Gets a specific fight
    public Fight getFight(int index) {
        return fights.get(index);
    }

    public int getNumberOfFights(){
        return fights.size();
    }

    @Override
    public Iterator<Fight> iterator() {
        return new SeasonIterator(players);
    }
}
