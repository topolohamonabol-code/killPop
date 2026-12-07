package com.vpa.killpop.mixin;

import com.vpa.killpop.KillPopClient;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
abstract class LivingEntityClientMixin {
    @Inject(method = "onDeath", at = @At("HEAD"))
    private void killpop$onDeath(DamageSource source, CallbackInfo ci) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || client.world == null) return;
        if (source.getAttacker() == client.player) KillPopClient.triggerKillEffect((Object) this instanceof PlayerEntity);
    }
}
