//#if MC >= 1.15
// (1.14 hat noch keine eigene Methode für den Fenstertitel)
package eu.ezclient.mixin;

import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Fenstertitel: "ezclient | Minecraft 26.3 - Einzelspieler" */
@Mixin(Minecraft.class)
public class MinecraftMixin {
	@Inject(method = "createTitle", at = @At("RETURN"), cancellable = true)
	private void ezclient$title(CallbackInfoReturnable<String> cir) {
		cir.setReturnValue("ezclient | " + cir.getReturnValue().replaceFirst("^Minecraft\\*?", "Minecraft"));
	}
}
//#endif
