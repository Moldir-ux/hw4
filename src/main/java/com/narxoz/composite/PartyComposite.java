package com.narxoz.composite;
import java.util.ArrayList;
import java.util.List;

public class PartyComposite implements CombatNode {

    private List<CombatNode> members = new ArrayList<>();

    public void add(CombatNode node) {
        members.add(node);
    }

    @Override
    public int getAttackPower() {
        int total = 0;
        for (CombatNode node : members) {
            if (node.isAlive()) {
                total += node.getAttackPower();
            }
        }
        return total;
    }

    @Override
    public void takeDamage(int amount) {
        for (CombatNode node : members) {
            if (node.isAlive()) {
                node.takeDamage(amount / members.size());
            }
        }
    }

    @Override
    public boolean isAlive() {
        for (CombatNode node : members) {
            if (node.isAlive()) return true;
        }
        return false;
    }

    @Override
    public void printTree(String indent) {
        System.out.println(indent + "Party:");
        for (CombatNode node : members) {
            node.printTree(indent + "  ");
        }
    }
}