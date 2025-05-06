package Battles;

import java.util.*;
import java.util.function.Consumer;

import Functionality.Output;
import Pets.Pet;
import Pets.Playable;
import Pets.Types.PetTypes;
import Players.Player;
import Players.Types.PlayerTypes;

public class Season implements Iterable {
    public final List<Player> players; //List of pets in the Season
    public final Map<Playable, Integer> petScore;  //Map to map score values to pets
    public ArrayList<Fight> fights; //Fights for the season
    public Season(List<Player> players, ArrayList<Fight> fight) {
        this.players = new ArrayList<>();
        this.players.addAll(players);
        this.fights = new ArrayList<>();
        this.fights.addAll(fight);
        this.petScore = new HashMap<>();
        for(Player player : this.players) {
            petScore.put(player.getPet(), 0);
        }
    }

    //Method to use iterator to make round robin tournament in the form of a list of fights
    public static ArrayList<Fight> formRoundRobin(List<Player> players)
    {
        ArrayList<Playable> pets = new ArrayList<>();

        for(int i = 0; i < players.size(); i++)
        {
            pets.add(players.get(i).getPet());
        }

        ArrayList<Fight> fightOrder = new ArrayList<>();
        int n = pets.size();
        int numRounds = n - 1;
        int numMatchesPerRound = n / 2;

        if(pets.size() % 2 != 0)
        {
            //Add a "Bye" pet
            pets.add(new Pet("BYE", 142218257, 1, "BYE", PetTypes.POWER, PlayerTypes.COMPUTER));
        }

        Output.INSTANCE.print("\nRound Robin Schedule:");
        for(int round = 0; round < numRounds; round++)
        {
            Output.INSTANCE.print("\nRound " + (round + 1) + ":");
            for(int match = 0; match < numMatchesPerRound; match++)
            {
                int pet1Index = (round + match) % (n - 1);
                int pet2Index = (n - 1 - match + round) % (n - 1);

                if(match == 0)
                {
                    pet2Index = n - 1;
                }

                Playable pet1 = pets.get(pet1Index);
                Playable pet2 = pets.get(pet2Index);

                //Makes ArrayList of the 2 pets fighting to make fight object
                ArrayList<Playable> fighters = new ArrayList<>();
                fighters.add(pet1);
                fighters.add(pet2);

                if(!Objects.equals(pet1.getPetName(), "BYE") && !Objects.equals(pet2.getPetName(), "BYE"))
                {
                    fightOrder.add(new Fight(fighters)); //Makes fight object
                    Output.INSTANCE.print(pet1.getPetName() + " vs " + pet2.getPetName());
                }
                else if (Objects.equals(pet1.getPetName(), "BYE"))
                {
                    fightOrder.add(new Fight(fighters));
                    Output.INSTANCE.print(pet2.getPetName() + " has a BYE");
                }
                else
                {
                    fightOrder.add(new Fight(fighters));
                    Output.INSTANCE.print(pet1.getPetName() + " has a BYE");
                }

                //Resets the fighters list so a new list can be made for the next fight
                fighters.remove(pet1);
                fighters.remove(pet2);
            }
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
    public int getScore(Playable pet){
        if(petScore.containsKey(pet)){
            return petScore.get(pet);
        }
        else{
            throw new RuntimeException("Pet nt found in score HashMap");
        }
    }
    public ArrayList<Fight> getFights() {
        return fights;
    }

    //Gets a specific fight
    public Fight getFight(int index) {
        return fights.get(index);
    }

    public int getNumberOfFights(){
        return fights.size();
    }

    @Override
    public Iterator iterator() {
        return null;
    }

    @Override
    public void forEach(Consumer action) {
        Iterable.super.forEach(action);
    }

    @Override
    public Spliterator spliterator() {
        return Iterable.super.spliterator();
    }
}
