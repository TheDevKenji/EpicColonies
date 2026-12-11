package net.kenji.epic_colonies.gameasset;

import reascer.wom.gameasset.animations.weapons.AnimsHerrscher;
import reascer.wom.gameasset.animations.weapons.AnimsSatsujin;
import reascer.wom.gameasset.animations.weapons.AnimsSolar;
import yesman.epicfight.api.animation.AnimationManager;
import yesman.epicfight.api.animation.types.StaticAnimation;
import yesman.epicfight.gameasset.Animations;
import yesman.epicfight.world.capabilities.item.WeaponCategory;

import java.util.function.Supplier;

public enum EpicColoniesWeaponCategory implements WeaponCategory {
    DUAL_SWORDS(null, null),
    EFN_CRESCENTMOON(null, () -> Animations.LONGSWORD_GUARD_HIT),
    EFN_BEASTCLAWS(null, () -> Animations.SWORD_DUAL_GUARD_HIT),
    EFN_SCYTH(null, () -> Animations.LONGSWORD_GUARD_HIT),
    EFN_BLOODLUST(null, () -> Animations.LONGSWORD_GUARD_HIT),
    EFN_KUSABIMARU(null, () -> Animations.UCHIGATANA_GUARD_HIT),
    EFN_BROADBLADE(null, () -> Animations.LONGSWORD_GUARD_HIT),
    EFN_SHORTSWORD(null, () -> Animations.SWORD_GUARD_HIT),
    EFN_RUINSGREATSWORD(null, () -> Animations.GREATSWORD_GUARD_HIT),
    EFN_THORNWHEEL(null, () -> Animations.GREATSWORD_GUARD_HIT),
    EFN_MEENLANCE(null, () -> Animations.SPEAR_GUARD_HIT),
    EFN_AETHERIAL_DUSK(null, () -> Animations.SWORD_DUAL_GUARD_HIT),
    EFN_EXSILIUMGLADIUS(null, () -> Animations.SWORD_DUAL_GUARD_HIT),
    EFN_PIONEER(null, () -> Animations.UCHIGATANA_GUARD_HIT),
    WOM_SATSUJIN(null,  () -> AnimsSatsujin.SATSUJIN_GUARD_HIT),
    WOM_HERRSCHER(null,  () -> AnimsHerrscher.HERRSCHER_GUARD_HIT),
    WOM_SOLAR(null,  () -> AnimsSolar.SOLAR_GUARD_HIT),
    WOM_EVIL_TACHI(null, () -> Animations.LONGSWORD_GUARD_HIT),
    WOM_ORBIT(null, () -> Animations.LONGSWORD_GUARD_HIT),
    WOM_NOVA(null, () -> Animations.LONGSWORD_GUARD_HIT),
    WOM_BLACKSTAR(null, () -> Animations.LONGSWORD_GUARD_HIT),
    WOM_CLAWED_GAUNTLET(null, () -> Animations.SWORD_DUAL_GUARD_HIT);




    int id = 0;
    final WeaponCategory parentCategory;
    final Supplier<AnimationManager.AnimationAccessor<? extends StaticAnimation>> guardHit;
    EpicColoniesWeaponCategory(WeaponCategory parent, Supplier<AnimationManager.AnimationAccessor<? extends StaticAnimation>> guardHit){
        this.guardHit = guardHit;
        id = ENUM_MANAGER.assign(this);
        parentCategory = parent;
    };
    @Override
    public int universalOrdinal() {
        return id;
    }

    public boolean hasGuardHit() {
        return guardHit != null;
    }

    public AnimationManager.AnimationAccessor<? extends StaticAnimation> getGuardHitAnim() {
        return guardHit == null ? null : guardHit.get();
    }
}
