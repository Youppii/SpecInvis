package net.blockey.specinvis.client.mixin;

import net.blockey.specinvis.client.SpecInvisClient;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.extract.LevelExtractor;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Environment(EnvType.CLIENT)
@Mixin(LevelExtractor.class)
public abstract class LevelExtractorMixin {
    @Inject(
            method = "isEntityVisible",
            at = @At("HEAD"),
            cancellable = true
    )
    private void hideSpectatorHeads(
            Entity entity,
            Frustum frustum,
            double camX,
            double camY,
            double camZ,
            CallbackInfoReturnable<Boolean> cir
    ) {
        if (!SpecInvisClient.hideHeads || !(entity instanceof AbstractClientPlayer player)) return;

        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) return;

        // hide every spectator except yourself
        if (player.isSpectator() && !player.getUUID().equals(mc.player.getUUID())) {
            cir.setReturnValue(false);
        }
    }
}
