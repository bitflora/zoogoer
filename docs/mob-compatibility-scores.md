# Additional mob compatibility

Scores use existing animals first and the closest existing creature category otherwise. The comparisons below are balance choices, not claims that different species are identical. All IDs were checked against entity registry constants in the listed release archives. Base scores are explicit for every supported mob; specialist scores replace base scores for that visitor type. Other specialists retain their normal base-score fallback.

| Verified release | Minecraft |
| --- | --- |
| [Unusual Fish 1.1.13](https://www.curseforge.com/minecraft/mc-mods/unusual-fish/files/8326460) | 1.21.1 |
| [Critters and Companions 2.7.0](https://www.curseforge.com/minecraft/mc-mods/critters-and-companions/files/8646976) | 1.21.1 |
| [Alex’s Caves 2.0.2](https://www.curseforge.com/minecraft/mc-mods/alexs-caves/files/5848216) | 1.20.1 |
| [Upgrade Aquatic 7.0.2](https://www.curseforge.com/minecraft/mc-mods/upgrade-aquatic/files/8892693) | 1.21.1 |
| [Environmental 5.0.1](https://www.curseforge.com/minecraft/mc-mods/environmental/files/7122147) | 1.21.1 |

Alex’s Caves 2.0.2 targets Minecraft 1.20.1. Its optional score data is included, but that archive cannot be loaded in this checkout’s 1.21.1 instance. The other verified releases target 1.21.1. No mod is added as a required dependency.

Vehicles, blocks, projectiles, alternate skins, and multipart segments receive no independent animal scores. Boundroid’s living winch helper is explicitly scored zero to prevent duplicate credit. Ordinary modern aquatic species use modern animal comparisons; extinct animals retain the existing prehistoric scale. Insects do not receive bird scores, bats are mammals, and Overworld cave creatures do not receive other-dimension scores.

## Unusual Fish 1.1.13

| Visitor | Mob IDs (namespace `unusualfishmod`) | Score | Existing comparison | Reason |
| --- | --- | ---: | --- | --- |
| base | `aero_mono`, `amber_goby`, `bark_angelfish`, `beaked_herring`, `blindsailfin`, `blizzardfin`, `circus`, `copperflame`, `crimsonshell`, `deep_crawler`, `demon_herring`, `drooping_gourami`, `duality_damselfish`, `eyelash`, `forkfish`, `frostyfin`, `hatchet_fish`, `kalappa`, `mossthorn`, `picklefish`, `pinkfin`, `rhino_tetra`, `ripper`, `sailor_barb`, `sea_mosquito`, `sea_pancake`, `sea_spider`, `shockcat`, `skipper`, `sneep_snorp`, `spindlefish`, `squoddle`, `stout_bichir`, `tiger_puffer`, `tribble`, `triple_twirl_pleco`, `trumpet_squid`, `zebra_cornetfish` | 1 | General visitor fallback | Ordinary fish and small aquatic creatures |
| fish_lover | `aero_mono`, `amber_goby`, `bark_angelfish`, `beaked_herring`, `blindsailfin`, `blizzardfin`, `circus`, `copperflame`, `crimsonshell`, `deep_crawler`, `demon_herring`, `drooping_gourami`, `duality_damselfish`, `eyelash`, `forkfish`, `frostyfin`, `hatchet_fish`, `kalappa`, `mossthorn`, `picklefish`, `pinkfin`, `rhino_tetra`, `ripper`, `sailor_barb`, `sea_mosquito`, `sea_pancake`, `sea_spider`, `shockcat`, `skipper`, `sneep_snorp`, `spindlefish`, `squoddle`, `stout_bichir`, `tiger_puffer`, `tribble`, `triple_twirl_pleco`, `trumpet_squid`, `zebra_cornetfish` | 2 | fish_lover/minecraft.json: `minecraft:cod` |  |
| base | `clownthorn_shark`, `roughback_guitarfish`, `spoon_shark`, `jungleshark` | 2 | base/alexsmobs.json: `alexsmobs:hammerhead_shark` | Sharks and guitarfish |
| fish_lover | `clownthorn_shark`, `roughback_guitarfish`, `spoon_shark`, `jungleshark` | 4 | fish_lover/alexsmobs.json: `alexsmobs:hammerhead_shark` | Sharks and guitarfish |
| base | `wizard_jelly` | 3 | base/alexsmobs.json: `alexsmobs:comb_jelly` | Jellyfish |
| fish_lover | `wizard_jelly` | 6 | fish_lover/alexsmobs.json: `alexsmobs:comb_jelly` | Jellyfish |
| base | `brick_snail`, `blackcap_snail`, `muddytop` | 0.8 | base/alexsmobs.json: `alexsmobs:banana_slug` | Small aquatic snails |
| fish_lover | `brick_snail`, `blackcap_snail`, `muddytop` | 1.6 | fish_lover/alexsmobs.json: `alexsmobs:triops` | Small aquatic snails |
| base | `freshwater_mantis` | 2 | base/alexsmobs.json: `alexsmobs:mantis_shrimp` | Mantis crustacean |
| fish_lover | `freshwater_mantis` | 4 | fish_lover/alexsmobs.json: `alexsmobs:mantis_shrimp` | Mantis crustacean |
| base | `coral_skrimp`, `porcupine_lobsta` | 1 | base/alexsmobs.json: `alexsmobs:lobster` | Small crustaceans |
| fish_lover | `coral_skrimp`, `porcupine_lobsta` | 2 | fish_lover/alexsmobs.json: `alexsmobs:lobster` | Small crustaceans |
| base | `celestial` | 5 | base/alexsmobs.json: `alexsmobs:cosmic_cod` | Magical fish |
| fish_lover | `celestial` | 15 | fish_lover/alexsmobs.json: `alexsmobs:cosmic_cod` | Magical fish |
| base | `rootball` | 2 | base/alexsmobs.json: `alexsmobs:gorilla` | Unusual aquatic monster; approximate existing medium creature scale |
| fish_lover | `rootball` | 4 | fish_lover/alexsmobs.json: `alexsmobs:mantis_shrimp` | Unusual aquatic monster; approximate existing medium creature scale |
| base | `prawn` | 2 | base/alexsmobs.json: `alexsmobs:mantis_shrimp` | Hostile crustacean |
| fish_lover | `prawn` | 4 | fish_lover/alexsmobs.json: `alexsmobs:mantis_shrimp` | Hostile crustacean |
| base | `gnasher` | 2 | base/alexsmobs.json: `alexsmobs:hammerhead_shark` | Predatory fish |
| fish_lover | `gnasher` | 4 | fish_lover/alexsmobs.json: `alexsmobs:hammerhead_shark` | Predatory fish |
| base | `volt_angler` | 1.5 | base/alexsmobs.json: `alexsmobs:blobfish` | Deep sea fish |
| fish_lover | `volt_angler` | 3 | fish_lover/alexsmobs.json: `alexsmobs:blobfish` | Deep sea fish |
| monster_watcher | `prawn`, `rootball` | 4 | monster_watcher/alexsmobs.json: `alexsmobs:rocky_roller` | Hostile creature comparison; both extend Monster in the release |

## Critters and Companions 2.7.0

| Visitor | Mob IDs (namespace `crittersandcompanions`) | Score | Existing comparison | Reason |
| --- | --- | ---: | --- | --- |
| base | `ferret`, `leaf_insect`, `dragonfly`, `stag_beetle`, `stick_bug` | 1 | General visitor fallback | Small mammals and exhibit insects |
| base | `jumping_spider` | 1 | base/alexsmobs.json: `alexsmobs:centipede_head` | Small arthropod |
| base | `ladybug`, `roly_poly`, `weevil` | 0.2 | base/alexsmobs.json: `alexsmobs:cockroach` | Small insects and isopods |
| base | `snail`, `sea_bunny` | 0.8 | base/alexsmobs.json: `alexsmobs:banana_slug` | Small gastropods |
| base | `dumbo_octopus` | 2 | base/alexsmobs.json: `alexsmobs:mimic_octopus` |  |
| fish_lover | `dumbo_octopus` | 4 | fish_lover/alexsmobs.json: `alexsmobs:mimic_octopus` |  |
| base | `koi_fish` | 1 | General visitor fallback |  |
| fish_lover | `koi_fish` | 2 | fish_lover/zawa.json: `zawa:african_lake_cichlid` |  |
| base | `otter` | 1.5 | base/alexsmobs.json: `alexsmobs:seal` |  |
| fish_lover | `otter` | 2 | fish_lover/alexsmobs.json: `alexsmobs:seal` | Semiaquatic mammal |
| base | `red_panda` | 5 | base/minecraft.json: `minecraft:panda` | Panda comparison |
| base | `shima_enaga` | 1 | base/alexsmobs.json: `alexsmobs:blue_jay` |  |
| bird | `shima_enaga` | 2 | bird/alexsmobs.json: `alexsmobs:blue_jay` |  |
| fish_lover | `sea_bunny` | 1.6 | fish_lover/alexsmobs.json: `alexsmobs:triops` | Small aquatic invertebrate |
| monster_watcher | `jumping_spider` | 2 | monster_watcher/minecraft.json: `minecraft:spider` | Same spider category, without a hostility bonus |

## Alex’s Caves 2.0.2

| Visitor | Mob IDs (namespace `alexscaves`) | Score | Existing comparison | Reason |
| --- | --- | ---: | --- | --- |
| base | `atlatitan`, `grottoceratops`, `relicheirus`, `subterranodon`, `tremorsaurus`, `vallumraptor`, `trilocaris` | 8 | base/fossil.json: `fossil:` | Prehistoric fauna |
| bird | `subterranodon`, `relicheirus`, `vallumraptor` | 10 | bird/unusualprehistory.json: `unusualprehistory:veloci` | Pterosaur and feathered dinosaurs |
| fish_lover | `trilocaris` | 10 | fish_lover/unusualprehistory.json: `marvelous_menagerie:trilobite` |  |
| monster_watcher | `tremorsaurus` | 10 | monster_watcher/unusualprehistory.json: `unusualprehistory:rex` |  |
| base | `luxtructosaurus`, `tremorzilla` | 20 | base/alexsmobs.json: `alexsmobs:void_worm` | Giant boss-scale creatures |
| monster_watcher | `luxtructosaurus`, `tremorzilla` | 40 | monster_watcher/alexsmobs.json: `alexsmobs:void_worm` |  |
| base | `boundroid`, `magnetron`, `teletor`, `watcher`, `brainiac` | 6 | base/alexsmobs.json: `alexsmobs:murmur` | Large or unusual cave monsters |
| monster_watcher | `boundroid`, `magnetron`, `teletor`, `watcher`, `brainiac` | 12 | monster_watcher/alexsmobs.json: `alexsmobs:murmur` |  |
| base | `ferrouslime`, `nucleeper` | 1 | General visitor fallback | Slime and creeper counterparts |
| monster_watcher | `ferrouslime` | 4 | monster_watcher/minecraft.json: `minecraft:slime` |  |
| monster_watcher | `nucleeper`, `gumbeeper` | 3 | monster_watcher/minecraft.json: `minecraft:creeper` |  |
| base | `notor`, `corrodent` | 2 | base/alexsmobs.json: `alexsmobs:rocky_roller` | Small unusual cave creatures |
| monster_watcher | `notor`, `corrodent` | 4 | monster_watcher/alexsmobs.json: `alexsmobs:rocky_roller` |  |
| base | `gammaroach` | 1 | base/alexsmobs.json: `alexsmobs:centipede_head` |  |
| monster_watcher | `gammaroach` | 2 | monster_watcher/alexsmobs.json: `alexsmobs:centipede_head` |  |
| base | `raycat` | 5 | base/quark.json: `quark:foxhound` | Mutated pet, compared with unusual canine |
| base | `radgill`, `sweetish_fish` | 1 | General visitor fallback |  |
| fish_lover | `radgill`, `sweetish_fish` | 2 | fish_lover/minecraft.json: `minecraft:cod` |  |
| base | `lanternfish`, `tripodfish` | 1.5 | base/alexsmobs.json: `alexsmobs:blobfish` |  |
| fish_lover | `lanternfish`, `tripodfish` | 3 | fish_lover/alexsmobs.json: `alexsmobs:blobfish` |  |
| base | `sea_pig` | 0.8 | base/alexsmobs.json: `alexsmobs:triops` |  |
| fish_lover | `sea_pig` | 1.6 | fish_lover/alexsmobs.json: `alexsmobs:triops` | Small benthic invertebrate |
| base | `gossamer_worm` | 3 | base/alexsmobs.json: `alexsmobs:comb_jelly` |  |
| fish_lover | `gossamer_worm` | 6 | fish_lover/alexsmobs.json: `alexsmobs:comb_jelly` | Unusual soft-bodied marine animal |
| base | `hullbreaker` | 8 | base/fossil.json: `fossil:` |  |
| fish_lover | `hullbreaker` | 10 | fish_lover/fossil.json: `fossil:magalodon` |  |
| monster_watcher | `hullbreaker` | 15 | monster_watcher/fossil.json: `fossil:magalodon` |  |
| base | `deep_one`, `deep_one_knight`, `deep_one_mage`, `underzealot` | 6 | base/alexsmobs.json: `alexsmobs:underminer` | Humanoid cave creatures |
| monster_watcher | `deep_one`, `underzealot` | 6 | monster_watcher/minecraft.json: `minecraft:pillager` |  |
| monster_watcher | `deep_one_knight` | 6.1 | monster_watcher/minecraft.json: `minecraft:vindicator` |  |
| monster_watcher | `deep_one_mage` | 6.5 | monster_watcher/minecraft.json: `minecraft:evoker` |  |
| base | `mine_guardian` | 4 | base/alexsmobs.json: `alexsmobs:skelewag` |  |
| fish_lover | `mine_guardian` | 5 | fish_lover/minecraft.json: `minecraft:guardian` |  |
| monster_watcher | `mine_guardian` | 10 | monster_watcher/minecraft.json: `minecraft:guardian` |  |
| base | `gloomoth` | 1 | base/alexsmobs.json: `alexsmobs:tarantula_hawk` | Large flying insect |
| base | `vesper` | 6 | base/alexsmobs.json: `alexsmobs:skreecher` |  |
| monster_watcher | `vesper` | 12 | monster_watcher/alexsmobs.json: `alexsmobs:skreecher` | Cave bat monster |
| base | `forsaken` | 20 | base/alexsmobs.json: `alexsmobs:void_worm` |  |
| monster_watcher | `forsaken` | 40 | monster_watcher/minecraft.json: `minecraft:warden` | Large dangerous cave monster |
| base | `candicorn`, `gummy_bear` | 5 | base/quark.json: `quark:foxhound` | Magical animal counterparts |
| base | `gumbeeper`, `caramel_cube`, `gingerbread_man` | 1 | General visitor fallback | Small candy monsters |
| monster_watcher | `caramel_cube` | 4 | monster_watcher/minecraft.json: `minecraft:slime` |  |
| monster_watcher | `gingerbread_man` | 3 | monster_watcher/minecraft.json: `minecraft:zombie` |  |
| base | `caniac` | 6 | base/alexsmobs.json: `alexsmobs:murmur` |  |
| monster_watcher | `caniac` | 12 | monster_watcher/alexsmobs.json: `alexsmobs:murmur` |  |
| base | `gum_worm` | 6 | base/alexsmobs.json: `alexsmobs:bone_serpent` |  |
| monster_watcher | `gum_worm` | 12 | monster_watcher/alexsmobs.json: `alexsmobs:bone_serpent` |  |
| base | `licowitch` | 6 | base/alexsmobs.json: `alexsmobs:underminer` |  |
| monster_watcher | `licowitch` | 4 | monster_watcher/minecraft.json: `minecraft:witch` |  |
| base | `boundroid_winch` | 0 | base/alexsmobs.json: `alexsmobs:bone_serpent_part` | Living helper belonging to Boundroid; do not count twice |
| monster_watcher | `boundroid_winch` | 0 | monster_watcher/alexsmobs.json: `alexsmobs:bone_serpent_part` |  |

## Upgrade Aquatic 7.0.2

| Visitor | Mob IDs (namespace `upgrade_aquatic`) | Score | Existing comparison | Reason |
| --- | --- | ---: | --- | --- |
| base | `perch`, `pike`, `lionfish`, `nautilus`, `goose` | 1 | General visitor fallback | Living modern animals, not resurrected prehistoric species |
| fish_lover | `perch`, `pike`, `lionfish`, `nautilus` | 2 | fish_lover/minecraft.json: `minecraft:cod` | Ordinary fish and small modern cephalopod |
| bird | `goose` | 2 | bird/naturalist.json: `naturalist:duck` |  |
| base | `box_jellyfish`, `cassiopea_jellyfish`, `immortal_jellyfish` | 3 | base/alexsmobs.json: `alexsmobs:comb_jelly` |  |
| fish_lover | `box_jellyfish`, `cassiopea_jellyfish`, `immortal_jellyfish` | 6 | fish_lover/alexsmobs.json: `alexsmobs:comb_jelly` |  |
| base | `thrasher` | 2 | base/alexsmobs.json: `alexsmobs:hammerhead_shark` |  |
| fish_lover | `thrasher` | 4 | fish_lover/alexsmobs.json: `alexsmobs:hammerhead_shark` |  |
| monster_watcher | `thrasher` | 10 | monster_watcher/minecraft.json: `minecraft:guardian` | Aquatic hostile |
| base | `great_thrasher` | 8 | base/fossil.json: `fossil:` | Giant aquatic predator |
| fish_lover | `great_thrasher` | 10 | fish_lover/fossil.json: `fossil:magalodon` |  |
| monster_watcher | `great_thrasher` | 15 | monster_watcher/fossil.json: `fossil:magalodon` |  |
| base | `flare` | 5 | base/alexsmobs.json: `alexsmobs:soul_vulture` | Unusual flying monster |
| monster_watcher | `flare` | 7 | monster_watcher/minecraft.json: `minecraft:phantom` | Phantom relative; not a bird |

## Environmental 5.0.1

| Visitor | Mob IDs (namespace `environmental`) | Score | Existing comparison | Reason |
| --- | --- | ---: | --- | --- |
| base | `deer`, `reindeer` | 1 | base/alexsmobs.json: `alexsmobs:moose` |  |
| base | `yak` | 2 | base/alexsmobs.json: `alexsmobs:bison` |  |
| base | `tapir` | 2 | base/alexsmobs.json: `alexsmobs:anteater` | Medium wild mammal |
| base | `zebra` | 1 | base/alexsmobs.json: `alexsmobs:gazelle` | Wild grazing mammal |
| base | `zorse`, `zonkey` | 0.3 | base/minecraft.json: `minecraft:mule` | Domestic equid hybrids |
| base | `duck` | 1 | base/alexsmobs.json: `alexsmobs:seagull` |  |
| bird | `duck` | 2 | bird/naturalist.json: `naturalist:duck` |  |
| base | `koi` | 1 | General visitor fallback |  |
| fish_lover | `koi` | 2 | fish_lover/zawa.json: `zawa:african_lake_cichlid` |  |
| base | `slabfish` | 1 | base/alexsmobs.json: `alexsmobs:mudskipper` | Amphibious fish-like creature |
| fish_lover | `slabfish` | 2 | fish_lover/alexsmobs.json: `alexsmobs:mudskipper` |  |
| herp_fan | `slabfish` | 2 | herp_fan/alexsmobs.json: `alexsmobs:mudskipper` |  |
| base | `pinecone_golem` | 2 | base/alexsmobs.json: `alexsmobs:rocky_roller` | Small animated creature |
| monster_watcher | `pinecone_golem` | 4 | monster_watcher/alexsmobs.json: `alexsmobs:rocky_roller` |  |
