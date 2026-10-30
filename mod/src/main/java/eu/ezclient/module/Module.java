package eu.ezclient.module;

import com.google.gson.JsonObject;
import eu.ezclient.module.setting.Setting;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

/** Ein ein-/ausschaltbares Feature von ezclient mit eigenen Einstellungen. */
public abstract class Module {
	public enum Category {
		HUD,
		MECHANIC,
		CLIENT
	}

	public final String id;
	public final Category category;
	private final Item iconItem;
	private ItemStack icon;
	private final boolean enabledByDefault;
	private boolean enabled;
	protected final List<Setting<?>> settings = new ArrayList<>();

	protected Module(String id, Category category, Item icon, boolean enabledByDefault) {
		this.id = id;
		this.category = category;
		this.iconItem = icon;
		this.enabledByDefault = enabledByDefault;
		this.enabled = enabledByDefault;
	}

	protected <S extends Setting<?>> S add(S setting) {
		settings.add(setting);
		return setting;
	}

	public List<Setting<?>> settings() {
		return settings;
	}

	public Component name() {
		return Component.translatable("ezclient.module." + id);
	}

	public Component description() {
		return Component.translatable("ezclient.module." + id + ".desc");
	}

	public ItemStack icon() {
		if (icon == null) icon = new ItemStack(iconItem);
		return icon;
	}

	public boolean enabled() {
		return enabled;
	}

	public void setEnabled(boolean enabled) {
		if (this.enabled == enabled) return;
		this.enabled = enabled;
		if (enabled) onEnable();
		else onDisable();
	}

	public void toggle() {
		setEnabled(!enabled);
	}

	protected void onEnable() {}

	protected void onDisable() {}

	public void resetSettings() {
		settings.forEach(Setting::reset);
	}

	public JsonObject write() {
		JsonObject json = new JsonObject();
		json.addProperty("enabled", enabled);
		JsonObject s = new JsonObject();
		for (Setting<?> setting : settings) s.add(setting.id, setting.write());
		json.add("settings", s);
		return json;
	}

	public void read(JsonObject json) {
		enabled = json.has("enabled") ? json.get("enabled").getAsBoolean() : enabledByDefault;
		if (json.has("settings") && json.get("settings").isJsonObject()) {
			JsonObject s = json.getAsJsonObject("settings");
			for (Setting<?> setting : settings) {
				if (s.has(setting.id)) setting.read(s.get(setting.id));
			}
		}
	}
}
