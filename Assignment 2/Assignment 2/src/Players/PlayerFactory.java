package Players;

import Pets.Pet;
import Pets.Playable;
import Players.Types.PlayerTypes;

/**
 * Creates a player
 */
// look i just need to write this up so we can test and run the system so we can stay on deadline to meet the runnable tests that we will be graded against.
public class PlayerFactory {
    /**
     * Default Constructor
     */
    public PlayerFactory(){

    }
    private int playerCount = 0;

    /**
     * creates a player object
     * @param playerName name of player
     * @param type player type
     * @param pet pet player is using
     * @return built player
     */
    public Player createPlayer(String playerName, PlayerTypes type, Playable pet) {
        playerCount++;
        Player player = new Player(playerName, type);
        player.setPet(pet);
        return player;
    }
}
