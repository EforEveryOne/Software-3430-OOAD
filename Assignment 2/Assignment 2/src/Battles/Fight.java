package Battles;
import Pets.*;

public class Fight {
    public Pet Winner;
    boolean fightWon;
    //Constructor
    public Fight() {
        fightWon = false;
    }

    //Method for Fight Logic
    public void performFight() {
        while(!fightWon)
        {
            //Insert Fight Logic Here


            //Check for either pet being below 0 HP to set Fight Won to true and end fight logic
        }
    }

    public Pet getWinner() {
        return Winner;
    }
}
