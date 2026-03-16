package com.narxoz.bridge;

import com.narxoz.composite.CombatNode;

public class SingleTargetSkill extends Skill{
        public SingleTargetSkill(EffectImplementor effect, int baseDamage) {
            super(effect, baseDamage);
        }

        @Override
        public void use(CombatNode target) {
            int damage = effect.applyEffect(baseDamage);
            target.takeDamage(damage);
        }
}
