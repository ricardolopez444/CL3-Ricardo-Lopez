import java.util.Random;
// DO NOT ADD ANY ADDITIONAL IMPORTS ------
// NOTE: NO USER INPUT LOGIC SHOULD BE HANDLED IN THIS CLASS AT ALL - DO NOT IMPORT SCANNER.

public class Character{
	// TODO: Attributes
	String name;
	int maxHp;
	int currHp;
	int attack;
	int defense;

	int baseAttack;
	int baseDefense;

	// Default Constructor - DO NOT MODIFY
	public Character() {};

	// Constructor that should take in name, maxHp, attack, and defense, and set all attribute value
	// DO NOT MODIFY PARAMETERS
	public Character(String name, int maxHp, int attack, int defense) {
		this.name = name;
		this.maxHp = maxHp;
		this.currHp = maxHp;
		this.attack = attack;
		this.defense = defense;

		this.baseAttack = attack;
		this.baseDefense = defense;
	}

	// Implement all of the following getters for all attributes
	// DO NOT DELETE ANY GETTER - MODIFY RETURN AS NEEDED
	public String getName() {
		return this.name;
	}

	public int getMaxHp() {
		return this.maxHp;
	}

	public int getCurrHp() {
		return this.currHp;
	}

	public int getAttack() {
		return this.attack;
	}

	public int getDefense() {
		return this.defense;
	}

	// Implement all of the following setters for all attributes
	// DO NOT DELETE ANY SETTER - MODIFY RETURN & PARAMETERS AS NEEDED
	public void setName(String name) {
		this.name = name;
	}

	public void setMaxHp(int maxHp) {
		this.maxHp = maxHp;
	}

	public void setCurrHp(int currHp) {
		this.currHp = currHp;
	}

	public void setAttack(int attack) {
		this.attack = attack;
	}

	public void setDefense(int defense) {
		this.defense = defense;
	}

	// TODO: Implement heal() - DO NOT MODIFY METHOD HEADER.
	public void heal(int numCharacters) {

		// check if the player wants to heal when it has all its HP
		if (this.currHp == this.maxHp){
			System.out.println(this.name+" has healed by 0.\n"); // if that's the case, we print message since it cannot heal by nothing
			return; // exit method
		}

		// calculate the amount healed using the formula below with random variables
		Random randomNum = new Random();
		int randomInt = randomNum.nextInt(numCharacters) + 1;
		int amountHealed = 4 + (randomInt % 3);

		// print how much it will heal
		System.out.println(this.name+" has healed by "+amountHealed);

		// calculate the new hp and check if it surpasses the max hp of the character
		int newHP = this.currHp + amountHealed;

		if (newHP > this.maxHp){
			System.out.println(this.name+"'s HP was restored. "+this.name+" has now "+this.maxHp+".\n"); 
			this.currHp = this.maxHp; // if it does, set the current HP as the max HP
		} else {
			System.out.println(this.name+" has now "+newHP+".\n"); // if it doesn't, just add the amount healed to the current HP
			this.currHp += amountHealed;
		}
	
		
	}

	// TODO: Implement attack() - DO NOT MODIFY METHOD HEADER.
	public void attack(Character opponent) {

		// calculate the new HP of the player that is defending
		int newHP = opponent.getCurrHp() - (this.attack - opponent.getDefense());
		opponent.setCurrHp(newHP); // set the current HP value to the one calculated

		// check if the character's HP is less than or equal to 0

		if (opponent.getCurrHp() < 0) {
			opponent.setCurrHp(0); // if it is, change the value to print 0 as the minimum HP
		}

		// print what is happening with attacking and defending stats
		System.out.println(this.name+" has attacked "+opponent.getName()+" with an attack strength of "+this.attack+".");
		System.out.println(opponent.getName()+" has defended by "+opponent.getDefense()+".");
		System.out.println(opponent.getName()+" has now "+ opponent.getCurrHp()+".\n");

	}

	// TODO: Implement calculateBestMove() - DO NOT MODIFY METHOD NAME. YOU MAY MODIFY THE METHOD RETURN & PARAMETERS AS NEEDED
	public int calculateBestMove(Character opponent) {

		// Introducing Randomness

		Random randomDouble = new Random();
		double probability = randomDouble.nextDouble();


		// Computer Decision Logic | Attack = 1 and Heal = 2

		if ((this.attack - opponent.getDefense()) >= opponent.getCurrHp()){
			return 1;
		} else if (this.currHp <= (opponent.getAttack() - this.defense)){
			return 2;
		} else if(this.currHp >= (this.maxHp - 5)){
			return 1;
		} else if (this.currHp >= opponent.getCurrHp()){
			return 1;
		} else if (Math.abs(this.currHp - opponent.getCurrHp()) <= 5){

			if (probability < 0.6){
				return 1;
			} else {
				return 2;
			}

		} else {
			return 2;
		}
		
	}

	// Default toString() method already implemented. You may modify if you'd like, or leave it as is.
	// DO NOT DELETE
	@Override
    public String toString() {
        return this.name + ", HP=" + this.currHp + ", Attack=" + this.attack + ", Defense=" + this.defense;
    }

    // TODO: Implement any additional methods as needed for character logic.

    // =================================================================
    // METHOD TO RESET THE HP FOR CHARACTERS BEFORE BEGINNING EACH MATCH
    // =================================================================

    public void resetStats(){

    	//Restore the character's stats to normal
    	this.currHp = this.maxHp;
    	this.attack = this.baseAttack;
    	this.defense = this.baseDefense;

    }
}