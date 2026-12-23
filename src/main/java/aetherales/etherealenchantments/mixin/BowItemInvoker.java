package aetherales.etherealenchantments.mixin;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(BowItem.class)
public interface BowItemInvoker {
    @Invoker("releaseUsing")
    public boolean ethereal_enchantments$releaseUsing(final ItemStack itemStack, final Level level, final LivingEntity entity, final int remainingTime);
}
