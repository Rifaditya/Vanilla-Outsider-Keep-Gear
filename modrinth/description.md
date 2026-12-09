<p align="center">
  <a href="https://modrinth.com/mod/fabric-api"><img src="https://img.shields.io/badge/Requires-Fabric_API-blue?style=for-the-badge&logo=fabric" alt="Requires Fabric API"></a>
  <a href="https://modrinth.com/mod/dasik-library"><img src="https://img.shields.io/badge/Requires-Dasik_Library-purple?style=for-the-badge" alt="Requires Dasik Library"></a>
  <img src="https://img.shields.io/badge/Minecraft-26.3-brightgreen?style=for-the-badge" alt="Minecraft 26.3">
  <a href="https://rifaditya.github.io/DSRL/license.html"><img src="https://img.shields.io/badge/License-DSRL_v1.0-green?style=for-the-badge" alt="License DSRL v1.0"></a>
</p>

# ⚔️ Vanilla Outsider: Keep Gear

> **"A balanced middle ground between ruthless item loss and cheat-like keepInventory."**

---

### 💡 Why Keep Gear?

Do you hate losing your hard-earned enchanted gear in lava, but feel that `/gamerule keepInventory true` strips all danger and achievement from the game?

**The core rule is simple:**
> **If an item has durability, you keep it.**  
> **If it doesn't, it drops on the ground.**

Your weapons, armor, tools, and elytra stay with you when you die. Your ores, building blocks, mob drops, and food drop at your death location for you to retrieve.

---

### ✨ Features Breakdown

| Category | On Death (Default) | Examples |
| :--- | :---: | :--- |
| 🛡️ **Armor** | **KEPT** | Helmets, Chestplates, Leggings, Boots |
| ⚔️ **Weapons** | **KEPT** | Swords, Bows, Crossbows, Tridents, Mace |
| ⚒️ **Tools** | **KEPT** | Pickaxes, Axes, Shovels, Hoes, Shears, Fishing Rods |
| 🛡️ **Shields** | **KEPT** | Shields (Vanilla & modded) |
| 🕊️ **Elytra** | **KEPT** | Elytra |
| 💎 **Resources** | **DROPPED** | Diamonds, Raw Ore, Logs, Cobblestone |
| 🧪 **Consumables** | **DROPPED** | Food, Potions, Golden Apples |

* **Native Tag Support**: Checks for the native `durability` component and Minecraft item tags (`#c:tools`, `#c:armors`), automatically supporting modded gear without manual setup.
* **Storage Containers**: Shulker boxes, backpacks, and bundles can be configured to stay in your inventory or drop their contents.

---

### ⚖️ Death Penalties & Fair Play

To keep survival meaningful, keeping your gear comes with a configurable price:

* **Durability Tax**: Preserved items lose a configurable percentage (default: **10%**) of their maximum durability upon respawn.
* **Enchantment Weight**: Highly enchanted gear incurs an additional penalty (**+0.1%** per enchantment level) reflecting the strain on magical items.
* **Echo Shard Insurance**: Carrying an **Echo Shard** consumes it on death to **completely negate** the durability penalty and preserve 100% of your XP!
* **XP Retention**: You retain a configurable percentage (default: **20%**) of your experience points; the remainder drops as orbs.

---

### 🎛️ In-Game Commands (`/keepgear`)

Backed by Dasik Library's Universal Command Framework, server operators and singleplayer players can configure mechanics on the fly:

* `/keepgear status` — View active preservation settings, penalty rates, and insurance status.
* `/keepgear reload` — Reload configuration from disk without restarting the server.
* `/keepgear get <parameter>` / `/keepgear set <parameter> <value>` — Inspect and toggle parameters with tab-completion.

---

### ⚙️ Optional Client GUI

* **Server-Safe**: Optional GUI dependencies run with zero server-side impact.

---

### 📜 Credits & License

* **Developer**: Dasik (Rifaditya)
* **Collection**: Vanilla Outsider
* **License**: [Dasik Source-on-Request License (DSRL v1.0)](https://rifaditya.github.io/DSRL/)