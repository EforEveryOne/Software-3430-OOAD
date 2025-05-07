package Battles;

import Pets.Pet;
import Pets.Playable;
import Pets.Types.PetTypes;
import Players.Player;
import Players.Types.PlayerTypes;

import java.lang.reflect.Array;
import java.util.*;

public class SeasonIterator implements Iterator<Fight> {
    private final List<Playable> pets;
    private final int numRounds;
    private final int numMatchesPerRound;
    private int currentRound = 0;
    private int currentMatch = 0;

    public SeasonIterator(List<Player> players) {
        this.pets = new ArrayList<>();
        for (Player player : players) {
            this.pets.add(player.getPet());
        }

        // Add a BYE pet if the number of pets is odd
        if (pets.size() % 2 != 0) {
            pets.add(new Pet("BYE", 142218257, 1, "BYE", PetTypes.POWER, PlayerTypes.COMPUTER));
        }

        this.numRounds = pets.size() - 1;
        this.numMatchesPerRound = pets.size() / 2;
    }

    @Override
    public boolean hasNext() {
        return currentRound < numRounds;
    }

    /**
     * @return returns a fight to be added to the fights list in formRoundRobin, the fight
     * returned is a 1v1 fight between 2 pets who have not fought yet
     * */
    @Override
    public Fight next() {
        ArrayList<Playable> fighters = new ArrayList<>();
        if(!hasNext())
        {
            throw new NoSuchElementException();
        }

        int n = pets.size();
        int pet1Index = (currentRound + currentMatch) % (n - 1);
        int pet2Index = (n - 1 - currentMatch + currentRound) % (n - 1);

        if (currentMatch == 0) {
            pet2Index = n - 1;
        }

        Playable pet1 = pets.get(pet1Index);
        Playable pet2 = pets.get(pet2Index);

        fighters.add(pet1);
        fighters.add(pet2);

        currentMatch++;
        if (currentMatch >= numMatchesPerRound) {
            currentMatch = 0;
            currentRound++;
        }

        return new Fight(fighters);
    }
}