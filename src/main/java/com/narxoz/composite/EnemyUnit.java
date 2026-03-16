package com.narxoz.composite;
public class EnemyUnit implements CombatNode {

    private String name;
    private int health;
    private int attack;

    public EnemyUnit(String name, int health, int attack) {
        this.name = name;
        this.health = health;
        this.attack = attack;
    }

    @Override
    public int getAttackPower() {
        return isAlive() ? attack : 0;
    }

    @Override
    public void takeDamage(int amount) {
        health -= amount;
    }

    @Override
    public boolean isAlive() {
        return health > 0;
    }

    @Override
    public void printTree(String indent) {
        System.out.println(indent + "Enemy: " + name + " HP=" + health);
    }
}
