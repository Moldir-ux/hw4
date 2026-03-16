package com.narxoz.composite;
import java.util.ArrayList;
import java.util.List;

public class RaidGroup implements CombatNode {

    private List<CombatNode> nodes = new ArrayList<>();

    public void add(CombatNode node) {
        nodes.add(node);
    }

    @Override
    public int getAttackPower() {
        int total = 0;
        for (CombatNode node : nodes) {
            if (node.isAlive()) {
                total += node.getAttackPower();
            }
        }
        return total;
    }

    @Override
    public void takeDamage(int amount) {
        for (CombatNode node : nodes) {
            if (node.isAlive()) {
                node.takeDamage(amount / nodes.size());
            }
        }
    }

    @Override
    public boolean isAlive() {
        for (CombatNode node : nodes) {
            if (node.isAlive()) return true;
        }
        return false;
    }

    @Override
    public void printTree(String indent) {
        System.out.println(indent + "RaidGroup:");
        for (CombatNode node : nodes) {
            node.printTree(indent + "  ");
        }
    }
}