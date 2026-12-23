package aetherales.etherealenchantments.mixin;

import aetherales.etherealenchantments.EtherealEnchantments;
import aetherales.etherealenchantments.impl.BlitzImpl;
import aetherales.etherealenchantments.impl.DiscordImpl;
import aetherales.etherealenchantments.registry.EEEnchantments;
import aetherales.etherealenchantments.util.EnchantmentUtil;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Item.class)
public class ItemMixin {
    @Inject(method = "onUseTick", at = @At("RETURN"))
    public void onUseTick(Level level, LivingEntity livingEntity, ItemStack itemStack, int ticksRemaining, CallbackInfo ci) {
        if (itemStack.is(Items.BOW)) {
            ItemEnchantments enchantments = itemStack.getEnchantments();
            int blitzLevel = EnchantmentUtil.getLevel(EEEnchantments.BLITZ.identifier(), enchantments);
            if (blitzLevel > 0) {
                BlitzImpl.onUseTick(blitzLevel, level, livingEntity, itemStack, ticksRemaining);
            }
        }
    }
}
