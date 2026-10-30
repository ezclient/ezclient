//#if MC >= 1.13
//$$ package eu.ezclient.mixin;
//$$
//$$ import eu.ezclient.EzClient;
//$$ import net.minecraft.client.MinecraftClient;
//$$ import net.minecraft.client.gui.hud.InGameHud;
//$$ import org.spongepowered.asm.mixin.Mixin;
//$$ import org.spongepowered.asm.mixin.injection.At;
//$$ import org.spongepowered.asm.mixin.injection.Inject;
//$$ import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
//$$
//$$ /** HUD-Module zeichnen (1.13; bis 1.12 über die Legacy-Fabric-API). */
//$$ @Mixin(InGameHud.class)
//$$ public class HudMixin {
//$$ 	@Inject(method = "render", at = @At("TAIL"))
//$$ 	private void ezclient$hud(float tickDelta, CallbackInfo ci) {
//$$ 		EzClient.renderHud(MinecraftClient.getInstance());
//$$ 	}
//$$ }
//#endif
