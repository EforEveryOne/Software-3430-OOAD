package Pets.Types;
import Functionality.Utils;

/**
 * Types of pets
 */
public enum PetTypes
{
	/**
	 * Power Type Pet
	 */
	POWER,
	/**
	 * Speed Type Pet
	 */
	SPEED,
	/**
	 * Intelligence Type Pet
	 */
	INTELLIGENCE;

	/**
	 * converts type enum to string
	 * @return string of type enum
	 */
	@Override
	public String toString()
	{		
		return Utils.convertEnumString(this.name());
	}
}
