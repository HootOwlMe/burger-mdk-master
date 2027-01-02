package net.hootowlme.burgermod.entity.ai;

import net.hootowlme.burgermod.entity.custom.LivingBurgerEntity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;

public class LivingBurgerAttackGoal extends MeleeAttackGoal {

    private final LivingBurgerEntity entity;

    public LivingBurgerAttackGoal(PathfinderMob pMob, double pSpeedModifier, boolean pFollowingTargetEvenIfNotSeen) {
        super(pMob, pSpeedModifier, pFollowingTargetEvenIfNotSeen);
        entity = ((LivingBurgerEntity) pMob);
    }

    @Override
    protected int getAttackInterval() {
        return this.adjustedTickDelay(24);
    }

    @Override
    protected void checkAndPerformAttack(LivingEntity pEnemy) {
        // Drive the attack animation state: wind up during the last 12 ticks
        // before the hit lands, and clear it when the target is out of reach.
        if (canPerformAttack(pEnemy) && getTicksUntilNextAttack() <= 12) {
            entity.setAttacking(true);
        } else if (!canPerformAttack(pEnemy)) {
            entity.setAttacking(false);
            entity.attackAnimationTimeout = 0;
        }
        super.checkAndPerformAttack(pEnemy);
    }

    @Override
    public void stop() {
        entity.setAttacking(false);
        super.stop();
    }
}
