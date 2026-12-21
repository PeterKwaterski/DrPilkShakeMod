package net.silverdisk.drpilkshakemod;

import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.common.crafting.ingredients.IIngredientSerializer;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.silverdisk.drpilkshakemod.effect.ModEffects;
import net.silverdisk.drpilkshakemod.item.ModItems;
import net.silverdisk.drpilkshakemod.item.PilkshakeTrial;
import net.silverdisk.drpilkshakemod.item.PotionIngredient;
import net.silverdisk.drpilkshakemod.potion.ModPotions;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(PilkshakeMod.MOD_ID)
public class PilkshakeMod {
    // Define mod id in a common place for everything to reference
    public static final String MOD_ID = "drpilkshakemod";
    private static final DeferredRegister<IIngredientSerializer<?>> INGREDIENT_SERIALIZERS =
            DeferredRegister.create(ForgeRegistries.Keys.INGREDIENT_SERIALIZERS, MOD_ID);

    static {
        INGREDIENT_SERIALIZERS.register("potion", () -> PotionIngredient.SERIALIZER);
    }

    public PilkshakeMod(FMLJavaModLoadingContext context) {
        var modBusGroup = context.getModBusGroup();

        ModItems.register(modBusGroup);
        ModEffects.register(modBusGroup);
        ModPotions.register(modBusGroup);
        INGREDIENT_SERIALIZERS.register(modBusGroup);

        BuildCreativeModeTabContentsEvent.BUS.addListener(PilkshakeMod::addCreative);
        PilkshakeTrial.register();
        context.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private static void addCreative(BuildCreativeModeTabContentsEvent event) {
        if(event.getTabKey() == CreativeModeTabs.INGREDIENTS){
            event.accept(ModItems.DRPEPPERSYRUP);
        }
        if(event.getTabKey() == CreativeModeTabs.FOOD_AND_DRINKS){
            event.accept(ModItems.DRPEPPER);
            event.accept(ModItems.ICE_CREAM);
            event.accept(ModItems.CHOC_ICE_CREAM);
            event.accept(ModItems.MILKSHAKE);
            event.accept(ModItems.CHOC_MILKSHAKE);
            event.accept(ModItems.PILKSHAKE);
        }
        if(event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES){
            event.accept(ModItems.CAN);
        }
    }

}
