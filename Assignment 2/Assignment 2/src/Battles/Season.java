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
    public void playSeason() {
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
    public ArrayList<Fight> formRoundRobin() {


        return null;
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
