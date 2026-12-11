package net.kenji.epic_colonies.mixins;

import com.hm.efn.skill.guard.EFNParryingSkill;
import net.kenji.epic_colonies.gameasset.EpicColoniesWeaponCategory;
import org.jline.utils.Log;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import yesman.epicfight.skill.guard.GuardSkill;

@Mixin(value = GuardSkill.class, remap = false)
public class GuardSkillMixin {


    @Inject(method = "createGuardBuilder", at = @At("RETURN"))
    private static void addExtraGuardSkills(CallbackInfoReturnable<GuardSkill.Builder> cir) {
        GuardSkill.Builder builder = cir.getReturnValue();
        if (builder == null) return;

        for (EpicColoniesWeaponCategory category : EpicColoniesWeaponCategory.values()) {
            if (category.hasGuardHit()) {
                builder.addGuardMotion(category, (cap, patch) -> category.getGuardHitAnim());
            }
        }
    }

}
