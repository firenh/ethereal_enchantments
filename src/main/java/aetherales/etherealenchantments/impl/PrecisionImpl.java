package aetherales.etherealenchantments.impl;

import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

public class PrecisionImpl {
    public static void precisionImpl(int precisionLevel, Args args) {
        args.set(6, 0f);
    }
}
