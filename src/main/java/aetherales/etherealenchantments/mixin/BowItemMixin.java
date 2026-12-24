package aetherales.etherealenchantments.mixin;

import aetherales.etherealenchantments.impl.BlitzImpl;
import aetherales.etherealenchantments.impl.PrecisionImpl;
import aetherales.etherealenchantments.registry.EEEnchantments;
import aetherales.etherealenchantments.util.EnchantmentUtil;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(BowItem.class)
public abstract class BowItemMixin {
    @ModifyArgs(method = "releaseUsing", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/BowItem;shoot(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;Ljava/util/List;FFZLnet/minecraft/world/entity/LivingEntity;)V"))
    public void releaseUsing(Args args) {
        ItemStack itemStack = args.get(3);

        ItemEnchantments enchantments = itemStack.getEnchantments();
        int precisionLevel = EnchantmentUtil.getLevel(EEEnchantments.PRECISION.identifier(), enchantments);

        if (precisionLevel > 0) {
            PrecisionImpl.precisionImpl(precisionLevel, args);
        }
    }
}
