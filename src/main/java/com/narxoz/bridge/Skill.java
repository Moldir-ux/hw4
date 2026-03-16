package com.narxoz.bridge;
import com.narxoz.composite.CombatNode;

public abstract class Skill {

    protected EffectImplementor effect;
    protected int baseDamage;

    public Skill(EffectImplementor effect, int baseDamage) {
        this.effect = effect;
        this.baseDamage = baseDamage;
    }

    public abstract void use(CombatNode target);
}