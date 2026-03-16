package com.narxoz.bridge;

public class ShadowEffect implements EffectImplementor {
    public int applyEffect(int baseDamage){
        return baseDamage + 8;
    }
}
