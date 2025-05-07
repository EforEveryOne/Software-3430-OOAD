package Functionality;
import Battles.Battle;
import Battles.Fight;
import Battles.Season;
import Pets.Pet;
import Pets.PetFactory;
import Pets.Playable;
import Pets.Skills.Skills;
import Players.Player;
import Players.PlayerFactory;
import Players.Types.PlayerTypes;

import java.util.*;

/**
 * Controls the Game
 */
// Control
public class GameControl {
    /**
     * GameControl Constructor
     */
    public GameControl()
    {
        // Constructor
    }

    /**
     * Sets up the game based on user input
     */
    // Input collection to start the game
    public void setupGame()
    {
        Output.INSTANCE.print("Battle Pets initializing . . .");


        // Setup for each mode may be different, at the end of the setup once all the data is ready,
        // it calls the run method for the mode based on the data.
        int mode = Input.INSTANCE.getGameModeChoice();

        if (mode == 1) {
            setupExhibitionFight();
        } else if (mode == 2) {
            setupBattleMode();
        } else if (mode == 3) {
            setupSeasonMode();
        } else {
            Output.INSTANCE.printError("Invalid game mode selected.");
        }

    }



    /**
     * Shows all skill options to the user using output
     * @param pet Pet that's skills are being displayed
     */
    public void showSkillOptions(Playable pet) {
        String petName = pet.getPetName();
        Skills[] skills = Skills.values();
        String[] skillNames = new String[skills.length];
        int[] cooldowns = new int[skills.length];

        for (int i = 0; i < skills.length; i++) {
            skillNames[i] = formatSkillName(skills[i]);
            cooldowns[i] = pet.getSkillRechargeTime(skills[i]);
        }

        Output.INSTANCE.printAvailableSkills(petName, skillNames, cooldowns);
    }

    /**
     * Prints round number and all names of pets, their hp, and all of their skills
     * @param round round number
     * @param sortedPets list of pets in battle order
     */
    public void printRoundStartDetails(int round, List<Playable> sortedPets) {
        Output.INSTANCE.printRoundStart(round);

        for (Playable pet : sortedPets) {
            Output.INSTANCE.printPetHP(pet.getPetName(), pet.getCurrentHp());
            showSkillOptions(pet);
        }
    }
    public void printFightStartDetails(List<Playable> sortedPets) {
        for (Playable pet : sortedPets) {
            Output.INSTANCE.printPetHP(pet.getPetName(), pet.getCurrentHp());
            showSkillOptions(pet);
        }
    }

    /**
     * Formats the name of the skill for output
     * @param skill Skill that will be converted into String
     * @return String of skill
     */
    private String formatSkillName(Skills skill) {
        return switch (skill) {
            case ROCK_THROW -> "Rock Throw";
            case PAPER_CUT -> "Paper Cut";
            case SCISSORS_POKE -> "Scissors Poke";
            case SHOOT_THE_MOON -> "Shoot The Moon";
            case REVERSAL_OF_FORTUNE -> "Reversal Of Fortune";
        };
    }





    // Scalable

    /**
     * Allows the user select a skill for the pet to use
     * @param pet User's pet that is using the skill
     */
    public void preparePetForTurn(Playable pet, Fight fight) {
        Skills[] allSkills = Skills.values();

        PlayerTypes playerType = ((Pet) pet).getPlayerType();
        boolean human = playerType == PlayerTypes.HUMAN;
        while (true) {
            Skills selected = null;
            int cooldown = -1;

            if(human){
                int choice = Input.INSTANCE.getSkillChoice(pet.getPetName());
                selected = allSkills[choice - 1];

            }else{
               selected = ((Pet) pet).chooseSkill();
            }

            cooldown = pet.getSkillRechargeTime(selected);


            if (cooldown == 0) {


                ((Pet) pet).setNextSkillChoice(selected);
                fight.setSkillUsed(pet, selected);



                // handle shoot the moon prediction
                if (selected == Skills.SHOOT_THE_MOON) {
                    int predictionChoice = -1;
                    if(human){
                        predictionChoice = Input.INSTANCE.getPredictionChoice();
                        Skills predicted = allSkills[predictionChoice - 1];
                        ((Pet) pet).setSkillPrediction(predicted);
                    }
                    else{
                        ((Pet) pet).setSkillPrediction(((Pet) pet).getSkillPrediction());
                    }

                }

                break;
            } else {
                String skillName = formatSkillName(selected);
                Output.INSTANCE.printSkillOnCooldown(skillName, cooldown);
            }
        }
    }

    // used to help determine if the battle is still going, so we don't prompt MOVE input from ANY user if battle is over.
    private int countAwake(List<Playable> playables) {
        int count = 0;
        for (Playable p : playables) {
            if (p.isAwake()) count++;
        }
        return count;
    }

    /**
     * Runs the battle
     * @param battle Battle instance
     */
    private void runBattleMode(Battle battle) {
        Output.INSTANCE.print("Setting up an Battle Mode...");

        for (int i = 0; i < battle.getFights().length; i++) {
            Output.INSTANCE.printFightHeader(i);

            for (Playable pet : battle.getAllPlayables()) {
                pet.reset();
            }

            Fight fight = battle.getFights()[i];

            // round starts here
            int round = 1;

            while (true) {
                printRoundStartDetails(round, battle.getPlayablesSortedByHP());

                for (Playable pet : battle.getAllPlayables()) {
                    if (!pet.isAwake()) continue;

                    // is there at least 1 opponent awake?
                    Playable target = fight.getNextPetInList(pet);
                    if (!target.isAwake()) {
                        // no point to pick move. Battle is over.
                        continue;
                    }

                    if (countAwake(battle.getAllPlayables()) >= 2) {
                        Output.INSTANCE.printTurnStart(pet.getPetName());
                        showSkillOptions(pet);
                        preparePetForTurn(pet, fight);
                    }
                }

                // end round logic
                boolean fightEnded = fight.playRound(round);

                // do check here to exit loop if fight is over.
                if (fightEnded) {
                    break;
                }

                fight.applyConditionalBonuses();

                // print skull results / shoot moon predictions
                for (Playable pet : battle.getAllPlayables()) {
                    if (!pet.isAwake()) continue;
                    Output.INSTANCE.printSkillResult(
                            pet.getPetName(),
                            fight.getPetSkillUsed(pet).toString(),
                            fight.getPetRandomDamage(pet),
                            fight.getPetConditionalDamage(pet),
                            fight.getPetTotalDamageDealt(pet)
                    );


                    if (fight.getPetSkillUsed(pet) == Skills.SHOOT_THE_MOON) {

                        Skills predicted = pet.getSkillPrediction();
                        Playable opponent = fight.getNextPetInList(pet);
                        Skills actual = fight.getPetSkillUsed(opponent);

                        // format both
                        String predictedName = formatSkillName(predicted);
                        String actualName = formatSkillName(actual);

                        // print prediction result
                        Output.INSTANCE.printPredictionResult(predictedName, actualName, predicted == actual);
                    }
                }

                // Clear round-specific data after printing results
                fight.clearRoundData();

                // increase round ONCE per round
                round++;
            }


            Output.INSTANCE.print("\n=== Final HP Status ===");
            for (Playable pet : battle.getAllPlayables()) {
                Output.INSTANCE.printPetHP(pet.getPetName(), pet.getCurrentHp());
            }
            Output.INSTANCE.print("");


            // call after fight is complete
            // scalable scores
            battle.updateScore(fight.getWinner());
            // Convert from  Player -> score
            //           to  String -> score
            Map<String, Integer> nameToScore = new LinkedHashMap<>();
            for (Player player : battle.getPlayers()) {
                nameToScore.put(player.getPlayerName(), battle.getScores().getOrDefault(player, 0));
            }
            // then pass it for output
            Output.INSTANCE.printBattleSummary(nameToScore);


            if (Input.INSTANCE.playAgain()) {
                setupGame(); // Restart using manual mode
            } else {
                Output.INSTANCE.print("Thanks for playing!");
            }
        }
    }






    // 1 fight
    private void setupExhibitionFight() {
        // list of players for making total players
        List<Player> players = new ArrayList<>();
        PetFactory petFactory = new PetFactory();
        PlayerFactory playerFactory = new PlayerFactory();
        List<Playable> allPlayables = new ArrayList<Playable>();

        int numberOfPlayers = Input.INSTANCE.getNumberOfPlayers();

        // wantAIplayers() calls and returns getNumberOfAIPlayers()
        int numberOfAIPlayers = Input.INSTANCE.wantAIPlayers();


        if (numberOfPlayers + numberOfAIPlayers < 2) {
            Output.INSTANCE.printError("At least two total players are required. Please restart setup.");
            setupGame();
            return;
        }


//        int numberOfFights = Input.INSTANCE.getNumberOfFights();
        // Exhibition Fight is only 1 fight.
        int numberOfFights = 1;
        int seed = Input.INSTANCE.getRandomSeed();
        RandomClass.INSTANCE.setSeed(seed);

        Output.INSTANCE.print("Number of players: " + numberOfPlayers);
        Output.INSTANCE.print("Number of AI players: " + numberOfAIPlayers);

//        Output.INSTANCE.print("Number of fights: " + numberOfFights);
        Output.INSTANCE.print(numberOfFights + " Exhibition Fight being set up! " );
        Output.INSTANCE.print("Seed set to: " + seed);

        // loop for player creation scalability
        for (int i = 1; i <= numberOfPlayers; i++) {
            Output.INSTANCE.print("Setting up Player " + i);
            Pet pet = petFactory.createPet(Input.INSTANCE.getPlayerName(), Input.INSTANCE.getPetName(), Input.INSTANCE.getStartingHP(), PlayerTypes.HUMAN, Input.INSTANCE.getPetType());
            Player player = playerFactory.createPlayer(pet.getPlayerName(), PlayerTypes.HUMAN, pet);
            players.add(player);
        }

        // loop for AI player creation scalability
        for (int i = 1; i <= numberOfAIPlayers; i++) {
            Output.INSTANCE.print("Setting up AI Player " + i);
            Pet pet = petFactory.createPet("", "", Input.INSTANCE.getStartingHP(), PlayerTypes.COMPUTER,0);
            Player player = playerFactory.createPlayer(pet.getPlayerName(), PlayerTypes.COMPUTER, pet);
            players.add(player);
        }

        for (Player player : players) {
            // put the player pets into the Playables list.
            // this is what I think Fight should use, but it is stored here.
            allPlayables.add(player.getPet());
        }

        Fight exhibition = new Fight(allPlayables);
        runExhibitionFight(exhibition);
    }

    // 1 or more fights
    private void setupBattleMode() {

        // list of players for making total players
        List<Player> players = new ArrayList<>();
        PetFactory petFactory = new PetFactory();
        PlayerFactory playerFactory = new PlayerFactory();

        int numberOfPlayers = Input.INSTANCE.getNumberOfPlayers();

        // wantAIplayers() calls and returns getNumberOfAIPlayers()
        int numberOfAIPlayers = Input.INSTANCE.wantAIPlayers();


        if (numberOfPlayers + numberOfAIPlayers < 2) {
            Output.INSTANCE.printError("At least two total players are required. Please restart setup.");
            setupGame();
            return;
        }

        int numberOfFights = Input.INSTANCE.getNumberOfFights();
        int seed = Input.INSTANCE.getRandomSeed();
        RandomClass.INSTANCE.setSeed(seed);

        Output.INSTANCE.print("Number of players: " + numberOfPlayers);
        Output.INSTANCE.print("Number of AI players: " + numberOfAIPlayers);

        Output.INSTANCE.print("Number of fights: " + numberOfFights);
        Output.INSTANCE.print("Seed set to: " + seed);

        // loop for player creation scalability
        for (int i = 1; i <= numberOfPlayers; i++) {
            Output.INSTANCE.print("Setting up Player " + i);
            Pet pet = petFactory.createPet(Input.INSTANCE.getPlayerName(), Input.INSTANCE.getPetName(), Input.INSTANCE.getStartingHP(), PlayerTypes.HUMAN, Input.INSTANCE.getPetType());
            Player player = playerFactory.createPlayer(pet.getPlayerName(), PlayerTypes.HUMAN, pet);
            players.add(player);
        }

        // loop for AI player creation scalability
        for (int i = 1; i <= numberOfAIPlayers; i++) {
            Output.INSTANCE.print("Setting up AI Player " + i);
            Pet pet = petFactory.createPet("", "", Input.INSTANCE.getStartingHP(), PlayerTypes.COMPUTER,0);
            Player player = playerFactory.createPlayer(pet.getPlayerName(), PlayerTypes.COMPUTER, pet);
            players.add(player);
        }



        Battle battle = new Battle(numberOfFights, players);
        runBattleMode(battle);
    }

    // round-robin
    private void setupSeasonMode() {
        Output.INSTANCE.print("Setting up Season Mode...");

        // TODO stuff here
        List<Player> players = new ArrayList<>();
        ArrayList<Fight> fights = new ArrayList<>();
        PetFactory petFactory = new PetFactory();
        PlayerFactory playerFactory = new PlayerFactory();
        HashMap<String,Integer> playerScores = new HashMap<>();


        int numberOfPlayers = Input.INSTANCE.getNumberOfPlayers();

        // wantAIplayers() calls and returns getNumberOfAIPlayers()
        int numberOfAIPlayers = Input.INSTANCE.wantAIPlayers();


        if (numberOfPlayers + numberOfAIPlayers < 2) {
            Output.INSTANCE.printError("At least two total players are required. Please restart setup.");
            setupGame();
            return;
        }


        //int numberOfFights = Input.INSTANCE.getNumberOfFights();
        int seed = Input.INSTANCE.getRandomSeed();
        RandomClass.INSTANCE.setSeed(seed);

        Output.INSTANCE.print("Number of players: " + numberOfPlayers);
        Output.INSTANCE.print("Number of AI players: " + numberOfAIPlayers);

        Output.INSTANCE.print("Number of total players: " + numberOfPlayers + numberOfAIPlayers);
        Output.INSTANCE.print("Seed set to: " + seed);

        // loop for player creation scalability
        for (int i = 1; i <= numberOfPlayers; i++) {
            Output.INSTANCE.print("Setting up Player " + i);
            Pet pet = petFactory.createPet(Input.INSTANCE.getPlayerName(), Input.INSTANCE.getPetName(), Input.INSTANCE.getStartingHP(), PlayerTypes.HUMAN, Input.INSTANCE.getPetType());
            Player player = playerFactory.createPlayer(pet.getPlayerName(), PlayerTypes.HUMAN, pet);
            players.add(player);
        }

        // loop for AI player creation scalability
        for (int i = 1; i <= numberOfAIPlayers; i++) {
            Output.INSTANCE.print("Setting up AI Player " + i);
            Pet pet = petFactory.createPet("", "", Input.INSTANCE.getStartingHP(), PlayerTypes.COMPUTER,0);
            Player player = playerFactory.createPlayer(pet.getPlayerName(), PlayerTypes.COMPUTER, pet);
            players.add(player);
        }

        for(int i = 0; i < players.size(); i++) {
            playerScores.put(players.get(i).getPlayerName(), 0);
        }

        Season mySeason = new Season(players);
        fights = mySeason.formRoundRobin(players);
        mySeason.setFights(fights);

        runSeasonMode(mySeason,playerScores);
    }

    private void runSeasonMode(Season season,HashMap<String,Integer> playerScores) {
        // TODO when working on rest of game, remember that is comes from here.
        // as you work on the assignment, make sure to confirm it's runnable
        // if lost look at the runBattleMode method.        Main -> GameControl -> Battle -> Fight
        //TODO: Method to output round robin
        //Running the fights


        LinkedHashMap<String,Integer> sortedScores = new LinkedHashMap<>();

        for(int i = 0; i< season.getNumberOfFights(); i++)
        {
            int round = 0;
            Output.INSTANCE.printSeasonHeader(i);
            //TODO: Method to output current fight
            Fight currentFight = season.getFight(i);

            // so pets don't keep damage between matches.
            for (Playable p : currentFight.getPlayables()) {
                p.reset();
            }

            List<Playable> pets = currentFight.getPlayables();

            //Grab both pets
            Playable pet1 = pets.get(0);
            Playable pet2 = pets.get(1);


            Playable winner = null;
            if(!(Objects.equals(pet1.getPetName(), "BYE")||Objects.equals(pet2.getPetName(), "BYE"))) {
                Output.INSTANCE.printSeasonFightIntro(i, ((Pet)pet1).getPetName(), ((Pet)pet2).getPetName());
                //Logic for doing the fight
                while (true) {
                    round++;

                    List<Playable> sorted = new ArrayList<>(currentFight.getPlayables());
                    sorted.sort((p1, p2) -> Double.compare(p2.getCurrentHp(), p1.getCurrentHp()));

                    printFightStartDetails(sorted);

                    for (Playable pet : currentFight.getPlayables()) {
                        if (!pet.isAwake()) continue;

                        // is there at least 1 opponent awake?
                        Playable target = currentFight.getNextPetInList(pet);
                        if (!target.isAwake()) {
                            // no point to pick move. Battle is over.
                            continue;
                        }

                        if (countAwake(currentFight.getPlayables()) >= 2) {
                            Output.INSTANCE.printTurnStart(pet.getPetName());
                            showSkillOptions(pet);
                            preparePetForTurn(pet, currentFight);
                        }
                    }

                    boolean fightEnded = currentFight.playRound(round);

                    if (fightEnded) {
                        break;
                    }

                    currentFight.applyConditionalBonuses();

                    // print skull results / shoot moon predictions
                    for (Playable pet : currentFight.getPlayables()) {
                        if (!pet.isAwake()) continue;
                        Output.INSTANCE.printSkillResult(
                                pet.getPetName(),
                                currentFight.getPetSkillUsed(pet).toString(),
                                currentFight.getPetRandomDamage(pet),
                                currentFight.getPetConditionalDamage(pet),
                                currentFight.getPetTotalDamageDealt(pet)
                        );


                        if (currentFight.getPetSkillUsed(pet) == Skills.SHOOT_THE_MOON) {

                            Skills predicted = pet.getSkillPrediction();
                            Playable opponent = currentFight.getNextPetInList(pet);
                            Skills actual = currentFight.getPetSkillUsed(opponent);

                            // format both
                            String predictedName = formatSkillName(predicted);
                            String actualName = formatSkillName(actual);

                            // print prediction result
                            Output.INSTANCE.printPredictionResult(predictedName, actualName, predicted == actual);
                        }
                    }
                }
                winner = season.getFight(i).getWinner();
                Output.INSTANCE.printWinner(String.valueOf(currentFight.getWinner().getPetName()));
            }
            else if (Objects.equals(pet1.getPetName(), "BYE")) {
                Output.INSTANCE.printByeMessage(pet2.getPetName());
                winner = pet2;
            }
            else{
                Output.INSTANCE.printByeMessage(pet1.getPetName());
                winner = pet1;
            }

            //Method to update score after the fight
            if(winner.equals(currentFight.getTiedBattleFlag())){
                season.incrementPetScore(pet1);
                season.incrementPetScore(pet2);
                playerScores.put(pet1.getPlayerName(), playerScores.get(pet1.getPlayerName()) + 1);
                playerScores.put(pet2.getPlayerName(), playerScores.get(pet2.getPlayerName()) + 1);
            }
            else {
                season.incrementPetScore(winner);
                playerScores.put(winner.getPlayerName(), playerScores.get(winner.getPlayerName()) + 1);

            }

            //TODO: Method to OUTPUT a sorted HashMap with scores

            ArrayList<Integer> values = new ArrayList<>();
            for(Map.Entry<String, Integer> entry : playerScores.entrySet()) {
                values.add(entry.getValue());
            }
            Collections.sort(values);
            for(int num : values){
                for(Map.Entry<String, Integer> entry : playerScores.entrySet()) {
                    if(entry.getValue() == num){
                        sortedScores.put(entry.getKey(), num);
                    }
                }
            }

            Output.INSTANCE.printSeasonScoreboard(sortedScores);

        }

        Output.INSTANCE.printSeasonSummary(sortedScores);

        if (Input.INSTANCE.playAgain()) {
            setupGame(); // Restart using manual mode
        }
        else {
            Output.INSTANCE.print("Thanks for playing!");
        }
    }

    private void runExhibitionFight(Fight fight) {
        Output.INSTANCE.print("Setting up an Exhibition Fight...");
        Output.INSTANCE.printExhibitionHeader();

        // TODO when working on rest of game, remember that is comes from here.
        // as you work on the assignment, make sure to confirm it's runnable
        // if lost look at the runBattleMode method.        Main -> GameControl -> Battle -> Fight

        while(true){
            List<Playable> sorted = new ArrayList<>(fight.getPlayables());
            sorted.sort((p1, p2) -> Double.compare(p2.getCurrentHp(), p1.getCurrentHp()));

            printFightStartDetails(sorted);

            for (Playable pet : fight.getPlayables()) {
                if (!pet.isAwake()) continue;

                // is there at least 1 opponent awake?
                Playable target = fight.getNextPetInList(pet);
                if (!target.isAwake()) {
                    // no point to pick move. Battle is over.
                    continue;
                }

                if (countAwake(fight.getPlayables()) >= 2) {
                    Output.INSTANCE.printTurnStart(pet.getPetName());
                    showSkillOptions(pet);
                    preparePetForTurn(pet, fight);
                }
            }

            boolean fightEnded = fight.playRound(0);

            // do check here to exit loop if fight is over.
            if (fightEnded) {
                break;
            }

            fight.applyConditionalBonuses();

            // print skull results / shoot moon predictions
            for (Playable pet : fight.getPlayables()) {
                if (!pet.isAwake()) continue;
                Output.INSTANCE.printSkillResult(
                        pet.getPetName(),
                        fight.getPetSkillUsed(pet).toString(),
                        fight.getPetRandomDamage(pet),
                        fight.getPetConditionalDamage(pet),
                        fight.getPetTotalDamageDealt(pet)
                );


                if (fight.getPetSkillUsed(pet) == Skills.SHOOT_THE_MOON) {

                    Skills predicted = pet.getSkillPrediction();
                    Playable opponent = fight.getNextPetInList(pet);
                    Skills actual = fight.getPetSkillUsed(opponent);

                    // format both
                    String predictedName = formatSkillName(predicted);
                    String actualName = formatSkillName(actual);

                    // print prediction result
                    Output.INSTANCE.printPredictionResult(predictedName, actualName, predicted == actual);
                }
            }

        }

        Output.INSTANCE.printWinner(String.valueOf(fight.getWinner().getPetName()));

        if (Input.INSTANCE.playAgain()) {
            setupGame(); // Restart using manual mode
        } else {
            Output.INSTANCE.print("Thanks for playing!");
        }

    }

















// if you want hardcode for easier testing you will need to update this

//    // for testing, this is only 1 of the two test cases
//    /**
//     * For testing only, sets up game for one of the two test cases
//     */
//    public void setupGameWithHardcodedValues () {
//        Output.INSTANCE.print("Battle Pets initializing with hardcoded values...");
//
//        int numberOfFights = 1;
//        int seed = 434139;
//        RandomClass.INSTANCE.setSeed(seed);
//
//        Output.INSTANCE.print("Using seed: " + seed);
//        Output.INSTANCE.print("Number of fights: " + numberOfFights);
//
//        // Player 1 with INTELLIGENCE pet
//        Player player1 = new Player("player1", PlayerTypes.HUMAN);
//        Pet pet1 = new IntelligencePet("pet_01", 1, 50, "player1");
//        player1.setPet(pet1);
//
//        // Player 2 with SPEED pet
//        Player player2 = new Player("player2", PlayerTypes.HUMAN);
//        Pet pet2 = new SpeedPet("pet_02", 2, 50, "player2");
//        player2.setPet(pet2);
//
//    }
}
