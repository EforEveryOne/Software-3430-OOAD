package Functionality;

/**
* Class to store damage once it has been calculated
* Can be used to store damage for all pets for all rounds by game controlling classes.
*/
public enum Damage
{
	INSTANCE; //

	//Int values to store damage dealt by each individual pet
	private double petOneDamage;
	private double petTwoDamage;

	private double randomDamage;
	private double conditionalDamage;

	public double getRandomDamage()
	{
		return randomDamage;
	}

	public void setRandomDamage(double randomDamage)
	{
		this.randomDamage = randomDamage;
	}
	
	public double getConditionalDamage()
	{
		return conditionalDamage;
	}
	
	public void setConditionalDamage(double conditionalDamage)
	{
		this.conditionalDamage = conditionalDamage;
	}

	public double calculateTotalDamage()
	{
		return randomDamage + conditionalDamage;
	}

	public void setPetOneDamage(double petOneDamage)
	{
		this.petOneDamage = petOneDamage;
	}
	public void setPetTwoDamage(double petTwoDamage)
	{
		this.petTwoDamage = petTwoDamage;
	}
}
