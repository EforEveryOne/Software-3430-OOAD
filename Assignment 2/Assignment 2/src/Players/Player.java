package Players;
import Players.Types.*;
public class Player {
    private String playerName;
    private PlayerTypes playerType;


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
