package Pets.Skills;
import Functionality.Utils;

/**
 * Skills
 */
public enum Skills
{
	/**
	 * Rock Throw Skill
	 */
	ROCK_THROW,
	/**
	 * Scissors Poke Skill
	 */
	SCISSORS_POKE,
	/**
	 * Paper Cut Skill
	 */
	PAPER_CUT,
	/**
	 * Shoot the Moon Skill
	 */
	SHOOT_THE_MOON,
	/**
	 * Reversal Of Fortune Skill
	 */
	REVERSAL_OF_FORTUNE;

	/**
	 * converts skill enum to string
	 * @return string of skill enum
	 */
	@Override
	public String toString()
	{		
		return Utils.convertEnumString(this.name());
	}

}
