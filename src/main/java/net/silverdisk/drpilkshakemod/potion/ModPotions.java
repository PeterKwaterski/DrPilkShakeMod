package net.silverdisk.drpilkshakemod.potion;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraftforge.eventbus.api.bus.BusGroup;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.silverdisk.drpilkshakemod.PilkshakeMod;
import net.silverdisk.drpilkshakemod.effect.ModEffects;

public class ModPotions {
    public static final DeferredRegister<Potion> POTIONS =
            DeferredRegister.create(ForgeRegistries.POTIONS, PilkshakeMod.MOD_ID);

    public static final RegistryObject<Potion> DRPEPPER = POTIONS.register("flatdrpepper",
            () -> new Potion("flatdrpepper", new MobEffectInstance(ModEffects.RegPepperEffect.getHolder().orElseThrow(), 1, 0)));

    public static void register(BusGroup eventBus) {
        POTIONS.register(eventBus);
    }
}
