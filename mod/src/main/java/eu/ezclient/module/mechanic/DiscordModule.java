package eu.ezclient.module.mechanic;

import eu.ezclient.discord.DiscordPresence;
import eu.ezclient.module.Module;
import eu.ezclient.module.setting.BoolSetting;
import net.minecraft.world.item.Items;

/** Discord-Status ("Spielt ezclient – Auf server.de"). */
public final class DiscordModule extends Module {
	public final BoolSetting showServer = add(new BoolSetting("show_server", true));

	public DiscordModule() {
		super("discord", Category.CLIENT, Items.NAME_TAG, true);
	}

	@Override
	protected void onEnable() {
		DiscordPresence.start();
	}

	@Override
	protected void onDisable() {
		DiscordPresence.stop();
	}
}
