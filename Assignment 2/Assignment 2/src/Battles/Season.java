package Battles;

import java.util.*;
import java.util.function.Consumer;

import Pets.Playable;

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
            pets.add("BYE");
        }
        fights = formRoundRobin();

        //TODO: Method to output round robin
        for(int i = 0; i<fights.size(); i++)
        {
            currentFight = fights.get(i);
            currentFight.playRound(1); //To play the fight?
            Playable winner = currentFight.getWinner();

            //TODO: Method to take winner and increase score for that player(Pet)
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

                if(!team1.equals("BYE") && !team2.equals("BYE"))
                {
                    fightOrder.add(home);
                    fightOrder.add(away);
                    System.out.println(team1 + " vs " + team2);
                }
                else if (team1.equals("BYE"))
                {
                    System.out.println(team2 + " has a BYE");
                }
                else
                {
                    System.out.println(team1 + " has a BYE");
                }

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
