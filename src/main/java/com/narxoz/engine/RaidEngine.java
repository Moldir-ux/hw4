package com.narxoz.engine;

import com.narxoz.composite.CombatNode;
import java.util.Random;

public class RaidEngine {

    private Random random = new Random();

    public void setRandomSeed(long seed) {
        random = new Random(seed);
    }

    public void runRaid(CombatNode teamA, CombatNode teamB) {

        int round = 1;

        while (teamA.isAlive() && teamB.isAlive()) {

            System.out.println("Round " + round);

            teamB.takeDamage(teamA.getAttackPower());
            teamA.takeDamage(teamB.getAttackPower());

            round++;
        }

        if (teamA.isAlive()) {
            System.out.println("Team A wins!");
        } else {
            System.out.println("Team B wins!");
        }
    }
}