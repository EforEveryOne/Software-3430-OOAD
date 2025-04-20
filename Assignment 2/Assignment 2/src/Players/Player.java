package Players;
import Pets.Pet;
import Pets.Playable;
import Players.Types.*;
import Functionality.Input;

/**
 * Handles Player
 */
public class Player {
    private String playerName;
    private PlayerTypes playerType;


    // entity.
    // so player actually needs a pet.
    // player is an entity, but it will own another entity. This should work since it is not circular communication.
    private Playable pet;

    /**
     * gets pet of player
     * @return player's pet
     */
    public Playable getPet() {
        return pet;
    }

    /**
     * gets the name of the pet
     * @return name of pet
     */
    public String getName(){return pet.getPetName();}

    /**
     * sets player's pet
     * @param pet player's pet
     */
    public void setPet(Playable pet) {
        this.pet = pet;
    }


    /**
     * player constructor
     * @param playerName name of player
     * @param playerType type of player
     */
    public Player(String playerName, PlayerTypes playerType) {
        this.playerName = playerName;
        this.playerType = playerType;
    }

    /**
     * gets player's name
     * @return player's name
     */
    public String getPlayerName() {
        return playerName;
    }

    /**
     * gets player's type
     * @return player's type
     */
    public PlayerTypes getPlayerType() {
        return playerType;
    }

    //get playableUid

    /**
     * gets the playable's UID
     * @return playable's UID
     */
    public int getPlayableUID()
    {
        return pet.getPlayableUid();
    }
}