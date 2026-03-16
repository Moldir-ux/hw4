package com.narxoz;

import com.narxoz.bridge.FireEffect;
import com.narxoz.bridge.SingleTargetSkill;
import com.narxoz.bridge.Skill;
import com.narxoz.composite.EnemyUnit;
import com.narxoz.composite.HeroUnit;
import com.narxoz.composite.PartyComposite;
import com.narxoz.composite.RaidGroup;
import com.narxoz.engine.RaidEngine;

public class Main {

    public static void main(String[] args) {

        HeroUnit hero1 = new HeroUnit("Warrior",100,20);
        HeroUnit hero2 = new HeroUnit("Mage",80,25);

        EnemyUnit enemy1 = new EnemyUnit("Goblin",60,10);
        EnemyUnit enemy2 = new EnemyUnit("Orc",90,15);

        PartyComposite party = new PartyComposite();
        party.add(hero1);
        party.add(hero2);

        RaidGroup raid = new RaidGroup();
        raid.add(party);
        raid.add(enemy1);
        raid.add(enemy2);

        Skill fireSkill = new SingleTargetSkill(new FireEffect(),30);

        fireSkill.use(enemy1);

        RaidEngine engine = new RaidEngine();
        engine.runRaid(party, raid);
    }
}