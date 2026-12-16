<p align="center">
  <a href="https://discord.gg/EV99bgAFqb"><img src="https://img.shields.io/badge/Discord-Join_Community-5865F2?style=for-the-badge&logo=discord&logoColor=white" alt="Join Discord"></a>
  <a href="https://modrinth.com/mod/fabric-api"><img src="https://img.shields.io/badge/Requires-Fabric_API-blue?style=for-the-badge&logo=fabric" alt="Requires Fabric API"></a>
  <a href="https://modrinth.com/mod/dasik-library"><img src="https://img.shields.io/badge/Requires-Dasik_Library-purple?style=for-the-badge&logo=modrinth" alt="Requires Dasik Library"></a>
  <img src="https://img.shields.io/badge/Environment-Server--Side_Compatible-success?style=for-the-badge" alt="Server-Side Compatible">
  <img src="https://img.shields.io/badge/Language-Java_25-orange?style=for-the-badge&logo=java" alt="Java 25">
  <a href="https://rifaditya.github.io/DSRL/license.html"><img src="https://img.shields.io/badge/License-DSRL_v1.0-green?style=for-the-badge" alt="License DSRL v1.0"></a>
  <img src="https://img.shields.io/badge/Minecraft-26.3-brightgreen?style=for-the-badge" alt="Minecraft 26.3">
</p>

# Keep Gear

> **"A balanced middle ground between ruthless item loss and cheat-like keepInventory."**

Vanilla Minecraft forces a harsh all-or-nothing choice on death: lose every enchanted tool and armor piece to lava, or enable `/gamerule keepInventory true` and remove death risk completely.

**Keep Gear** preserves your core equipment on death based on configurable item categories, applies optional durability wear and XP retention rules, and drops resources, consumables, and loose loot at your death location just like vanilla.

Part of the **Vanilla Outsider Collection** — mods designed to refine vanilla gameplay mechanics.

> [!NOTE]
> **1 Jar 1 Version Policy & Dependencies:**
> - **1 Jar 1 Version Policy:** I build dedicated versioned releases targeting specific Minecraft anchors (`26.3`). Download the exact build matching your Minecraft version.
> - **Required Dependencies:** Requires **[Fabric API](https://modrinth.com/mod/fabric-api)** and **[Dasik Library](https://modrinth.com/mod/dasik-library)** (`>=1.11.2` on `26.3`).
> - **Optional Mod Support:** Includes reflection-safe detection for **Trinkets** and runs cleanly on dedicated servers without optional client mods installed.

---

## Features

### Category-Based Death Preservation
Each player death is evaluated by `ItemPreservationEngine` across your inventory and transferred safely across respawn via `PlayerDropEquipmentMixin` and `ServerPlayerRespawnMixin`:

| Category | GameRule Toggle | Default | Behavior |
| :--- | :--- | :---: | :--- |
| **Armor** | `vanilla-outsider-keep-gear:keep_armor` | `true` | Keeps equipped helmets, chestplates, leggings, and boots |
| **Weapons** | `vanilla-outsider-keep-gear:keep_weapons` | `true` | Keeps swords, bows, crossbows, tridents, and maces |
| **Tools** | `vanilla-outsider-keep-gear:keep_tools` | `true` | Keeps pickaxes, axes, shovels, hoes, shears, fishing rods, and tools |
| **Shields** | `vanilla-outsider-keep-gear:keep_shields` | `true` | Keeps shields across death |
| **Elytra** | `vanilla-outsider-keep-gear:keep_elytra` | `true` | Keeps Elytra across death |
| **Containers** | `vanilla-outsider-keep-gear:keep_containers` | `false` | Optional toggle for shulker boxes and whitelisted storage containers |
| **Consumables** | `vanilla-outsider-keep-gear:keep_consumables` | `false` | Optional toggle for food and potions |
| **Resources** | `vanilla-outsider-keep-gear:keep_resources` | `false` | Optional toggle for raw ores, blocks, and non-durable materials |
| **Curse of Binding** | `vanilla-outsider-keep-gear:keep_binding_curse` | `true` | Keeps Curse of Binding gear on respawn |

### Balanced Durability Tax & Echo Shard Insurance
- **Durability Wear Penalty:** Preserved damageable items lose a configurable percentage of maximum durability (`vanilla-outsider-keep-gear:penalty_enabled`, default `10%` via `vanilla-outsider-keep-gear:penalty_percent`).
- **Enchantment Wear:** Optional extra wear per enchantment level on kept gear (`vanilla-outsider-keep-gear:enchantment_penalty_enabled`, default `true`, `+0.1%` base multiplier per level in `config/vanilla-outsider-keep-gear.json`).
- **Echo Shard Insurance:** When `vanilla-outsider-keep-gear:use_echo_shard` is `true`, carrying an **Echo Shard** consumes one shard on death to negate all durability wear.
- **XP Retention:** Keep a configurable share of total XP (`vanilla-outsider-keep-gear:xp_enabled` = `true`, `vanilla-outsider-keep-gear:xp_percent` = `20%`) and drop leftover XP orbs (`vanilla-outsider-keep-gear:xp_drop_remaining` = `true`).

### Global Defaults & Live In-Game Commands (`/keepgear`)
`config/vanilla-outsider-keep-gear.json` stores global defaults (including item blacklists/whitelists, dimension blacklists, void/PvP rules, and feedback toggles), while **17 per-world GameRules** let every world override behavior live:

| Command | Description |
| :--- | :--- |
| `/keepgear status` | Inspect active master toggle, category rules, durability penalty, Echo Shard insurance, and XP retention |
| `/keepgear get <rule>` | Query a Keep Gear parameter |
| `/keepgear set <rule> <value>` | Update any setting live with tab completion |
| `/keepgear reload` | Reload `config/vanilla-outsider-keep-gear.json` from disk |
| `/keepgear reset` | Restore default configuration values |

---

## Configuration Summary

All 17 GameRules registered by `KeepGearGameRules`:
- `vanilla-outsider-keep-gear:enabled` (`true`)
- `vanilla-outsider-keep-gear:keep_armor` (`true`)
- `vanilla-outsider-keep-gear:keep_weapons` (`true`)
- `vanilla-outsider-keep-gear:keep_tools` (`true`)
- `vanilla-outsider-keep-gear:keep_shields` (`true`)
- `vanilla-outsider-keep-gear:keep_elytra` (`true`)
- `vanilla-outsider-keep-gear:keep_containers` (`false`)
- `vanilla-outsider-keep-gear:keep_consumables` (`false`)
- `vanilla-outsider-keep-gear:keep_resources` (`false`)
- `vanilla-outsider-keep-gear:penalty_enabled` (`true`)
- `vanilla-outsider-keep-gear:penalty_percent` (`10`)
- `vanilla-outsider-keep-gear:enchantment_penalty_enabled` (`true`)
- `vanilla-outsider-keep-gear:use_echo_shard` (`true`)
- `vanilla-outsider-keep-gear:keep_binding_curse` (`true`)
- `vanilla-outsider-keep-gear:xp_enabled` (`true`)
- `vanilla-outsider-keep-gear:xp_percent` (`20`)
- `vanilla-outsider-keep-gear:xp_drop_remaining` (`true`)

---

## Compatibility & Supported Anchors

| Dimension | Status |
| :--- | :--- |
| **Singleplayer & Multiplayer** | Server-side death/respawn handling |
| **MC `26.3`** | Supported (`1.2.7+26.3`, Java `25`, Fabric Loader `>=0.19.5`, Dasik Library `>=1.11.2`) |
| **Trinkets** | Reflection-safe optional detection |

---

## Install Instructions

1. Install Fabric Loader, **[Fabric API](https://modrinth.com/mod/fabric-api)**, and **[Dasik Library](https://modrinth.com/mod/dasik-library)**.
2. Place the **Keep Gear** JAR matching your Minecraft version inside `mods/`.
3. Adjust defaults in `config/vanilla-outsider-keep-gear.json` or live in-world via `/gamerule` and `/keepgear`.

---

## Support & Credits

<p align="center">
  <a href="https://ko-fi.com/dasikigaijin/tip"><img src="https://img.shields.io/badge/Ko--fi-Support%20Me-FF5E5B?style=for-the-badge&logo=ko-fi&logoColor=white" alt="Ko-fi"></a>
  <a href="https://sociabuzz.com/dasikigaijin/tribe"><img src="https://img.shields.io/badge/SocioBuzz-Local_Support-7BB32E?style=for-the-badge" alt="SocioBuzz"></a>
  <a href="https://saweria.co/DasikIgaijinn"><img src="https://img.shields.io/badge/Saweria-Local_Support-FFA500?style=for-the-badge" alt="Saweria"></a>
</p>

> [!NOTE]
> **Indonesian Users:** SocioBuzz and Saweria support local payment methods (Gopay, OVO, Dana, etc.) if you want to support me without using PayPal or Ko-fi.

| Role | Author / Link |
| :--- | :--- |
| **Creator / Author** | **Dasik** (Rifaditya) |
| **Community** | [Official Discord](https://discord.gg/EV99bgAFqb) |
| **Collection** | Vanilla Outsider Collection |
| **License** | [Dasik Source-on-Request License (DSRL v1.0)](https://rifaditya.github.io/DSRL/license.html) |
| **Source & Issues** | [GitHub Repository](https://github.com/Rifaditya/Vanilla-Outsider-Keep-Gear) |
| **Documentation** | [Official Studio Docs](https://dasik-mc-studio.pages.dev/vanilla-outsider-keep-gear/) |

> [!IMPORTANT]
> **Modpack Permissions & Distribution:**<br>
> You are welcome to include this mod in any modpack on active official platforms. However, the mod file must be downloaded directly through official distribution channels (**Modrinth** or **CurseForge**). Re-uploading, mirroring, or redistributing the original mod JAR to third-party mirror sites, scraper portals, or unauthorized launchers is prohibited.
> <br><br>
> **License & Fork Guidelines (DSRL v1.0):**<br>
> This project is licensed under [**DSRL v1.0**](https://rifaditya.github.io/DSRL/license.html). Substantial forks or community ports must credit Dasik (Rifaditya), remain under **DSRL v1.0**, and use a distinct name, ID, and icon.<br>
> **Zero-change 1:1 re-uploads or clone forks without meaningful functional changes are not permitted.**

---

<p align="center">
  <strong>Made for the Minecraft community</strong><br>
  <em>Part of the Vanilla Outsider Collection</em><br>
  <em>Description last updated: December 16, 2026</em>
</p>