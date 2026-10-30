package eu.ezclient.module;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import eu.ezclient.EzClient;
import eu.ezclient.module.hud.ArmorModule;
import eu.ezclient.module.hud.CompassModule;
import eu.ezclient.module.hud.HudModule;
import eu.ezclient.module.hud.ItemCounterModule;
import eu.ezclient.module.hud.KeystrokesModule;
import eu.ezclient.module.hud.PotionsModule;
import eu.ezclient.module.hud.PvpModules;
import eu.ezclient.module.hud.TextModules;
import eu.ezclient.module.mechanic.CosmeticsModule;
import eu.ezclient.module.mechanic.CrosshairModule;
import eu.ezclient.module.mechanic.DiscordModule;
import eu.ezclient.module.mechanic.ZoomModule;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import net.fabricmc.loader.api.FabricLoader;

/** Alle Module von ezclient + Speichern/Laden in config/ezclient/modules.json (gleiches Format wie die neuen Versionen). */
public final class Modules {
	private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
	private static final File FILE = new File(FabricLoader.getInstance().getConfigDir().toFile(), "ezclient/modules.json");

	public static final ZoomModule ZOOM = new ZoomModule();
	public static final DiscordModule DISCORD = new DiscordModule();
	public static final CosmeticsModule COSMETICS = new CosmeticsModule();
	public static final CrosshairModule CROSSHAIR = new CrosshairModule();
	public static final PvpModules.ToggleSprint TOGGLE_SPRINT = new PvpModules.ToggleSprint();

	public static final List<HudModule> HUD = Collections.unmodifiableList(Arrays.<HudModule>asList(
		new TextModules.Fps(),
		new TextModules.Cps(),
		new TextModules.Ping(),
		new TextModules.Coords(),
		new TextModules.Clock(),
		new TextModules.Server(),
		new TextModules.Memory(),
		new KeystrokesModule(),
		new ArmorModule(),
		new PotionsModule(),
		TOGGLE_SPRINT,
		new PvpModules.Combo(),
		new PvpModules.Reach(),
		new PvpModules.Speed(),
		new CompassModule(),
		new ItemCounterModule()
	));

	public static final List<Module> ALL;

	static {
		List<Module> all = new ArrayList<Module>(HUD);
		all.add(ZOOM);
		all.add(CROSSHAIR);
		all.add(DISCORD);
		all.add(COSMETICS);
		ALL = Collections.unmodifiableList(all);
	}

	private Modules() {}

	public static void load() {
		if (!FILE.exists()) return;
		try {
			String text = new String(Files.readAllBytes(FILE.toPath()), StandardCharsets.UTF_8);
			JsonObject root = new JsonParser().parse(text).getAsJsonObject();
			for (Module module : ALL) {
				if (root.has(module.id) && root.get(module.id).isJsonObject()) module.read(root.getAsJsonObject(module.id));
			}
		} catch (Exception e) {
			EzClient.LOGGER.warn("Konnte modules.json nicht lesen – nutze Standardwerte", e);
		}
	}

	public static void save() {
		JsonObject root = new JsonObject();
		for (Module module : ALL) root.add(module.id, module.write());
		try {
			FILE.getParentFile().mkdirs();
			Files.write(FILE.toPath(), GSON.toJson(root).getBytes(StandardCharsets.UTF_8));
		} catch (Exception e) {
			EzClient.LOGGER.warn("Konnte modules.json nicht speichern", e);
		}
	}
}
