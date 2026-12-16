package infrared.fortuna.mixin;

import infrared.fortuna.Fortuna;
import net.minecraft.world.level.levelgen.material.MaterialRuleContext;
import net.minecraft.world.level.levelgen.material.rule.OreVeinRule;
import net.minecraft.world.level.levelgen.material.rule.RuleEvaluator;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(OreVeinRule.class)
public class OreVeinRuleMixin
{
    @Inject(method = "compile", at = @At("HEAD"), cancellable = true)
    private void fortuna$disableOreVeins(MaterialRuleContext context, CallbackInfoReturnable<RuleEvaluator> cir)
    {
        if (Fortuna.disableVanillaOreVeins)
            cir.setReturnValue((x, y, z) -> null);
    }
}
