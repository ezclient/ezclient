package eu.ezclient.module.mechanic;

import eu.ezclient.module.Module;
import eu.ezclient.module.setting.BoolSetting;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

/** Cosmetics (Capes, Hüte, Flügel …) von ezclient-Spielern anzeigen. */
public final class CosmeticsModule extends Module {
	public final BoolSetting showOwn = add(new BoolSetting("show_own", true));
	public final BoolSetting showOthers = add(new BoolSetting("show_others", true));
	public final BoolSetting animations = add(new BoolSetting("animations", true));

	public CosmeticsModule() {
		super("cosmetics", Category.CLIENT, new ItemStack(Items.LEATHER_CHESTPLATE), true);
	}
}
