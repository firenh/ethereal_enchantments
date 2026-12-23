package aetherales.etherealenchantments.impl;

import aetherales.etherealenchantments.mixin.BowItemInvoker;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.ArrowItem;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

public class BlitzImpl {
    final static int ACTIVATION_TIME = 20 * 5;
    final static int[] INTERVALS = new int[]{20, 14, 8, 1};

    public static void onUseTick(int blitzLevel, Level level, LivingEntity livingEntity, ItemStack itemStack, int ticksRemaining) {
        if (itemStack.getItem() instanceof BowItem bowItem) {
            int useTime = bowItem.getUseDuration(itemStack, livingEntity) - ticksRemaining;
            int blitzTime = useTime - ACTIVATION_TIME;

            if (blitzTime < 0) return;

            if (blitzTime % getInterval(blitzLevel) == 0) {
                ItemStack projectile = livingEntity.getProjectile(itemStack);
                if (projectile.count() <= 1) return;

                ((BowItemInvoker) bowItem).ethereal_enchantments$releaseUsing(itemStack, level, livingEntity, ticksRemaining);
            }
        }
    }

    private static int getInterval(int blitzLevel) {
        if (blitzLevel > 0 && blitzLevel <= 4) {
            return INTERVALS[blitzLevel - 1];
        }

        return 1;
    }
}
