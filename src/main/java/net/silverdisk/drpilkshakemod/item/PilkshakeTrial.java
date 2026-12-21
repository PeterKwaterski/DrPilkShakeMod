package net.silverdisk.drpilkshakemod.item;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;

public final class PilkshakeTrial {
    public static final int DEBUFF_DURATION_TICKS = 20 * 30;

    private static final String TRIAL_END = "drpilkshakemod.pilkshake_trial_end";
    private static final String BUFFS = "drpilkshakemod.pilkshake_buffs";
    private static final int DEBUFF_AMPLIFIER = 1;
    private static final int BUFF_AMPLIFIER = 1;

    private PilkshakeTrial() {
    }

    public static void register() {
        TickEvent.PlayerTickEvent.Post.BUS.addListener(PilkshakeTrial::onPlayerTick);
        LivingDeathEvent.BUS.addListener(PilkshakeTrial::onDeath);
        PlayerEvent.Clone.BUS.addListener(PilkshakeTrial::onClone);
    }

    public static void start(Player player) {
        player.removeAllEffects();
        applyDebuffs(player);
        CompoundTag data = player.getPersistentData();
        data.remove(BUFFS);
        data.putLong(TRIAL_END, player.level().getGameTime() + DEBUFF_DURATION_TICKS);
    }

    private static void onPlayerTick(TickEvent.PlayerTickEvent.Post event) {
        Player player = event.player();
        if (player.level().isClientSide() || !player.isAlive()) {
            return;
        }

        CompoundTag data = player.getPersistentData();
        if (data.contains(TRIAL_END) && player.level().getGameTime() >= data.getLongOr(TRIAL_END, Long.MAX_VALUE)) {
            data.remove(TRIAL_END);
            grantBuffs(player);
        }

        if (data.getBooleanOr(BUFFS, false)) {
            refreshBuffs(player);
        }
    }

    private static void onDeath(LivingDeathEvent event) {
        if (event.getEntity() instanceof Player player) {
            clear(player);
        }
    }

    private static void onClone(PlayerEvent.Clone event) {
        CompoundTag from = event.getOriginal().getPersistentData();
        CompoundTag to = event.getEntity().getPersistentData();
        if (event.isWasDeath()) {
            to.remove(TRIAL_END);
            to.remove(BUFFS);
            return;
        }
        if (from.contains(TRIAL_END)) {
            to.putLong(TRIAL_END, from.getLongOr(TRIAL_END, 0L));
        }
        if (from.getBooleanOr(BUFFS, false)) {
            to.putBoolean(BUFFS, true);
        }
    }

    private static void applyDebuffs(Player player) {
        for (Holder.Reference<MobEffect> holder : BuiltInRegistries.MOB_EFFECT.holders()) {
            MobEffect effect = holder.value();
            if (effect.getCategory() == MobEffectCategory.BENEFICIAL) {
                continue;
            }
            int duration = effect.isInstantaneous() ? 1 : DEBUFF_DURATION_TICKS;
            int amplifier = effect.isInstantaneous() ? 0 : DEBUFF_AMPLIFIER;
            player.addEffect(new MobEffectInstance(holder, duration, amplifier));
        }
    }

    private static void grantBuffs(Player player) {
        player.getPersistentData().putBoolean(BUFFS, true);
        for (Holder.Reference<MobEffect> holder : BuiltInRegistries.MOB_EFFECT.holders()) {
            MobEffect effect = holder.value();
            if (effect.getCategory() != MobEffectCategory.BENEFICIAL) {
                continue;
            }
            if (effect.isInstantaneous()) {
                player.addEffect(new MobEffectInstance(holder, 1, BUFF_AMPLIFIER));
            } else {
                player.addEffect(new MobEffectInstance(holder, MobEffectInstance.INFINITE_DURATION, BUFF_AMPLIFIER));
            }
        }
    }

    private static void refreshBuffs(Player player) {
        for (Holder.Reference<MobEffect> holder : BuiltInRegistries.MOB_EFFECT.holders()) {
            MobEffect effect = holder.value();
            if (effect.getCategory() != MobEffectCategory.BENEFICIAL || effect.isInstantaneous()) {
                continue;
            }
            MobEffectInstance current = player.getEffect(holder);
            if (current == null || !current.isInfiniteDuration()) {
                player.addEffect(new MobEffectInstance(holder, MobEffectInstance.INFINITE_DURATION, BUFF_AMPLIFIER));
            }
        }
    }

    private static void clear(Player player) {
        CompoundTag data = player.getPersistentData();
        data.remove(TRIAL_END);
        data.remove(BUFFS);
    }
}
