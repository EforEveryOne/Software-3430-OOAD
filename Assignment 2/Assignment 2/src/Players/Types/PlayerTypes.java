package Players.Types;
import Functionality.Utils;

/**
 * Player Types
 */
public enum PlayerTypes
{
	/**
	 * Human Player
	 */
	HUMAN,
	/**
	 * Computer Player
	 */
	COMPUTER;

	/**
	 * Converts the enum of the type to a string
	 * @return string of enum type
	 */
	@Override
	public String toString()
	{		
		return Utils.convertEnumString(this.name());
	}
}
