package Battles;
import Functionality.*;
import Pets.*;
import Pets.Skills.*;
import Pets.Types.PetTypes;


// Entity (our fight logic)
// Fight should own and manage state battle logic for a single fight
// store and compare pets involved
// handle turn choices but not control them
// combat resolution such as calculate dmg or update hp, winning logic
// it should not be doing output for EBC since fight is an entity.



public class Fight {
    private final Pet pet1;
    private final Pet pet2;
    private final Pet tiedBatleFlag; //Pet object that serves as a flag for a perfect tie(I.E both pets are both knocked out and at EXACTLY equal HP values
    public Pet Winner; //Pet storage to store winner of fight
    boolean fightWon; //Flag that ends the fight when set true



    private Skills pet1SkillUsed;
    private Skills pet2SkillUsed;
    private double pet1DamageDealt;
    private double pet2DamageDealt;

    private double pet1RandomDamage;
    private double pet1ConditionalDamage;

    private double pet2RandomDamage;
    private double pet2ConditionalDamage;






    //Constructor
    public Fight(Pet pet1, Pet pet2) {
        this.pet1 = pet1;
        this.pet2 = pet2;
        this.tiedBatleFlag = new Pet("tieFlag", -1, 1.0, "none", PetTypes.INTELLIGENCE);

//        this.tiedBatleFlag = new Pet();
        fightWon = false;
    }

    // should NOT have output. Handle the output in GameControl
    // maybe return a summary object that GameControl can use to output instead.
    //Method for Fight Logic



//    public void performFight() {
//        int roundNumber = 1;
//        while(!fightWon)
//        {
//
//            // One round of combat
//            fightWon = playRound(roundNumber);
//            roundNumber++;
//        }
//    }




// output needs to happen in GameControl
            //Output.INSTANCE.printRoundStart(roundNumber);
            //Round classes used to allow for both pets to be chosen and act "simultaneously"


//            Round turn1turn = new Round(pet1);
//            Round turn2turn = new Round(pet2);
//
//            Skills pet1ChosenSkill = null;
//            Skills pet2ChosenSkill = null;
//
//            //0 as default damage value
//            double pet1ConditionalDamage = 0;
//            double pet2ConditionalDamage = 0;
//            double pet1RandomDamage = 0;
//            double pet2RandomDamage = 0;
//            double pet1TotalDamage = 0;
//            double pet2TotalDamage = 0;







// output needs to happen in GameControl
//            //Skills are chosen
//            //Output.INSTANCE.printTurnStart(pet1.getPetName());
//            //Output.INSTANCE.printAvailableSkills(pet1); //Needs Implement
//            pet1ChosenSkill = pet1.chooseSkill();
//            //pet1ChosenSkill = turn1turn.getSkillChoice();
//
//            //Output.INSTANCE.printTurnStart(pet2.getPetName());
//            //Output.INSTANCE.printAvailableSkills(pet2); //Needs Implement
//            pet2ChosenSkill = pet2.chooseSkill();
//            //pet2ChosenSkill = turn2turn.getSkillChoice();
//
//            //Damage calculations utilizing Damage and GameControl to handle values
//            pet1RandomDamage = RandomClass.INSTANCE.generateRandomDamage();
//            pet2RandomDamage = RandomClass.INSTANCE.generateRandomDamage();
//
//            pet1ConditionalDamage = GameControl.calculateConditionalDamage(pet1, pet2, pet1ChosenSkill, pet2ChosenSkill, pet1RandomDamage);
//            pet2ConditionalDamage = GameControl.calculateConditionalDamage(pet2, pet2, pet2ChosenSkill, pet1ChosenSkill, pet2RandomDamage);
//
//            // Pet 1
//            Damage.INSTANCE.setRandomDamage(pet1RandomDamage);
//            Damage.INSTANCE.setConditionalDamage(pet1ConditionalDamage);
//            pet1TotalDamage = Damage.INSTANCE.calculateTotalDamage();
//
//            this.pet1RandomDamage = pet1RandomDamage;
//            this.pet1ConditionalDamage = pet1ConditionalDamage;
//            this.pet1SkillUsed = pet1ChosenSkill;
//
//
//            // Pet 2
//            Damage.INSTANCE.setRandomDamage(pet2RandomDamage);
//            Damage.INSTANCE.setConditionalDamage(pet2ConditionalDamage);
//            pet2TotalDamage = Damage.INSTANCE.calculateTotalDamage();
//
//            this.pet2RandomDamage = pet2RandomDamage;
//            this.pet2ConditionalDamage = pet2ConditionalDamage;
//            this.pet2SkillUsed = pet2ChosenSkill;
//
//            //Move applications
//            double pet1UpdatedHp = pet1.getCurrentHp() - pet2TotalDamage;
//            double pet2UpdatedHp = pet2.getCurrentHp() - pet1TotalDamage;
//
//
//            // we need to set the CURRENT hp, not change the max hp
//            pet1.setCurrentHp(pet1UpdatedHp);
//            pet2.setCurrentHp(pet2UpdatedHp);
////            pet1.updateHp(pet1UpdatedHp);
////            pet2.updateHp(pet2UpdatedHp);
//
//
//            // output needs to happen in GameControl
//            //Outputting Damage Results
//            //Output.INSTANCE.printSkillResult(pet1.getPetName(), pet1ChosenSkill.toString(), pet1ConditionalDamage,pet1RandomDamage,pet1TotalDamage);
//            //Output.INSTANCE.printSkillResult(pet2.getPetName(), pet2ChosenSkill.toString(), pet2ConditionalDamage,pet2RandomDamage,pet2TotalDamage);
//
//            //Fight end conditions
//            //Check for both Pets losing simultaneously
//            if(pet1.getCurrentHp() <= 0 && pet2.getCurrentHp() <= 0) {
//                //Formula for Tie-Breaker
//                if(pet1.getCurrentHp() >= pet2.getCurrentHp()) //If pet1 is "more" knocked out than pet2
//                {
//                    Winner = pet2;
//                }
//                else if (pet1.getCurrentHp() == pet2.getCurrentHp())//If both pets are equally knocked out
//                {
//                    Winner = tiedBatleFlag;
//                }
//                else //Final Case: If pet2 is "more" knocked out than pet1
//                {
//                    Winner = pet1;
//                }
//
//                fightWon = true;
//            }
//
//            //Check for Pet1 losing, making pet2 the winner
//            if(pet1.getCurrentHp() <= 0) {
//                setWinner(pet2);
//                fightWon = true;
//            }
//
//            //Check for Pet2 losing, making pet1 the winner
//            if(pet2.getCurrentHp() <= 0) {
//                setWinner(pet1);
//                fightWon = true;
//            }
//
//            //Increments Round Number
//            if(!fightWon)
//            {
//                roundNumber += 1;
//            }
//        }
//
//        //Code for post Fight Logic operations needed insert here
//    }

    public void setWinner(Pet Winner)
    {
        this.Winner = Winner;
    }

    //Returns pet object for a perfect tie
    public Pet getTiedBattleFlag()
    {
        return tiedBatleFlag;
    }

    public Pet getWinner() {
        return Winner;
    }




    public Skills getPet1SkillUsed() {
        return pet1SkillUsed;
    }
    public Skills getPet2SkillUsed() {
        return pet2SkillUsed;
    }
    public double getPet1DamageDealt() {
        return pet1DamageDealt;
    }
    public double getPet2DamageDealt() {
        return pet2DamageDealt;
    }
    public double getPet1RandomDamage() {
        return pet1RandomDamage;
    }
    public double getPet1ConditionalDamage() {
        return pet1ConditionalDamage;
    }
    public double getPet2RandomDamage() {
        return pet2RandomDamage;
    }
    public double getPet2ConditionalDamage() {
        return pet2ConditionalDamage;
    }




    public boolean isFightWon() {
        return fightWon;
    }


    public boolean playRound(int roundNumber) {

        // i have no idea what these are
        //Round turn1turn = new Round(pet1);
        //Round turn2turn = new Round(pet2);

        // Skill select
        Skills pet1ChosenSkill = pet1.chooseSkill();
        Skills pet2ChosenSkill = pet2.chooseSkill();

        // random dmg
        double pet1RandomDamage = RandomClass.INSTANCE.generateRandomDamage();
        double pet2RandomDamage = RandomClass.INSTANCE.generateRandomDamage();

        // conditional dmg
        double pet1ConditionalDamage = GameControl.calculateConditionalDamage(pet1, pet2, pet1ChosenSkill, pet2ChosenSkill, pet1RandomDamage);
        double pet2ConditionalDamage = GameControl.calculateConditionalDamage(pet2, pet1, pet2ChosenSkill, pet1ChosenSkill, pet2RandomDamage);

        // total dmg pet 1
        Damage.INSTANCE.setRandomDamage(pet1RandomDamage);
        Damage.INSTANCE.setConditionalDamage(pet1ConditionalDamage);
        double pet1TotalDamage = Damage.INSTANCE.calculateTotalDamage();

        // total dmg pet 2
        Damage.INSTANCE.setRandomDamage(pet2RandomDamage);
        Damage.INSTANCE.setConditionalDamage(pet2ConditionalDamage);
        double pet2TotalDamage = Damage.INSTANCE.calculateTotalDamage();

        // apply dmg
        pet1.setCurrentHp(pet1.getCurrentHp() - pet2TotalDamage);
        pet2.setCurrentHp(pet2.getCurrentHp() - pet1TotalDamage);

        // Save results so GameControl can output
        this.pet1SkillUsed = pet1ChosenSkill;
        this.pet2SkillUsed = pet2ChosenSkill;
        this.pet1DamageDealt = pet1TotalDamage;
        this.pet2DamageDealt = pet2TotalDamage;
        this.pet1RandomDamage = pet1RandomDamage;
        this.pet2RandomDamage = pet2RandomDamage;
        this.pet1ConditionalDamage = pet1ConditionalDamage;
        this.pet2ConditionalDamage = pet2ConditionalDamage;

        //Fight end conditions
        //Check for both Pets losing simultaneously
        if (pet1.getCurrentHp() <= 0 && pet2.getCurrentHp() <= 0) {
            //Formula for Tie-Breaker
            if (pet1.getCurrentHp() >= pet2.getCurrentHp()) //If pet1 is "more" knocked out than pet2
            {
                Winner = pet2;
            } else if (pet1.getCurrentHp() == pet2.getCurrentHp())//If both pets are equally knocked out
            {
                Winner = tiedBatleFlag;
            } else //Final Case: If pet2 is "more" knocked out than pet1
            {
                Winner = pet1;
            }

            fightWon = true;
        }

        //Check for Pet1 losing, making pet2 the winner
        if (pet1.getCurrentHp() <= 0) {
            setWinner(pet2);
            fightWon = true;
        }

        //Check for Pet2 losing, making pet1 the winner
        if (pet2.getCurrentHp() <= 0) {
            setWinner(pet1);
            fightWon = true;
        }

        //Increments Round Number
        if (!fightWon) {
            roundNumber += 1;
        }
        return fightWon;
    }



}
