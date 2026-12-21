package net.silverdisk.drpilkshakemod.item;

import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.bus.BusGroup;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.silverdisk.drpilkshakemod.PilkshakeMod;
import net.silverdisk.drpilkshakemod.item.custom.DrPepperItem;
import net.silverdisk.drpilkshakemod.item.custom.PilkshakeItem;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, PilkshakeMod.MOD_ID);

    public static final RegistryObject<Item> DRPEPPERSYRUP = ITEMS.register("dpsyrup",
            () -> new Item(new Item.Properties().setId(ITEMS.key("dpsyrup"))));

    public static final RegistryObject<Item> DRPEPPER = ITEMS.register("drpepper",
            () -> new DrPepperItem(new Item.Properties().setId(ITEMS.key("drpepper"))));

    public static final RegistryObject<Item> PILKSHAKE = ITEMS.register("pilkshake",
            () -> new PilkshakeItem(new Item.Properties().setId(ITEMS.key("pilkshake"))));

    public static final RegistryObject<Item> CAN = ITEMS.register("can",
            () -> new Item(new Item.Properties().setId(ITEMS.key("can"))));

    public static final RegistryObject<Item> ICE_CREAM = ITEMS.register("icecream",
            () -> new Item(new Item.Properties().setId(ITEMS.key("icecream")).food(ModFoodProperties.ICE_CREAM)));

    public static final RegistryObject<Item> CHOC_ICE_CREAM = ITEMS.register("chocicecream",
            () -> new Item(new Item.Properties().setId(ITEMS.key("chocicecream")).food(ModFoodProperties.CHOC_ICE_CREAM)));

    public static final RegistryObject<Item> MILKSHAKE = ITEMS.register("milkshake",
            () -> new Item(new Item.Properties().setId(ITEMS.key("milkshake")).food(ModFoodProperties.MILKSHAKE)));

    public static final RegistryObject<Item> CHOC_MILKSHAKE = ITEMS.register("chocmilkshake",
            () -> new Item(new Item.Properties().setId(ITEMS.key("chocmilkshake")).food(ModFoodProperties.CHOC_MILKSHAKE)));

    public static void register(BusGroup eventBus) {
        ITEMS.register(eventBus);
    }
}
