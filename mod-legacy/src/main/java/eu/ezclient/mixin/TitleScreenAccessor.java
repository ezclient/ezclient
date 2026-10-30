//#if MC < 1.13
// (1.13: EzTitleScreen zeichnet das Panorama selbst)
package eu.ezclient.mixin;

import net.minecraft.client.gui.screen.TitleScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

/** Das drehende Panorama des Minecraft-Hauptmenüs für das ezclient-Hauptmenü. */
@Mixin(TitleScreen.class)
public interface TitleScreenAccessor {
	@Invoker("renderBackground")
	void ezclient$renderBackground(int mouseX, int mouseY, float tickDelta);
}
//#endif
