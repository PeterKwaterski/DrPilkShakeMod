package net.silverdisk.drpilkshakemod.item;

import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.crafting.display.SlotDisplay;
import net.minecraftforge.common.crafting.ingredients.AbstractIngredient;
import net.minecraftforge.common.crafting.ingredients.IIngredientSerializer;

public final class PotionIngredient extends AbstractIngredient {
    public static final IIngredientSerializer<PotionIngredient> SERIALIZER = IIngredientSerializer.simple(
            Potion.CODEC.fieldOf("potion").xmap(PotionIngredient::new, ingredient -> ingredient.potion),
            Potion.STREAM_CODEC.map(PotionIngredient::new, ingredient -> ingredient.potion));

    private final Holder<Potion> potion;

    public PotionIngredient(Holder<Potion> potion) {
        super(HolderSet.direct(BuiltInRegistries.ITEM.wrapAsHolder(Items.POTION)));
        this.potion = potion;
    }

    @Override
    public boolean test(ItemStack stack) {
        return stack != null && !stack.isEmpty() && stack.getItem() == Items.POTION
                && stack.getOrDefault(DataComponents.POTION_CONTENTS, PotionContents.EMPTY).is(potion);
    }

    @Override
    public SlotDisplay display() {
        return new SlotDisplay.ItemStackSlotDisplay(
                ItemStackTemplate.fromNonEmptyStack(PotionContents.createItemStack(Items.POTION, potion)));
    }

    @Override
    public boolean isSimple() {
        return false;
    }

    @Override
    public IIngredientSerializer<PotionIngredient> serializer() {
        return SERIALIZER;
    }
}
