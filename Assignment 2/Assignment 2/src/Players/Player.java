package Players;
import Pets.Pet;
import Pets.Playable;
import Players.Types.*;
import Functionality.Input;
public class Player {
    private String playerName;
    private PlayerTypes playerType;


    // entity.
    // so player actually needs a pet.
    // player is an entity, but it will own another entity. This should work since it is not circular communication.
    private Pet pet;

    public Pet getPet() {
        return pet;
    }
    public String getName(){return pet.getPetName();}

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

    //get playableUid
    public int getPlayableUID()
    {
        return pet.getPlayableUid();
    }

    // should be handled in gamecontrol, not player entity. for EBC
    //choose skill
    public int selectSkill()
    {
        String name = getName();
        int skill = Input.INSTANCE.getSkillChoice(name);

        return skill;
    }
}