package net.kenji.epic_colonies.mixins.compat.efn;

import com.hm.efn.gameasset.EFNStyles;
import com.hm.efn.gameasset.animations.EFNBroadBladeAnimations;
import com.hm.efn.gameasset.animations.EFNSkillAnimations;
import com.hm.efn.skill.guard.EFNParryingSkill;
import net.kenji.epic_colonies.gameasset.EpicColoniesWeaponCategory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import yesman.epicfight.gameasset.Animations;
import yesman.epicfight.skill.guard.GuardSkill;

import java.util.List;

@Mixin(value = EFNParryingSkill.class, remap = false)
public class EFNParryingSkillMixin {


    @Inject(method = "createActiveGuardBuilder", at = @At("RETURN"))
    private static void addExtraGuardSkills(CallbackInfoReturnable<GuardSkill.Builder> cir) {
        GuardSkill.Builder builder = cir.getReturnValue();
        if (builder == null) return;

        for (EpicColoniesWeaponCategory category : EpicColoniesWeaponCategory.values()) {
            if (category.hasGuardHit()) {
                if(category != EpicColoniesWeaponCategory.EFN_BROADBLADE)
                    builder.addAdvancedGuardMotion(category, (cap, patch) -> List.of(EFNSkillAnimations.EFN_GUARD_ACTIVE_HIT1, EFNSkillAnimations.EFN_GUARD_ACTIVE_HIT2, EFNSkillAnimations.EFN_GUARD_ACTIVE_HIT3));
                else {
                    builder.addGuardMotion(category, (cap, patch) -> cap.getStyle(patch) == EFNStyles.BOARD_BLADE ? EFNBroadBladeAnimations.BROADBLADE_GUARD_HIT : Animations.LONGSWORD_GUARD_HIT);
                }
            }
        }
    }

}
