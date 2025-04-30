package Battles;

import java.util.*;
import java.util.function.Consumer;

import Pets.Pet;
import Pets.Playable;
import Pets.Types.PetTypes;

public class Season implements Iterable {
    public final List<Playable> pets; //List of pets in the Season
    public final Map<Playable, Double> petScore;  //Map to map score values to pets
    public ArrayList<Fight> fights; //Fights for the season
    public Fight currentFight;
    public Season(List<Playable> pets) {
        this.pets = pets;
        this.fights = new ArrayList<Fight>();
        this.petScore = new HashMap<>();
    }

    //Season Game Loop
    public void playSeason()
    {
        if(pets.size() % 2 != 0)
        {
            //Add a "Bye" pet
            pets.add(new Pet("BYE", 142218257, 1, "BYE", PetTypes.POWER));
        }
        fights = formRoundRobin();

        //TODO: Method to output round robin

        //Running the fights
        for(int i = 0; i<fights.size(); i++)
        {
            currentFight = fights.get(i);
            currentFight.playRound(1); //To play the fight?
            Playable winner = currentFight.getWinner();

            //Method to update score
            if(petScore.containsKey(winner))
            {
                petScore.put(winner, petScore.get(winner)+1);
            }
            else
            {
                throw new RuntimeException("Winner not found in score HashMap");
            }

            //TODO: Method to OUTPUT a sorted HashMap with scores
        }
    }

    //Method to use iterator to make round robin tournament in the form of a list of fights
    public ArrayList<Fight> formRoundRobin()
    {
        ArrayList<Fight> fightOrder = new ArrayList<>();
        int n = pets.size();
        int numRounds = n - 1;
        int numMatchesPerRound = n / 2;

        System.out.println("\nRound Robin Schedule:");
        for(int round = 0; round < numRounds; round++)
        {
            System.out.println("\nRound " + (round + 1) + ":");
            for(int match = 0; match < numMatchesPerRound; match++)
            {
                int home = (round + match) % (n - 1);
                int away = (n - 1 - match + round) % (n - 1);

                if(match == 0)
                {
                    away = n - 1;
                }

                Playable team1 = pets.get(home);
                Playable team2 = pets.get(away);

                //Makes ArrayList of the 2 pets fighting to make fight object
                ArrayList<Playable> fighters = new ArrayList<>();
                fighters.add(team1);
                fighters.add(team2);

                if(!Objects.equals(team1.getPetName(), "BYE") && !Objects.equals(team2.getPetName(), "BYE"))
                {
                    fightOrder.add(new Fight(fighters)); //Makes fight object
                    System.out.println(team1 + " vs " + team2);
                }
                else if (Objects.equals(team1.getPetName(), "BYE"))
                {
                    System.out.println(team2 + " has a BYE");
                }
                else
                {
                    System.out.println(team1 + " has a BYE");
                }

                //Resets the fighters list so a new list can be made for the next fight
                fighters.remove(team1);
                fighters.remove(team2);
            }
        }

        return fightOrder;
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
