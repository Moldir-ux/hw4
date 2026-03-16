package com.narxoz.bridge;
public class FireEffect implements EffectImplementor {

    public int applyEffect(int baseDamage) {
        return baseDamage + 10;
    }
}
