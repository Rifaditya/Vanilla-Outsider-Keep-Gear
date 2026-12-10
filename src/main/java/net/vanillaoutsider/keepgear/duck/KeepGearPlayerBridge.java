package net.vanillaoutsider.keepgear.duck;

import net.vanillaoutsider.keepgear.engine.PreservedInventory;

public interface KeepGearPlayerBridge {
    PreservedInventory getPreservedInventory();
    void setPreservedInventory(PreservedInventory preservedInventory);
}
