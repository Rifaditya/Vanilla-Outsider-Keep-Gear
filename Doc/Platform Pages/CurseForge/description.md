<p align="center">
  <a href="https://discord.gg/EV99bgAFqb"><img src="https://img.shields.io/badge/Discord-Join_Community-5865F2?style=for-the-badge&amp;logo=discord&amp;logoColor=white" alt="Join Discord"></a>
  <a href="https://modrinth.com/mod/fabric-api"><img src="https://img.shields.io/badge/Requires-Fabric_API-blue?style=for-the-badge&amp;logo=fabric" alt="Requires Fabric API"></a>
  <a href="https://modrinth.com/mod/dasik-library"><img src="https://img.shields.io/badge/Requires-Dasik_Library-purple?style=for-the-badge&amp;logo=modrinth" alt="Requires Dasik Library"></a>
  <img src="https://img.shields.io/badge/Environment-Server--Side_Compatible-success?style=for-the-badge" alt="Server-Side Compatible">
  <img src="https://img.shields.io/badge/Language-Java_25-orange?style=for-the-badge&amp;logo=java" alt="Java 25">
  <a href="https://rifaditya.github.io/DSRL/license.html"><img src="https://img.shields.io/badge/License-DSRL_v1.0-green?style=for-the-badge" alt="License DSRL v1.0"></a>
  <img src="https://img.shields.io/badge/Minecraft-26.3-brightgreen?style=for-the-badge" alt="Minecraft 26.3">
</p>
<h2>Keep Gear</h2>
<blockquote><p><strong>"A balanced middle ground between ruthless item loss and cheat-like keepInventory."</strong></p></blockquote>
<p>Vanilla Minecraft forces a harsh all-or-nothing choice on death: lose every enchanted tool and armor piece to lava, or enable <code>/gamerule keepInventory true</code> and remove death risk completely.</p>
<p><strong>Keep Gear</strong> preserves your core equipment on death based on configurable item categories, applies optional durability wear and XP retention rules, and drops resources, consumables, and loose loot at your death location just like vanilla.</p>
<p>Part of the <strong>Vanilla Outsider Collection</strong> — mods designed to refine vanilla gameplay mechanics.</p>
<blockquote><p><strong>1 Jar 1 Version Policy &amp; Dependencies:</strong> - <strong>1 Jar 1 Version Policy:</strong> I build dedicated versioned releases targeting specific Minecraft anchors (<code>26.3</code>). Download the exact build matching your Minecraft version. - <strong>Required Dependencies:</strong> Requires <strong><a href="https://modrinth.com/mod/fabric-api">Fabric API</a></strong> and <strong><a href="https://modrinth.com/mod/dasik-library">Dasik Library</a></strong> (<code>>=1.11.2</code> on <code>26.3</code>). - <strong>Optional Mod Support:</strong> Includes reflection-safe detection for <strong>Trinkets</strong> and runs cleanly on dedicated servers without optional client mods installed.</p></blockquote>
<hr>
<h2>Features</h2>
<h3>Category-Based Death Preservation</h3>
<p>Each player death is evaluated by <code>ItemPreservationEngine</code> across your inventory and transferred safely across respawn via <code>PlayerDropEquipmentMixin</code> and <code>ServerPlayerRespawnMixin</code>:</p>
<table>
  <thead>
    <tr>
      <th>Category</th>
      <th>GameRule Toggle</th>
      <th>Default</th>
      <th>Behavior</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><strong>Armor</strong></td>
      <td><code>vanilla-outsider-keep-gear:keep_armor</code></td>
      <td><code>true</code></td>
      <td>Keeps equipped helmets, chestplates, leggings, and boots</td>
    </tr>
    <tr>
      <td><strong>Weapons</strong></td>
      <td><code>vanilla-outsider-keep-gear:keep_weapons</code></td>
      <td><code>true</code></td>
      <td>Keeps swords, bows, crossbows, tridents, and maces</td>
    </tr>
    <tr>
      <td><strong>Tools</strong></td>
      <td><code>vanilla-outsider-keep-gear:keep_tools</code></td>
      <td><code>true</code></td>
      <td>Keeps pickaxes, axes, shovels, hoes, shears, fishing rods, and tools</td>
    </tr>
    <tr>
      <td><strong>Shields</strong></td>
      <td><code>vanilla-outsider-keep-gear:keep_shields</code></td>
      <td><code>true</code></td>
      <td>Keeps shields across death</td>
    </tr>
    <tr>
      <td><strong>Elytra</strong></td>
      <td><code>vanilla-outsider-keep-gear:keep_elytra</code></td>
      <td><code>true</code></td>
      <td>Keeps Elytra across death</td>
    </tr>
    <tr>
      <td><strong>Containers</strong></td>
      <td><code>vanilla-outsider-keep-gear:keep_containers</code></td>
      <td><code>false</code></td>
      <td>Optional toggle for shulker boxes and whitelisted storage containers</td>
    </tr>
    <tr>
      <td><strong>Consumables</strong></td>
      <td><code>vanilla-outsider-keep-gear:keep_consumables</code></td>
      <td><code>false</code></td>
      <td>Optional toggle for food and potions</td>
    </tr>
    <tr>
      <td><strong>Resources</strong></td>
      <td><code>vanilla-outsider-keep-gear:keep_resources</code></td>
      <td><code>false</code></td>
      <td>Optional toggle for raw ores, blocks, and non-durable materials</td>
    </tr>
    <tr>
      <td><strong>Curse of Binding</strong></td>
      <td><code>vanilla-outsider-keep-gear:keep_binding_curse</code></td>
      <td><code>true</code></td>
      <td>Keeps Curse of Binding gear on respawn</td>
    </tr>
  </tbody>
</table>
<h3>Balanced Durability Tax &amp; Echo Shard Insurance</h3>
<ul>
  <li><strong>Durability Wear Penalty:</strong> Preserved damageable items lose a configurable percentage of maximum durability (<code>vanilla-outsider-keep-gear:penalty_enabled</code>, default <code>10%</code> via <code>vanilla-outsider-keep-gear:penalty_percent</code>).</li>
  <li><strong>Enchantment Wear:</strong> Optional extra wear per enchantment level on kept gear (<code>vanilla-outsider-keep-gear:enchantment_penalty_enabled</code>, default <code>true</code>, <code>+0.1%</code> base multiplier per level in <code>config/vanilla-outsider-keep-gear.json</code>).</li>
  <li><strong>Echo Shard Insurance:</strong> When <code>vanilla-outsider-keep-gear:use_echo_shard</code> is <code>true</code>, carrying an <strong>Echo Shard</strong> consumes one shard on death to negate all durability wear.</li>
  <li><strong>XP Retention:</strong> Keep a configurable share of total XP (<code>vanilla-outsider-keep-gear:xp_enabled</code> = <code>true</code>, <code>vanilla-outsider-keep-gear:xp_percent</code> = <code>20%</code>) and drop leftover XP orbs (<code>vanilla-outsider-keep-gear:xp_drop_remaining</code> = <code>true</code>).</li>
</ul>
<h3>Global Defaults &amp; Live In-Game Commands (<code>/keepgear</code>)</h3>
<p><code>config/vanilla-outsider-keep-gear.json</code> stores global defaults (including item blacklists/whitelists, dimension blacklists, void/PvP rules, and feedback toggles), while <strong>17 per-world GameRules</strong> let every world override behavior live:</p>
<table>
  <thead>
    <tr>
      <th>Command</th>
      <th>Description</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><code>/keepgear status</code></td>
      <td>Inspect active master toggle, category rules, durability penalty, Echo Shard insurance, and XP retention</td>
    </tr>
    <tr>
      <td><code>/keepgear get <rule></code></td>
      <td>Query a Keep Gear parameter</td>
    </tr>
    <tr>
      <td><code>/keepgear set <rule> <value></code></td>
      <td>Update any setting live with tab completion</td>
    </tr>
    <tr>
      <td><code>/keepgear reload</code></td>
      <td>Reload <code>config/vanilla-outsider-keep-gear.json</code> from disk</td>
    </tr>
    <tr>
      <td><code>/keepgear reset</code></td>
      <td>Restore default configuration values</td>
    </tr>
  </tbody>
</table>
<hr>
<h2>Configuration Summary</h2>
<p>All 17 GameRules registered by <code>KeepGearGameRules</code>:</p>
<ul>
  <li><code>vanilla-outsider-keep-gear:enabled</code> (<code>true</code>)</li>
  <li><code>vanilla-outsider-keep-gear:keep_armor</code> (<code>true</code>)</li>
  <li><code>vanilla-outsider-keep-gear:keep_weapons</code> (<code>true</code>)</li>
  <li><code>vanilla-outsider-keep-gear:keep_tools</code> (<code>true</code>)</li>
  <li><code>vanilla-outsider-keep-gear:keep_shields</code> (<code>true</code>)</li>
  <li><code>vanilla-outsider-keep-gear:keep_elytra</code> (<code>true</code>)</li>
  <li><code>vanilla-outsider-keep-gear:keep_containers</code> (<code>false</code>)</li>
  <li><code>vanilla-outsider-keep-gear:keep_consumables</code> (<code>false</code>)</li>
  <li><code>vanilla-outsider-keep-gear:keep_resources</code> (<code>false</code>)</li>
  <li><code>vanilla-outsider-keep-gear:penalty_enabled</code> (<code>true</code>)</li>
  <li><code>vanilla-outsider-keep-gear:penalty_percent</code> (<code>10</code>)</li>
  <li><code>vanilla-outsider-keep-gear:enchantment_penalty_enabled</code> (<code>true</code>)</li>
  <li><code>vanilla-outsider-keep-gear:use_echo_shard</code> (<code>true</code>)</li>
  <li><code>vanilla-outsider-keep-gear:keep_binding_curse</code> (<code>true</code>)</li>
  <li><code>vanilla-outsider-keep-gear:xp_enabled</code> (<code>true</code>)</li>
  <li><code>vanilla-outsider-keep-gear:xp_percent</code> (<code>20</code>)</li>
  <li><code>vanilla-outsider-keep-gear:xp_drop_remaining</code> (<code>true</code>)</li>
</ul>
<hr>
<h2>Compatibility &amp; Supported Anchors</h2>
<table>
  <thead>
    <tr>
      <th>Dimension</th>
      <th>Status</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><strong>Singleplayer &amp; Multiplayer</strong></td>
      <td>Server-side death/respawn handling</td>
    </tr>
    <tr>
      <td><strong>MC <code>26.3</code></strong></td>
      <td>Supported (<code>1.2.7+26.3</code>, Java <code>25</code>, Fabric Loader <code>>=0.19.5</code>, Dasik Library <code>>=1.11.2</code>)</td>
    </tr>
    <tr>
      <td><strong>Trinkets</strong></td>
      <td>Reflection-safe optional detection</td>
    </tr>
  </tbody>
</table>
<hr>
<h2>Install Instructions</h2>
<ol>
  <li>Install Fabric Loader, <strong><a href="https://modrinth.com/mod/fabric-api">Fabric API</a></strong>, and <strong><a href="https://modrinth.com/mod/dasik-library">Dasik Library</a></strong>.</li>
  <li>Place the <strong>Keep Gear</strong> JAR matching your Minecraft version inside <code>mods/</code>.</li>
  <li>Adjust defaults in <code>config/vanilla-outsider-keep-gear.json</code> or live in-world via <code>/gamerule</code> and <code>/keepgear</code>.</li>
</ol>
<hr>
<h2>Support &amp; Credits</h2>
<p align="center">
  <a href="https://ko-fi.com/dasikigaijin/tip"><img src="https://img.shields.io/badge/Ko--fi-Support%20Me-FF5E5B?style=for-the-badge&amp;logo=ko-fi&amp;logoColor=white" alt="Ko-fi"></a>
  <a href="https://sociabuzz.com/dasikigaijin/tribe"><img src="https://img.shields.io/badge/SocioBuzz-Local_Support-7BB32E?style=for-the-badge" alt="SocioBuzz"></a>
  <a href="https://saweria.co/DasikIgaijinn"><img src="https://img.shields.io/badge/Saweria-Local_Support-FFA500?style=for-the-badge" alt="Saweria"></a>
</p>
<blockquote><p><strong>Indonesian Users:</strong> SocioBuzz and Saweria support local payment methods (Gopay, OVO, Dana, etc.) if you want to support me without using PayPal or Ko-fi.</p></blockquote>
<table>
  <thead>
    <tr>
      <th>Role</th>
      <th>Author / Link</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><strong>Creator / Author</strong></td>
      <td><strong>Dasik</strong> (Rifaditya)</td>
    </tr>
    <tr>
      <td><strong>Community</strong></td>
      <td><a href="https://discord.gg/EV99bgAFqb">Official Discord</a></td>
    </tr>
    <tr>
      <td><strong>Collection</strong></td>
      <td>Vanilla Outsider Collection</td>
    </tr>
    <tr>
      <td><strong>License</strong></td>
      <td><a href="https://rifaditya.github.io/DSRL/license.html">Dasik Source-on-Request License (DSRL v1.0)</a></td>
    </tr>
    <tr>
      <td><strong>Source &amp; Issues</strong></td>
      <td><a href="https://github.com/Rifaditya/Vanilla-Outsider-Keep-Gear">GitHub Repository</a></td>
    </tr>
    <tr>
      <td><strong>Documentation</strong></td>
      <td><a href="https://dasik-mc-studio.pages.dev/vanilla-outsider-keep-gear/">Official Studio Docs</a></td>
    </tr>
  </tbody>
</table>
<blockquote><p><strong>Modpack Permissions &amp; Distribution:</strong><br> You are welcome to include this mod in any modpack on active official platforms. However, the mod file must be downloaded directly through official distribution channels (<strong>Modrinth</strong> or <strong>CurseForge</strong>). Re-uploading, mirroring, or redistributing the original mod JAR to third-party mirror sites, scraper portals, or unauthorized launchers is prohibited. <br><br> <strong>License &amp; Fork Guidelines (DSRL v1.0):</strong><br> This project is licensed under <a href="https://rifaditya.github.io/DSRL/license.html"><strong>DSRL v1.0</strong></a>. Substantial forks or community ports must credit Dasik (Rifaditya), remain under <strong>DSRL v1.0</strong>, and use a distinct name, ID, and icon.<br> <strong>Zero-change 1:1 re-uploads or clone forks without meaningful functional changes are not permitted.</strong></p></blockquote>
<hr>
<p align="center">
  <strong>Made for the Minecraft community</strong><br>
  <em>Part of the Vanilla Outsider Collection</em><br>
  <em>Description last updated: December 16, 2026</em>
</p>