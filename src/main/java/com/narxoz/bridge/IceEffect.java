package com.narxoz.bridge;
public class IceEffect implements EffectImplementor {

    public int applyEffect(int baseDamage) {
        return baseDamage + 5;
    }
}