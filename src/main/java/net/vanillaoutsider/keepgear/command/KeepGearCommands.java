package net.vanillaoutsider.keepgear.command;

import com.mojang.brigadier.CommandDispatcher;
import java.util.List;
import net.dasik.social.api.command.GameRuleCommandBridge;
import net.dasik.social.api.command.ModCommandDispatcher;
import net.dasik.social.api.command.UniversalCommandRegistry;
import net.minecraft.commands.CommandSourceStack;
import net.vanillaoutsider.keepgear.KeepGear;
import net.vanillaoutsider.keepgear.config.ConfigManager;
import net.vanillaoutsider.keepgear.config.KeepGearConfig;
import net.vanillaoutsider.keepgear.registry.KeepGearGameRules;

public final class KeepGearCommands {
    public static final String ROOT_LITERAL = "keepgear";
    public static final String MOD_NAME = "Keep Gear";

    private static volatile GameRuleCommandBridge activeBridge;

    private KeepGearCommands() {}

    public static void init() {
        ModCommandDispatcher.init();
        activeBridge = createBridge();
        ModCommandDispatcher.registerSuite(ROOT_LITERAL, builder -> configureBuilder(builder, activeBridge));
    }

    public static UniversalCommandRegistry.Builder configureBuilder(UniversalCommandRegistry.Builder builder, GameRuleCommandBridge bridge) {
        return builder
            .withRootLiteral(ROOT_LITERAL)
            .withModName(MOD_NAME)
            .withBridge(bridge)
            .withStatusSupplier(level -> {
                KeepGearConfig c = KeepGearGameRules.resolveEffectiveConfig(level, KeepGear.getConfig());
                return List.of(
                    "Master Enabled: " + c.enabled,
                    "Gear Toggles: Armor=" + c.keepArmor + ", Weapons=" + c.keepWeapons + ", Tools=" + c.keepTools + ", Shields=" + c.keepShields + ", Elytra=" + c.keepElytra + ", Containers=" + c.keepContainers,
                    "Extra Categories: Consumables=" + c.keepConsumables + ", Resources=" + c.keepResources + ", BindingCurse=" + c.keepBindingCurse,
                    "Durability Penalty: " + (c.penaltyEnabled ? ((int) Math.round(c.penaltyPercent) + "%") : "Disabled") + " (EnchantmentWear=" + c.enchantmentPenaltyEnabled + ")",
                    "Echo Shard Insurance: " + (c.useEchoShard ? "Enabled" : "Disabled"),
                    "Experience Retention: " + (c.xpEnabled ? (c.xpPercent + "% (DropRemaining=" + c.xpDropRemaining + ")") : "Disabled")
                );
            })
            .withReloadAction(server -> {
                ConfigManager.reload();
                syncToBridge(bridge);
            });
    }

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        if (activeBridge == null) {
            activeBridge = createBridge();
        }
        configureBuilder(UniversalCommandRegistry.builder(ROOT_LITERAL, dispatcher), activeBridge).register();
    }

    public static GameRuleCommandBridge createBridge() {
        GameRuleCommandBridge bridge = new GameRuleCommandBridge();
        KeepGearConfig config = KeepGear.getConfig();

        bridge.registerBoolean("enabled", KeepGearGameRules.ENABLED, config.enabled);
        bridge.registerBoolean("keepArmor", KeepGearGameRules.KEEP_ARMOR, config.keepArmor);
        bridge.registerBoolean("keepWeapons", KeepGearGameRules.KEEP_WEAPONS, config.keepWeapons);
        bridge.registerBoolean("keepTools", KeepGearGameRules.KEEP_TOOLS, config.keepTools);
        bridge.registerBoolean("keepShields", KeepGearGameRules.KEEP_SHIELDS, config.keepShields);
        bridge.registerBoolean("keepElytra", KeepGearGameRules.KEEP_ELYTRA, config.keepElytra);
        bridge.registerBoolean("keepContainers", KeepGearGameRules.KEEP_CONTAINERS, config.keepContainers);
        bridge.registerBoolean("keepConsumables", KeepGearGameRules.KEEP_CONSUMABLES, config.keepConsumables);
        bridge.registerBoolean("keepResources", KeepGearGameRules.KEEP_RESOURCES, config.keepResources);
        bridge.registerBoolean("penaltyEnabled", KeepGearGameRules.PENALTY_ENABLED, config.penaltyEnabled);
        bridge.registerInteger("penaltyPercent", KeepGearGameRules.PENALTY_PERCENT, Math.clamp(Math.round(config.penaltyPercent), 0, 100), 0, 100);
        bridge.registerBoolean("enchantmentPenaltyEnabled", KeepGearGameRules.ENCHANTMENT_PENALTY_ENABLED, config.enchantmentPenaltyEnabled);
        bridge.registerBoolean("useEchoShard", KeepGearGameRules.USE_ECHO_SHARD, config.useEchoShard);
        bridge.registerBoolean("keepBindingCurse", KeepGearGameRules.KEEP_BINDING_CURSE, config.keepBindingCurse);
        bridge.registerBoolean("xpEnabled", KeepGearGameRules.XP_ENABLED, config.xpEnabled);
        bridge.registerInteger("xpPercent", KeepGearGameRules.XP_PERCENT, Math.clamp(config.xpPercent, 0, 100), 0, 100);
        bridge.registerBoolean("xpDropRemaining", KeepGearGameRules.XP_DROP_REMAINING, config.xpDropRemaining);

        return bridge;
    }

    public static void syncToBridge(GameRuleCommandBridge bridge) {
        if (bridge == null) return;
        KeepGearConfig config = KeepGear.getConfig();
        setEntryValue(bridge, "enabled", config.enabled);
        setEntryValue(bridge, "keepArmor", config.keepArmor);
        setEntryValue(bridge, "keepWeapons", config.keepWeapons);
        setEntryValue(bridge, "keepTools", config.keepTools);
        setEntryValue(bridge, "keepShields", config.keepShields);
        setEntryValue(bridge, "keepElytra", config.keepElytra);
        setEntryValue(bridge, "keepContainers", config.keepContainers);
        setEntryValue(bridge, "keepConsumables", config.keepConsumables);
        setEntryValue(bridge, "keepResources", config.keepResources);
        setEntryValue(bridge, "penaltyEnabled", config.penaltyEnabled);
        setEntryValue(bridge, "penaltyPercent", Math.clamp(Math.round(config.penaltyPercent), 0, 100));
        setEntryValue(bridge, "enchantmentPenaltyEnabled", config.enchantmentPenaltyEnabled);
        setEntryValue(bridge, "useEchoShard", config.useEchoShard);
        setEntryValue(bridge, "keepBindingCurse", config.keepBindingCurse);
        setEntryValue(bridge, "xpEnabled", config.xpEnabled);
        setEntryValue(bridge, "xpPercent", Math.clamp(config.xpPercent, 0, 100));
        setEntryValue(bridge, "xpDropRemaining", config.xpDropRemaining);
    }

    private static void setEntryValue(GameRuleCommandBridge bridge, String key, Object value) {
        GameRuleCommandBridge.RuleEntry entry = bridge.getRuleEntry(key);
        if (entry != null) {
            entry.setCurrentValue(value);
        }
    }

    public static GameRuleCommandBridge getBridge() {
        return activeBridge;
    }
}
