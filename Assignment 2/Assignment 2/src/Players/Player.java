package Players;
import Pets.Pet;
import Players.Types.*;
public class Player {
    private String playerName;
    private PlayerTypes playerType;


    // so player actually needs a pet.
    // player is an entity, but it will own another entity. This should work since it is not circular communication.
    private Pet pet;

    public Pet getPet() {
        return pet;
    }

    public void setPet(Pet pet) {
        this.pet = pet;
    }


    public Player(String playerName, PlayerTypes playerType) {
        this.playerName = playerName;
        this.playerType = playerType;
    }

    public String getPlayerName() {
        return playerName;
    }
    public PlayerTypes getPlayerType() {
        return playerType;
    }
}
