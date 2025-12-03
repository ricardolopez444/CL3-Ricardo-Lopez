import java.io.File;
import java.util.Scanner;
import java.util.Random;
import java.io.FileNotFoundException;
import java.util.InputMismatchException;
// DO NOT ADD ANY ADDITIONAL IMPORTS ------

public class Game{
	// TODO: Attributes
	File file;
	int numCharacters;
	Character[] characters;
	Character playerOne;
	Character playerTwo;
	Scanner sc = new Scanner(System.in); // unique scanner for everything
	
	// Default Constructor - DO NOT MODIFY
	public Game() {};

	// TODO: Implement setupGame() - DO NOT MODIFY METHOD HEADER
	public void setupGame() {


		// Welcome message 
		System.out.println("Welcome to Ultimate Battle Simulator! \nWhich universe would you like to battle in?");
		System.out.println("1. Pokemon \n2. Starwars \n3. Marvel \n4. DC");

		// asks user to select a universe in which to play
		int decisionSetUp = inputValidator();
		String universe = "";

		while(decisionSetUp<1 || decisionSetUp>4){  //Checks if the option entered is valid
			System.out.println("Sorry. That is not an option available. Please try again.");  // if not, it asks the user to select another option and restart the loop
			decisionSetUp = inputValidator();
		}

		System.out.println();

		// depending on the user's choice, store the name of the file from which the characters will be read
		if (decisionSetUp == 1){
			universe = "pokemon.txt";
		} else if (decisionSetUp == 2){
			universe = "starwars.txt";
		} else if (decisionSetUp == 3){
			universe = "marvel.txt";
		} else if (decisionSetUp == 4){
			universe = "dc.txt";
		} 


		// These three lines must be included in this method as the last lines. DO NOT DELETE THEM. IF YOU CHOOSE TO CONSOLIDATE THEM INTO A SINGLE METHOD, MODIFY AS NEEDED.
		this.file = new File(universe); // replace TODO with the correct filename based on the user's selection
	    this.countAndReadCharactersInFile();

	 }

	/** TODO: Implement countCharactersInFile() - DO NOT MODIFY METHOD HEADER
  	 ** ALTERNATIVELY, YOU CAN CONSOLIDATE BOTH readCharacters() and countCharactersInFile() methods into a single method. You may also choose
  	 ** to use a LinkedList instead of an array. This modification is optional. If you choose to do this, then you may modify the method header
  	 ** as needed. 
  	**/
	private void countAndReadCharactersInFile(){ 

		try {
			// initialize variables 
			int countCharacters = 0;
			Scanner scNumber = new Scanner(this.file);

			// while loop to go line by line through the file and count how many characters are there
			while (scNumber.hasNextLine()){
				scNumber.nextLine();
				countCharacters++; // for every line, we add one to the count
			}

			// create a character array with size of the number of characters
			Character[] charactersInFile = new Character[countCharacters];

			// create variables to populate Character array
			Scanner scNames = new Scanner(this.file);
			Scanner scLines = new Scanner(this.file);
			int tagCharacter = 0;

			// read the file line-by-line 
			while (scLines.hasNext()){ 

				String line = scNames.nextLine().trim(); // create a String with the information of each character
    
    			if (line.equals("")){ // if we reach the end of the file, we stop 
    				continue;
    			}

    			Scanner lineScanner = new Scanner(line); // create a temporarily scanner for the string
 
 				// store each part of the string as the name and stats of the character
    			String name = lineScanner.next();
    			int maxHP = lineScanner.nextInt();
    			int attack = lineScanner.nextInt();
   				int defense = lineScanner.nextInt();


				Character prototype = new Character(name,maxHP,attack,defense); // create a character with the info obtained
				charactersInFile[tagCharacter] = prototype; // fill the current slot of the array with the character we just created
				tagCharacter++; // increase the tag to go onto the slot in the array for the next character
				scLines.nextLine(); // jump into the next line of the file
			}

			this.characters = charactersInFile; // set the attribute character array to these new character array we just created


		} catch (FileNotFoundException e){
			System.out.println("The file does not exists."); // print a statement in case the file does not exists
		}

	}

	
	// TODO: Implement playOptionOne() - DO NOT MODIFY METHOD HEADER
	public void playOptionOne() {

		// ==========================
		// SELECTING DIFFICULTY LEVEL
		// ==========================

		System.out.println("Please select your difficulty level: \n1. Easy\n2. Medium");
		int difficulty = inputValidator();

		// checks if option entered is valid
		while (difficulty < 1 || difficulty> 2){
			System.out.println("Sorry. That is not an option available. Please try again.");
			difficulty = inputValidator(); // if not, asks again
		}

		System.out.println();

		// initialize variable used when choosing the character
		Random random = new Random();

		int userChoice = selectCharacter(); // calls method for user to select character that he wants to play
		int compChoice = random.nextInt(this.characters.length); // computer selects randomly from all the characters in the file

		// computer can't select the same character as player, so if it does, asks again
		while (compChoice == userChoice){
			compChoice = random.nextInt(this.characters.length); //The computer can't select the same pokemon as the user, so it chooses another one
		} 

		// Store the character of the player and computer by accesing the character array at the index they choosed
		// Set them equal to the attribute characters 
		this.playerOne = this.characters[userChoice];
		this.playerTwo = this.characters[compChoice];

		// reset stats for players
		this.playerOne.resetStats();
		this.playerTwo.resetStats();


		// call rounds method to initiate the battle
		rounds(1,difficulty, true);

	}

	// TODO: Implement playOptionTwo() - DO NOT MODIFY METHOD HEADER
	public void playOptionTwo() {

		// asks player's to enter their names
		System.out.print("Enter player one's name: ");
		String player1 = this.sc.nextLine();
		System.out.print("Enter player two's name: ");
		String player2 = this.sc.nextLine();
		System.out.println();

		// calls method for players to select the characters they want to play
		System.out.println(player1+". Please select your character: ");
		int choiceP1 = selectCharacter();
		System.out.println("\n"+player2+". Please select your character: ");
		int choiceP2 = selectCharacter();

		while (choiceP1 == choiceP2){ // check if both players selected the same character
			System.out.print(player1+" selected that character. Please select a different character.\n");
			choiceP2 = selectCharacter(); // player 2 can't select the same pokemon as player 1, so it asks him to choose another one
		} 

		// Store the character of the player and computer by accesing the character array at the index they choosed
		// Set them equal to the attribute characters
		this.playerOne = characters[choiceP1];
		this.playerTwo = characters[choiceP2];

		// reset stats for players
		this.playerOne.resetStats();
		this.playerTwo.resetStats();

		// call rounds method to initiate the battle
		rounds(1,1, false);

	
	}

	// TODO: Implement the new game mode logic
	// Implement this method as described in the instructions.
	// COME UP WITH YOUR OWN METHOD NAME, RETURN, AND PARAMETERS
	public void FiestaPrep() {

		// initialize variable used when computer chooses a character
		Random random = new Random();

		int userChoice = selectCharacter(); // calls method for user to select character that he wants to play
		int compChoice = random.nextInt(this.characters.length); // computer selects randomly from all the characters in the file

		// computer can't select the same character as player, so if it does, asks again
		while (compChoice == userChoice){
			compChoice = random.nextInt(this.characters.length); //The computer can't select the same pokemon as the user, so it chooses another one
		} 

		// Store the character of the player and computer by accesing the character array at the index they choosed
		// Set them equal to the attribute characters
		this.playerOne = this.characters[userChoice];
		this.playerTwo = this.characters[compChoice];

		// reset stats for players
		this.playerOne.resetStats();
		this.playerTwo.resetStats();

		// call the rounds method and store the winner as a string
		String winner = ultimateFiestaRounds(1);

	}

	// =================================
	// METHOD FOR ULTIMATE FIESTA ROUNDS
	// =================================

	public String ultimateFiestaRounds(int round){


		// Base Cases for Ending Recursion (at the top to verify them before the round)

		if (this.playerOne.getCurrHp() <= 0){ // if the user is defeated
			System.out.println("You have been defeated. Exiting to main menu...\n"); // message printed 
			return this.playerTwo.getName(); // return the name of the winner, the computer
		}

		if (this.playerTwo.getCurrHp() <= 0){ // if the computer is defeated
			System.out.println("You won the Fiesta! Exiting to main menu...\n"); // message printed 
			return this.playerOne.getName(); // return the name of the winner, the user
			
		}

		// ==========
		// USER TURN
		// ==========

		// Ask user what does he wants to do 
		// prints updated round number and stats before each round begins

		System.out.println("\nFiesta ready! Let's start.\n--- Round "+round+" ---");
		System.out.println("PLayer One: "+this.playerOne.getName()+" | HP: "+this.playerOne.getCurrHp()+" | Attack: "+this.playerOne.getAttack()+" | Defense: "+this.playerOne.getDefense());
		System.out.println("Player Two: "+this.playerTwo.getName()+" | HP: "+this.playerTwo.getCurrHp()+" | Attack: "+this.playerTwo.getAttack()+" | Defense: "+this.playerTwo.getDefense());
		System.out.println(this.playerOne.getName()+"'s turn. What would you like to do? \n1.Attack \n2.Heal \n3.Forfeit Game");
		int decision = inputValidator();

		// check if the option select is valid
		while (decision<1 || decision >3){
			System.out.println("Sorry. That is not an option available. Please try again.");
			decision = inputValidator(); // if not, ask user to select another option
		} 

		// USER SELECTED ATTACK
		if (decision==1){

			this.playerOne.attack(this.playerTwo); // call attack method

			// if the computer has HP less than or equal to 0, user has won
			if (this.playerTwo.getCurrHp() <= 0){
				return ultimateFiestaRounds(round);  // go onto the next round to reach base cases since computer character is defeated

			}

		// USER SELECTED HEAL
		} else if (decision == 2){
			this.playerOne.heal(this.characters.length); // call heal method and update user current HP

		// USER SELECTED FORFEIT
		} else {
			System.out.println("Forfeiting game...\n"); //print what is happening
			return ""; // end round recursive call since user abandoned the match
		}

		// =============
		// COMPUTER TURN 
		// =============

		// Computer chooses option using the "calculateBestMove" method
		System.out.println("It is now "+this.playerTwo.getName()+"'s turn."); 
		decision = this.playerTwo.calculateBestMove(this.playerOne);

		// COMPUTER SELECTED ATTACK
		if (decision==1){

			this.playerTwo.attack(this.playerOne); // call attack method

			// if the user has HP less than or equal to 0, computer has won
			if (this.playerOne.getCurrHp() <= 0){
				return ultimateFiestaRounds(round);  // exit the round recursive call since the user is defeated

			}

		// COMPUTER SELECTED HEAL
		} else if (decision == 2){

			this.playerTwo.heal(this.characters.length); // call heal method and update computer current HP
		}

		// Fiesta Mode

		// We introduce a new game mechanic where at the end of each round, characters are affected by the following events
		// Each option is selected based on a random number

		// Create random variables 
		Random randomNum = new Random();
		double probability = randomNum.nextDouble();

		// USER +3 HP (20% CHANCE)
		if (probability > 0.8){

			// increase the current hp of players by 3
			this.playerOne.setCurrHp(this.playerOne.getCurrHp()+3);

			// if the new hp exceeds the maximum HP, we set the limit as the maximum hp
			if(this.playerOne.getCurrHp() > this.playerOne.getMaxHp()){
				this.playerOne.setCurrHp(this.playerOne.getMaxHp());
			}

			// print what is happening and the updated stats
			System.out.println("---- Fiesta Alert!!! ---\nDude, you are not you when you are hungry. Have a Snickers. You win 3 hp!!!");
			System.out.println(this.playerOne.getName()+" has now "+this.playerOne.getCurrHp()+" hp.");

		// PLAYERS -3 HP (20% CHANCE)
		} else if(probability > 0.6){

			// decrease the current hp of players by 3
			this.playerOne.setCurrHp(this.playerOne.getCurrHp()-3);
			this.playerTwo.setCurrHp(this.playerTwo.getCurrHp()-3);

			// if their new hp if less than or equal to 0, we set the lower limit as 0
			if(this.playerOne.getCurrHp() <= 0){
				this.playerOne.setCurrHp(0);
			}

			if(this.playerTwo.getCurrHp() <= 0){
				this.playerTwo.setCurrHp(0);
			}

			// print what is happening and the updated stats
			System.out.println("---- Fiesta Alert!!! ---\nWhat a rainy day, right? Even if it isn't, every player looses 3 hp!!!");
			System.out.println(this.playerOne.getName()+" has now "+this.playerOne.getCurrHp()+" hp.");
			System.out.println(this.playerTwo.getName()+" has now "+this.playerTwo.getCurrHp()+" hp.");

		// USER'S ATTACK +1 (15% CHANCE)
		} else if(probability > 0.45){

			// print what is happening and the updated stats
			System.out.println("---- Rare Fiesta Alert!!! ---\nThe Mario Brothers have decided to boost you up.\nYou get one extra attack point!");
			this.playerOne.setAttack(this.playerOne.getAttack()+1);
			System.out.println("You have now "+this.playerOne.getAttack()+" attack points.");


		// PLAYERS +6 HP (10% CHANCE)
		} else if (probability > 0.35){

			// increase the current hp of players by 6 
			this.playerOne.setCurrHp(this.playerOne.getCurrHp()+6);
			this.playerTwo.setCurrHp(this.playerTwo.getCurrHp()+6);

			// if the new hp exceeds the maximum HP, we set the limit as the maximum hp
			if(this.playerOne.getCurrHp() > this.playerOne.getMaxHp()){
				this.playerOne.setCurrHp(this.playerOne.getMaxHp());
			}

			if(this.playerTwo.getCurrHp() > this.playerTwo.getMaxHp()){
				this.playerTwo.setCurrHp(this.playerTwo.getMaxHp());
			}

			// print what is happening and the updated stats
			System.out.println("---- Mega Fiesta Alert!!! ---\nSanta Claus has come to bless everyone. Every player wins 6 hp!!!");
			System.out.println(this.playerOne.getName()+" has now "+this.playerOne.getCurrHp()+" hp.");
			System.out.println(this.playerTwo.getName()+" has now "+this.playerTwo.getCurrHp()+" hp.");


		// PLAYERS HP GETS SWAPPED (10% CHANCE)
		} else if (probability > 0.25){

			// print what is happening and the updated stats
			System.out.println("---- Mega Fiesta Alert!!! ---\nWhat if we change things a little?\nBoth players swap current HP!");
			// the current hp of of players gets swapped
			int currHP1 = this.playerOne.getCurrHp();
			this.playerOne.setCurrHp(this.playerTwo.getCurrHp());
			this.playerTwo.setCurrHp(currHP1);
			System.out.println(this.playerOne.getName()+" has now "+this.playerOne.getCurrHp()+" hp.");
			System.out.println(this.playerTwo.getName()+" has now "+this.playerTwo.getCurrHp()+" hp.");


		// USER -1 DEFENSE POINTS (7% CHANCE)
		} else if (probability > 0.18){

			// print what is happening and the updated stats
			System.out.println("---- Ultra Fiesta Alert!!! ---\nAre you feeling sick? Maybe its the cold weather.\nYou lose one defense point.");
			this.playerOne.setDefense(this.playerOne.getDefense()-1);
			System.out.println("You have now "+this.playerOne.getDefense()+" defense points.");
		
		// THE USER'S HP GETS HEALED ALL THE WAY OR OPPONENT WINS +1 DEFENSE (18% OR 5%)	
		} else if (probability > 0){

			if(this.playerOne.getCurrHp()<4){

				// the current hp of user increases back to its maximu
				System.out.println("---- Legendary Fiesta Alert!!! ---\nA miracle has happened. You get all your HP back.");
				this.playerOne.setCurrHp(this.playerOne.getMaxHp());
				System.out.println(this.playerOne.getName()+" has now "+this.playerOne.getCurrHp()+" hp.");

			} else{

				// print what is happening and the updated stats
				System.out.println("---- Ultra Fiesta Alert!!! ---\nYour opponent has stealed Captain America's shield!\nOpponent wins one defense points.");
				this.playerTwo.setDefense(this.playerTwo.getDefense()+1);
				System.out.println("Opponent has now "+this.playerTwo.getDefense()+" defense points.");
			}
		}

		// recursive call for the next round of the battle, until one of the characters is defeated
		return ultimateFiestaRounds(round+1); 

	}

	// TODO: Implement playRecursively() - DO NOT MODIFY METHOD NAME, MUST REMAIN PRIVATE, YOU MAY MODIFY RETURN & PARAMETERS AS NEEDED
	private String playRecursively(int maxRounds, int round, boolean firstRun) {
		
		Random random = new Random();

		// computers select their character only on the first iteration of the round loop
		if (firstRun){

			// the indexes are reassigned depending in the choice of each computer player 
			int choiceP1 = random.nextInt(this.characters.length);
			int choiceP2 = random.nextInt(this.characters.length);
			
			// they cannot choose the same character
			while (choiceP1 == choiceP2){
				choiceP2 = random.nextInt(this.characters.length); // if they do, the second player selects another one
			}

			// we set the character attributes of the players as the character they chose
			this.playerOne = this.characters[choiceP1];
			this.playerTwo = this.characters[choiceP2];

			// reset stats for players
			this.playerOne.resetStats();
			this.playerTwo.resetStats();

			firstRun = false; // this condition is set to false so this body of code only executes on the first iteration


		// since the first conditional is only true on the first iteration, the computer does not selects another pokemon when we call recursively
		} else {

			round++; 

			// Base Cases for Ending Recursion

			if (playerOne.getCurrHp() <= 0){ // if player one is defeated
				return playerTwo.getName(); // return the name of the winner, player 2
			}

			if (playerTwo.getCurrHp() <= 0){ // if player two is defeated
				return playerOne.getName(); // return the name of the winner, player 1
			}

			if (maxRounds==0){ // if the max number of rounds is reached, we end the recursion
				System.out.println("The maximum number of rounds has been exceeded. The result is a tie.\n");
				return "tie";
			}

			// priint info of the round and updated stats for each player 
			System.out.println("\nGame ready! Let's start.\n--- Round "+round+" ---");
			System.out.println("PLayer One: "+playerOne.getName()+" | HP: "+playerOne.getCurrHp()+" | Attack: "+playerOne.getAttack()+" | Defense: "+playerOne.getDefense());
			System.out.println("Player Two: "+playerTwo.getName()+" | HP: "+playerTwo.getCurrHp()+" | Attack: "+playerTwo.getAttack()+" | Defense: "+playerTwo.getDefense());

			// ==============
			// Player 1 Turn
			// ==============

			// player one decides its actions randomly
			Random randomInt = new Random();
			int decision = randomInt.nextInt(2)+1;

 			// PLAYER 1 SELECTED ATTACK
			if (decision==1){

				this.playerOne.attack(this.playerTwo); // call attack method

				// if the second player has HP less than or equal to 0, player 1 has won
				if (this.playerTwo.getCurrHp() <= 0){ 

					System.out.println(playerOne.getName()+" won! Exiting to main menu...\n"); // message printed 
					return playRecursively(maxRounds-1, round, firstRun); // go onto the next recursive call to reach base cases since player two's character is defeated

				}
 
			// PLAYER 1 SELECTED HEAL
			} else if (decision == 2){
				this.playerOne.heal(this.characters.length); // call heal method and update player 1 current HP
			}

			// ==============
			// Player 2 Turn
			// ==============

			// player two decides its actions by calling the "calculateBestMove" method
			System.out.println("It is now "+this.playerTwo.getName()+"'s turn.");
			decision = playerTwo.calculateBestMove(playerOne);

			// PLAYER 2 SELECTED ATTACK
			if (decision==1){

				this.playerTwo.attack(this.playerOne); // call attack method

				// if the first player has HP less than or equal to 0, player 1 has won
				if (playerOne.getCurrHp() <= 0){ 

					System.out.println(playerTwo.getName()+" won! Exiting to main menu...\n"); // message printed 
					return playRecursively(maxRounds-1, round, firstRun); // go onto the next recursive call to reach base cases since player one's character is defeated

				}

			// PLAYER 2 SELECTED HEAL
			} else if (decision == 2){
				playerTwo.heal(this.characters.length); // call heal method and update player 2 current HP
			}

		}

		//RecursiveCall
		return playRecursively(maxRounds-1,round,false);
	
	}

	// TODO: Implement selectCharacter() - DO NOT MODIFY METHOD NAME, MUST REMAIN PRIVATE, YOU MAY MODIFY RETURN & PARAMETERS AS NEEDED
	private int selectCharacter() {

		// print the information of each character with labels to identify what each number represents

		for (int row = 0; row<this.characters.length; row++){
			System.out.print((row+1)+ ". " + this.characters[row].getName()+ " | "); // prints only the names of the character

			for (int col = 0; col<4; col++){ // prints the stats of the characters

				this.characters[row].resetStats();

				if (col == 0){
					System.out.print("Current HP: "+this.characters[row].getCurrHp()+" | ");
				} else if (col == 1) {
					System.out.print("Max HP: "+this.characters[row].getMaxHp()+" | ");
				} else if (col == 2) {
					System.out.print("Attack: "+this.characters[row].getAttack()+" | ");
				} else if (col == 3) {
					System.out.print("Defense: "+this.characters[row].getDefense()+" | ");
				}
			}

			System.out.println();

		}

		// asks the player to choose a character from the ones printed
		System.out.println("\nPlease choose your starter character! Enter the number for the character you want:");
		int decision = inputValidator();

		// if the option is less than 1 or greater than the number of characters, asks again
		while (decision<1 || decision > this.characters.length){  
			System.out.println("Sorry. That is not an option available. Please try again.");  // if not, it asks the user to select another option and restart the loop
			decision = inputValidator();
		}

		return decision - 1; // return the index of the character, not the number the user inputted

	
  	}

	// TODO: Implement any additional methods as needed for game logic.

  	// ====================================
  	// METHOD TO CHECK THAT INPUT IS VALID
  	// ====================================

	public int inputValidator(){

		int input = 0;

		try {

			// scan the user's answer to check if it is an integer
			input = this.sc.nextInt();
			this.sc.nextLine();

		} catch (InputMismatchException e){ // if the answer is not an integer, it asks for a new input until user inputs an integer

			System.out.println("Sorry. That is not an option available. Please try again.");
			this.sc.nextLine();
			return inputValidator();
		}

		return input; // return the valid input which is an integer
		
	}

	// ========================================
	// RECURSIVE METHOD FOR PLAYER BATTLE ROUND
	// ========================================

	public void rounds(int round, int difficulty, boolean singlePlayer){


		// Creating Random Variables 
		Random randomInt = new Random();
		int random = randomInt.nextInt(2)+1; // computer chooses randomly between 1 and 2, never 3 because it cannot forfeit

		// ========
		// P1 TURN
		// ========

		// Ask player 1 (or user in the case of one player match) what does he wants to do 
		// prints updated round number and stats before each round begins

		System.out.println("\nGame ready! Let's start.\n--- Round "+round+" ---");
		System.out.println("PLayer One: "+this.playerOne.getName()+" | HP: "+this.playerOne.getCurrHp()+" | Attack: "+this.playerOne.getAttack()+" | Defense: "+this.playerOne.getDefense());
		System.out.println("Player Two: "+this.playerTwo.getName()+" | HP: "+this.playerTwo.getCurrHp()+" | Attack: "+this.playerTwo.getAttack()+" | Defense: "+this.playerTwo.getDefense());
		System.out.println(this.playerOne.getName()+"'s turn. What would you like to do? \n1.Attack \n2.Heal \n3.Forfeit Game");
		int decision = inputValidator();

		// check if the option select is valid
		while (decision<1 || decision >3){
			System.out.println("Sorry. That is not an option available. Please try again.");
			decision = inputValidator(); // if not, ask user/player 1 to select another option
		} 
 
 		// USER/PLAYER 1 SELECTED ATTACK
		if (decision==1){

			this.playerOne.attack(this.playerTwo); // call attack method

			// if the computer/second player has HP less than or equal to 0, user/player 1 has won
			if (this.playerTwo.getCurrHp() <= 0 && !singlePlayer){ 

				System.out.println(this.playerOne.getName()+" won! Exiting to main menu...\n"); // message printed in the case of a two player battle
				return; // exit the round recursive call since player two's character is defeated

			} else if (this.playerTwo.getCurrHp() <= 0 && singlePlayer){
				System.out.println("You won! Exiting to main menu...\n"); // message printed in the case of a single player battle
				return;  // exit the round recursive call since computer character is defeated

			}

		// USER/PLAYER 1 SELECTED HEAL
		} else if (decision == 2){
			this.playerOne.heal(this.characters.length); // call heal method and update user/player 1 current HP

		// USER/PLAYER 1 SELECTED FORFEIT
		} else {
			System.out.println("Forfeiting game...\n"); //print what is happening
			return; // end round recursive call since user/player 1 abandoned the match
		}

		// ========
		// P2 TURN 
		// ========

		System.out.println("It is now "+this.playerTwo.getName()+"'s turn."); 

		// check if we are playing a single player battle 
		if (singlePlayer){

			// if it is, depending on the difficulty the user selected, the computer chooses its action randomly or by calling the "calculateBestMove" method
			if (difficulty == 1){
				decision = random;
			} else {
				this.playerTwo.calculateBestMove(this.playerOne);
			}

		// if we are not playing a single player battle, we ask second player to choose its following action
		} else {

			System.out.println(" What would you like to do? \n1.Attack \n2.Heal \n3.Forfeit Game");
			decision = inputValidator();

			while (decision<1 || decision >3){ // check if option entered is valid
				System.out.println("Sorry. That is not an option available. Please try again.");
				decision = inputValidator(); // if not, we ask player 2 to choose again
			} 
		}

		// COMPUTER/PLAYER 2 SELECTED ATTACK
		if (decision==1){

			this.playerTwo.attack(this.playerOne); // call attack method

			// if the user/player 1 has HP less than or equal to 0, computer/ player 2 has won
			if (this.playerOne.getCurrHp() <= 0 && !singlePlayer){

				System.out.println(this.playerTwo.getName()+" won! Exiting to main menu...\n"); // message printed in the case of a two player battle
				return; // exit the round recursive call since player one's pokemon is defeated

			} else if (this.playerOne.getCurrHp() <= 0 && singlePlayer){

				System.out.println("You have been defeated. Exiting to main menu...\n"); // message printed in the case of a single player battle
				return; // exit the round recursive call since user's character is defeated
				
			}

		// COMPUTER/PLAYER 2 SELECTED HEAL
		} else if (decision == 2){

			this.playerTwo.heal(this.characters.length); // call heal method and update computer/player 2 current HP

		// PLAYER 2 SELECTED FORFEIT (THE COMPUTER IS NOT ALLOWED TO CHOOSE THIS OPTION)
		} else {

			System.out.println("Forfeiting game...\n"); //print what is happening
			return; // end round recursive call since player 2 abandoned the match
		}

		// recursive call for the next round of the battle, until one of the characters is defeated
		rounds(round+1,difficulty, singlePlayer); 

	}

	// ========================================================
	// METHOD TO INTERNALLY ACCESS THE RECURSIVE BATTLE OPTION
	// ========================================================
	
	public void accessingRecursiveBattle(){

		//store the winner as an integer
		String winner = playRecursively(100,1,true);

	}
}