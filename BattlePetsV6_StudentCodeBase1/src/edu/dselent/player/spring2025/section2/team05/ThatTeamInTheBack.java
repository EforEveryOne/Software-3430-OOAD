package edu.dselent.player.spring2025.section2.team05;

import edu.dselent.player.PetInstance;
import edu.dselent.settings.PlayerSettings;
import edu.dselent.skill.Skills;

import java.util.Set;

//Type we are going to use:

public class ThatTeamInTheBack extends PetInstance {
    public ThatTeamInTheBack(int playableUid, PlayerSettings playerSettings) {
        super(playableUid, playerSettings);
    }

    @Override
    public void update(Object event) {

    }

    @Override
    public Set<Skills> getSkillSet() {
        return super.getSkillSet();
    }

    @Override
    public Skills chooseSkill() {
        Skills chosenSkill = null;
        return chosenSkill;
    }
}
