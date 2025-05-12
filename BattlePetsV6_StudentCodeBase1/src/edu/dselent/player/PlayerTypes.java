package edu.dselent.player;

import edu.dselent.utils.Utils;

public enum PlayerTypes
{
	HUMAN,
	COMPUTER,
	DEFAULT_POWER,
	DEFAULT_SPEED,
	DEFAULT_INTELLIGENCE,
	THAT_GROUP_IN_THE_BACK;
	
	@Override
	public String toString()
	{		
		return Utils.convertEnumString(this.name());
	}
}
