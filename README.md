![Better Librarians](docs/img/page/title.png)

<p align="center">
  <a href="https://www.curseforge.com/minecraft/mc-mods/better-librarians"><img src="https://img.shields.io/curseforge/dt/1728734?style=flat-square&logo=curseforge&logoColor=white&label=downloads&color=F16436" alt="CurseForge downloads"></a>
  <a href="https://www.curseforge.com/minecraft/mc-mods/better-librarians/files"><img src="https://img.shields.io/badge/Minecraft-26.1%20--%2026.4-62B47A?style=flat-square" alt="Minecraft 26.1 to 26.4"></a>
  <img src="https://img.shields.io/badge/loaders-Fabric%2C%20Forge%2C%20NeoForge-1E88E5?style=flat-square" alt="Fabric, Forge, NeoForge">
  <img src="https://img.shields.io/badge/side-client%2C%20server%20optional-8E44AD?style=flat-square" alt="Client side, server optional">
  <img src="https://img.shields.io/badge/Java-25-E76F00?style=flat-square&logo=openjdk&logoColor=white" alt="Java 25">
  <a href="https://www.curseforge.com/minecraft/mc-mods/mycel"><img src="https://img.shields.io/badge/requires-Mycel-F16436?style=flat-square&logo=curseforge&logoColor=white" alt="Requires Mycel"></a>
  <a href="https://wiki.mycelium-gg.org/betterlibrarians/"><img src="https://img.shields.io/badge/docs-wiki-0A7BBB?style=flat-square" alt="Docs on the wiki"></a>
  <a href="https://github.com/MyCelium-GG/Better-Librarians/blob/main/LICENSE"><img src="https://img.shields.io/github/license/MyCelium-GG/Better-Librarians?style=flat-square&color=F2C14E" alt="License"></a>
</p>

<p align="center">
  <a href="https://wiki.mycelium-gg.org/betterlibrarians/"><img src="docs/img/page/b-wiki.png" alt="Wiki" height="45"></a>
  <a href="https://www.curseforge.com/minecraft/mc-mods/mycel"><img src="docs/img/page/b-mycel.png" alt="Get Mycel" height="45"></a>
</p>

![A librarian's card: Mending for 24 and Sharpness V for 31 emeralds, 2 trades sold out, restocks in 0:43](docs/img/page/restock-card.png)

![What it does](docs/img/page/h-what-it-does.png)

You have a hall full of librarians and no idea anymore who sells Mending. Better Librarians remembers it for you. Look at a librarian and a small card shows their books and prices, without opening the trading screen.

The card also shows their level. Books at their highest level are gold, the rest are white. A villager is remembered from the first time you open their trades, and that stays saved after a restart.

![Search all your librarians](docs/img/page/h-search-all-your-librarians.png)

Press **K** and type what you need, for example "mending". You see everyone who sells it, cheapest first, with distance and direction. Make one glow and walk straight to them.

Each world and each server has its own list, so nothing gets mixed up.

![The librarian list searched for mending: two librarians sell it, cheapest first](docs/img/page/search.png)

![Know when they restock](docs/img/page/h-know-when-they-restock.png)

A trade is sold out and you don't know how long to wait? The card and the trading screen show the time until the next restock. This works for every villager with a job, not only librarians.

It also tells you when a villager can't restock at all, for example because the lectern is too far away from their cell.

![The trading screen with 2 trades sold out and Restocks in 0:45 under it](docs/img/page/restock-trades.png)

![Give them names](docs/img/page/h-give-them-names.png)

Look at a villager and type `/vname` with a name to rename them without a name tag. Colors work too, and `/vname clear` takes the name off again.

![How to install](docs/img/page/h-how-to-install.png)

Put Better Librarians and Mycel, the small library all our mods use, into your mods folder. On Fabric you also need Fabric API. It runs in your own game and works on every server. If the server has it too, the restock times are exact. Otherwise they are an estimate. In singleplayer they are always exact.

- **Minecraft**: 26.1 to 26.4
- **Loaders**: Fabric, Forge and NeoForge
- **Java**: 25
- **Languages**: English, German, Spanish, French, Dutch, Brazilian Portuguese, Russian, Polish, Italian, Japanese, Simplified Chinese

![Settings](docs/img/page/h-settings.png)

The settings are in `config/betterlibrarians.json`. You can also change them in game: from the mod list, on Fabric with Mod Menu, or with `/mycel set betterlibrarians`.

| Key | Default | What it does |
| --- | --- | --- |
| `enabled` | `true` | Master switch. Set it to `false` and the title card and renames disappear (original nameplates are restored) until you flip it back. |
| `showLevel` | `true` | Append the enchantment level to each book (`Sharpness V` vs plain `Sharpness`). |
| `highlightMaxLevel` | `true` | Draw max-level books in gold and lower levels in white. Turn it off and every book renders white. |
| `maxBooks` | `6` | Maximum books listed on the card, from 1 to 12. Extra books collapse into an …and N more line. |
| `showUncataloguedHint` | `true` | Show an Open its trades once to see its books hint for librarians whose books are still unknown. Turn it off and uncatalogued librarians only show the restock timer, if it knows anything. |
| `restockTimer` | `true` | Show the restock timer on the card, under the trading screen and in the librarian list. On a server, this also decides whether the server sends restock times to players. |
| `restockAllJobs` | `true` | Show the restock timer for every working villager. Off: librarians only. |

![Anonymous stats](docs/img/page/h-anonymous-stats.png)

Better Librarians can send anonymous stats and errors in its own code. In your own game a screen asks you first, and nothing is sent before you agree. On servers it is on unless the owner sets `shareStats` and `shareErrors` to `false` in `config/mycel.json`. Nothing is sent on the very first start. [What is sent](https://wiki.mycelium-gg.org/privacy#stats-betterlibrarians)

Every detail is on the wiki.

<p align="center">
  <a href="https://wiki.mycelium-gg.org/betterlibrarians/"><img src="docs/img/page/b-wiki.png" alt="Wiki" height="45"></a>
  <a href="https://www.curseforge.com/minecraft/mc-mods/mycel"><img src="docs/img/page/b-mycel.png" alt="Get Mycel" height="45"></a>
</p>

![More from MyCelium](docs/img/page/h-more-from-mycelium.png)

<p align="center">
  <a href="https://www.curseforge.com/minecraft/mc-mods/anvil-cost-calculator"><img src="docs/img/page/b-anvil-cost-calculator.png" alt="Anvil Cost Calculator" height="45"></a>
  <a href="https://www.curseforge.com/minecraft/mc-mods/brewing-plus"><img src="docs/img/page/b-brewing.png" alt="Brewing+" height="45"></a>
  <a href="https://www.curseforge.com/minecraft/mc-mods/instant-xp-pickup"><img src="docs/img/page/b-instantxp.png" alt="InstantXP" height="45"></a>
</p>
