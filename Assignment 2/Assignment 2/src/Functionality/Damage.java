package Functionality;

/**
* Class to store damage once it has been calculated
* Can be used to store damage for all pets for all rounds by game controlling classes.
*/

import java.util.ArrayList;

/**
 * Handles Damage
 */
public enum Damage
{
	/**
	 * Only one Instance of class
	 */
	INSTANCE; //

	private double randomDamage;
	private double conditionalDamage;

	/**
	 * gets random damage value
	 * @return random damage value
	 */
	public double getRandomDamage()
	{
		return randomDamage;
	}

	/**
	 * sets random damage value
	 * @param randomDamage random damage value
	 */
	public void setRandomDamage(double randomDamage)
	{
		this.randomDamage = randomDamage;
	}

	/**
	 * gets conditional damage vlaue
	 * @return conditional damage value
	 */
	public double getConditionalDamage()
	{
		return conditionalDamage;
	}

	/**
	 * sets conditional damage value
	 * @param conditionalDamage conditional damage value
	 */
	public void setConditionalDamage(double conditionalDamage)
	{
		this.conditionalDamage = conditionalDamage;
	}

	/**
	 * calculates total damage
	 * @return total damage
	 */
	public double calculateTotalDamage()
	{
		return randomDamage + conditionalDamage;
	}
}
