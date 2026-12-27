[1.0.7]

**Added**
* Wolves will not also eat raw and cooked Reindeer

**Fixed**
* Stripped Arolla Pine Logs and Wood could not be used in recipes that used common tags
* Arolla Pine Fences, Fence Gates, Windows and Window Panes, Reindeer meat and the Winter Magic Music Disc were missing from the common tags _as well!_
* The Homespun Carpet was not recognized as a carpet
* Hoarfrost Grass and Tall Hoarfrost Grass blocked trees from growing and Bookshelves from powering an Enchanting Table

***

[1.0.6]

**Added**
* Arolla Pine furniture (Table, Chair, Cabinet, Wall Cabinet, Cooking Aisle, Dresser, Wardrobe, Sofa and Washbasin) can now be used as furnace fuel
* Arolla Pine Saplings can now be composted

**Changed**
* Arolla Pine Leaves are now mined faster with a hoe
* Hoarfrost Grass and Tall Hoarfrost Grass no longer count as flowers
* The config screen now shows the new Alpine Whispers logo

**Fixed**
* Arolla Pine Saplings could not be placed in a Flower Pot
* Breaking Tree Baubles only dropped the leaves, the baubles themselves were lost
* The Star Topper did not count Tree Baubles directly below it as part of a decorated tree
* Sink, Bathtub, Privy and Arolla Pine Smoker dropped nothing when broken with a pickaxe
* The Arolla Pine Bed was not recognized as a bed by other mods and tags
* Wrong German names for the Snow Gentian and the Potted Christmas Rose
* Missing German translations, mainly in the config screen and advancements

***

[1.0.5]

**Changed**
* Foundation is no longer bundled inside the mod. It is now a separate required download, Modrinth and CurseForge install it automatically
* The creative tab tooltip now has a colored frame and shows the mod id, like the other Let's Do mods
* The config was reorganized to match the other Let's Do mods. Options were renamed, so existing settings reset to their defaults once. The Bathtub fill time is now set in ticks instead of seconds
* Frosty brick tooltips now show the controls like the other Let's Do mods
* Items and blocks now show their rarity in the tooltip, like the other Let's Do mods

**Added**
* Brazilian Portuguese translation (thanks to Brun333rp)

**Fixed**
* Some blocks were missing their models and names when the mod was built from source
* Layered Alpine Gneiss Bricks could be duplicated in the Stonecutter. They are now cut from Alpine Gneiss Bricks instead

***
[1.0.4]

**Changed**
* Migrated to Foundation; the Fireplace Cornice now uses Foundation's shared mimic block rendering.
* Sink and Washbasin reworked: right-click with an empty hand opens or closes the tap, which slowly fills the basin over three water levels with an animated water surface. Buckets and bottles fill or drain it level by level.
* Snow Globe now has its own snowflake particles that settle gently when idle and swirl into a proper storm when shaken hard.
* Bathtub water now pours from the faucet, steams (more so in snowy biomes) and drips after filling.
* Snow fog in snowy biomes reworked: a light mountain haze, thicker mist in the morning, at night, during snowfall and blizzards and in valleys, and denser fog in Groves.
* Winter Hat recipe now yields 1 instead of 4.
* Fabric now requires Cloth Config.

**Fixed**
* Garland corners not connecting properly and hitboxes not matching the rendered model.
* Garland blocking light and culling neighboring block faces.
* Tree Baubles placement sound not being heard by the placing player.

**Added**
* Star Topper on top of a decorated tree sends waves of sparkles through its Fairy Lights, Tree Baubles and Garlands at night, with a soft chime. A redstone signal lights it up during the day as well.
* Info overlay when looking at a Privy, showing its contents and grinding progress.
* NeoForge & Fabric config (Mod Menu on Fabric) for snow fog, Grove weather (drifting snow, avalanches, ambience), Bathtub (fill time, washing off effects, zombies turning into Drowned, steam), Star Topper and the info overlay.
* German (`de_de`) translations for all new entries.

***

[1.0.3]

**Fixed**
* Fixed the shear_alpine_sheep achievement (thanks to Tefnya).
* Mossy Alpine Gneiss Bricks dropping regular Alpine Gneiss Bricks instead of themselves.
* Stripped Arolla Pine Log dropping Stripped Arolla Pine Wood instead of itself.
* Mossy Layered Alpine Gneiss Bricks recipes (moss block & vine) using regular bricks instead of Layered Alpine Gneiss Bricks.
* Arolla Pine Log and Arolla Pine Wood not being strippable with an axe on Fabric.
* Arolla Pine Window Pane sharing its recipe with the Arolla Pine Trapdoor; it now crafts from the Arolla Pine Window.
* Arolla Pine Wall Cabinet and Arolla Pine Cooking Aisle sharing the same recipe.
* Icicles playing dirt sounds instead of glass/ice sounds when placed or broken.
* Winter Hat stacking up to 64 instead of 1.
* Breaking the top half of a Wardrobe deleting the armor stored inside instead of dropping it.
* Items absorbed by a Privy being lost permanently if the Privy was broken before they finished processing.
* Sofa and Privy occasionally ejecting the sitting player and blocking further use due to unrelated neighboring block updates.
* Sink and Washbasin spawning tinted blue break particles regardless of whether they were filled.
* Bathtub emitting a constant stream of splash/bubble particles for as long as it stayed filled, tanking framerate when in view.
* Storage containers (Wardrobe, Privy) not implementing `Clearable`, allowing item duplication via Create's Sable physics contraptions.
* Winter Hat rendering as a jumbled, broken texture on Fabric due to a missing armor renderer (NeoForge only had this wired up).

**Added**
* Japanese (`ja_jp`) translation (thanks to Anpan715).
* Italian (`it_it`) translation (thanks to Serenautilus).
* Russian (`ru_ru`) translation (thanks to Tefnya).

***

[1.0.2]

**Fixed**
* Placing a Fireplace Cornice causing a crash when using Indium / Sodium. 

***

[1.0.1]

**Fixed**
* Fixed a client-side crash when rendering the Fireplace Cornice 

**Added**
* NeoForge & Fabric config to remove the Fog Effect in SnowyBiomes.

***

[1.0.0]

**Initial Release**

***
