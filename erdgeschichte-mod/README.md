# Erdgeschichte (Minecraft 1.21.1 / Fabric)

## Build via GitHub Actions

This repository includes a GitHub Actions workflow at `.github/workflows/build.yml`.
After uploading the project to a GitHub repository, the workflow builds it with Java 21 and Gradle 8.10.2. The resulting JAR is published as an Actions artifact named `erdgeschichte-mod`.

To download it: open the repository's **Actions** tab, select the successful **Build Erdgeschichte Mod** run, and download the `erdgeschichte-mod` artifact.

The artifact is a ZIP containing the built JAR(s). Extract it and place the mod JAR in the Minecraft `mods` folder alongside Fabric API (TerraBlender is no longer required).

## Inhalt (Version 0.6.0)

**Karbon-Dimension** – alle Biome der Mod gibt es nur dort (Portal: Kohleblock-Rahmen + Uhr).

- Bäume: Sigillaria, Lepidodendron, Calamites und **Samenfarn (Medullosa)** (eigene Feature-Klassen in `worldgen/feature/`)
- **Setzlinge** für alle drei Bäume (Drop aus Blättern, wachsen mit Knochenmehl/Zeit; stehen auf Erde, Gras, Torf)
- **Holzsets** je Baum: entrindeter Stamm, Holz, entrindetes Holz, Bretter, Treppe, Stufe, Zaun, Zauntor, Tür, Falltür, Knopf, Druckplatte
  (alle Rezepte vorhanden; Stämme lassen sich mit der Axt entrinden)
- **Inkohlung**: Torf (Brennstoff) -> Ofen -> Braunkohle -> Schmelzofen/Ofen -> Kohle; Anthrazit-Erz in der Tiefe (bester Brennstoff)
- **Fossilschiefer** mit Pflanzenabdrücken (droppt Pflanzenfossilien; 4 Fossilien -> Fossilschiefer)
- Bodenpflanzen: Schachtelhalm, Samenfarn
- Sumpf: Tümpel mit Torfrand, Torfscheiben, Kohleflöze (Kohleblöcke)
- Biom-Tags: Mineshafts und Ruined Portals können im Steinkohlewald erscheinen
- Eigener Kreativ-Reiter "Erdgeschichte"

## Neu in 0.3.0
- **Samenfarnbaum:** schlanker Stamm (4-7 Blöcke) mit bogenförmigen Wedeln, dazu Setzling. Die Wedel zerfallen nicht (persistent).
- **Arthropleura:** riesiger Gliederfüßer, friedlich, wehrt sich bei Angriff (30 HP).
- **Meganeura:** Riesenlibelle, fliegt über den Sümpfen, harmlos, flieht bei Gefahr.
- Beide droppen **Chitin** (2x Knochenmehl per Rezept) und haben Spawn-Eier im Kreativ-Reiter.
- Modelle, Renderer und Animationen sind in `client/` (rein im Code definiert, Texturen unter `textures/entity/`).

## Neu in 0.4.0
- **Zyklothem** (`CyclothemFeature`): zwei Zyklen Sandstein - Schieferton - Wurzelboden - Steinkohleflöz - Schieferton unter dem Steinkohlewald und der Küstenebene
  (Y ca. 6 bis 50). Schichtdicken stetig über Chunkgrenzen, Flöze fehlen stellenweise. Toneisenstein im Schieferton, Pyrit in der Kohle.
- Neue Blöcke: Schieferton, Karbon-Sandstein, Wurzelboden, Steinkohle (droppt 2-4 Kohle), Toneisenstein (Roheisen), Pyrit (+ Feuerstein = Feuerzeug), Kohlenkalk, Tillit
- Neue Bäume: **Psaronius** (Baumfarn, Schirmkrone), **Cordaites** (Vorläufer der Nadelbäume); je Stamm, Blätter, Setzling
- Neue Pflanzen: Annularia, Sphenophyllum, Bärlapp; Items: Lepidostrobus-Zapfen (aus Lepidodendron-Blättern), Sporen (wirken wie Knochenmehl)
- Neue Biome (nur in der Karbon-Dimension):
  - `karbon_flachmeer` (ersetzt warme/lauwarme Ozeane; Kohlenkalk-Meeresboden, Korallen, Seegurken)
  - `karbon_kuestenebene` (ersetzt Mangrovensumpf; Delta mit Sand/Ton, Psaronius, Calamites)
  - `karbon_gebirgsrand` (ersetzt Windgepeitschte Hügel; Basalt, Tuff, Magma, Lavaseen, Aschepartikel)
  - `karbon_eisrand` (ersetzt Verschneite Ebenen; Tillit, kalte Cordaites-Bestände)

## Neu in 0.5.0
- **Geologenhammer:** Werte wie eine Eisenspitzhacke. Liegt mit 30 % in Schmied-Truhen und 20 % in Steinmetz-Truhen von Dörfern.
- **Geologenhaus:** neues Dorfhaus (alle fünf Dorftypen, Gewicht 3). Die Truhe enthält garantiert einen Geologenhammer sowie Uhr, Kohle, Pyrit, Fossilien u. a.
  Die Datei liegt unter `data/erdgeschichte/structure/village/geologist_house.nbt` und wird beim Serverstart per Access Widener in die Pools eingefügt (`world/VillageGeologistHouse.java`).
- **Karbon-Dimension** (`erdgeschichte:karbon`): vanilla-Terrain mit den fünf Karbon-Biomen (Flachmeer, Küstenebene, Gebirgsrand, Eisrand, Steinkohlewald), keine Dörfer.
- **Portal:** Rahmen aus Kohleblöcken (auch Steinkohle), innen 2x3 bis 21x21 wie beim Netherportal, Rechtsklick mit einer Uhr entzündet es.
  Gegenportal wird automatisch gesucht oder gebaut (Kohleblock-Rahmen auf Sandsteinplattform).

## Neu in 0.9.0
- **Inventarkarten** (`karbon_card`, `perm_card`): Tooltip mit Zeitspanne und Kurzbeschreibung, Rechtsklick gibt alle Eckdaten im Chat aus.
  Rezepte: Papier + Kohleblock bzw. Papier + Steinsalz; je eine liegt außerdem in der Truhe des Geologenhauses.
- **Keine Vanilla-Mobs mehr** in den Karbon- und Perm-Biomen (weder friedlich noch feindlich, weder Land noch Wasser).
- **Neue Mobs Karbon:** Hylonomus (friedlich), Pulmonoscorpius (Riesenskorpion, feindlich, vergiftet), Xenacanthus (Süßwasserhai, feindlich, mit Eimer).
- **Neue Mobs Perm:** Dimetrodon und Gorgonopside (feindlich), Edaphosaurus und Dicynodont (friedlich).
  Die Vierbeiner entstehen aus einem Baukasten (`client/BeastSpec.java`), neue Tiere brauchen nur neue Maße und eine Textur.
- **Blei-Zink-Erz** in der Overworld als Erzgang (`LeadZincVeinFeature`: steil einfallende, nach den Rändern auslaufende Gangfläche mit Calcit als Gangart).
  Gibt rohes Erz; im Ofen Bleibarren, im Schmelzofen Zinkbarren.

## Neu in 0.8.0
- **Perm-Dimension** (`erdgeschichte:perm`): Portal aus Steinsalz-Blöcken (Rahmen wie Netherportal, innen 2x3 bis 21x21), entzündet mit einer Uhr.
  Die Portal-Logik ist jetzt allgemein (`portal/EraPortals.java`), weitere Zeitalter brauchen nur einen neuen Eintrag.
- **Perm-Biome:** Perm-Wüste (Rotliegend, Rotsand/Rotsandstein), Perm-Trockenwald (Glossopteris, Cordaites), Perm-Salzpfanne (Salzkruste), Zechsteinmeer (Salzboden, Seelilien).
- **Salzgesteine:** Steinsalz (droppt Salz) und Kalisalz (droppt Kalidünger, wirkt wie Knochenmehl). Unter den Perm-Biomen liegt eine Zechstein-Abfolge
  (Kupferschiefer, Zechsteinkalk, Älteres Steinsalz, Kalilager, Jüngeres Steinsalz). In der Overworld gibt es beide Salze als Adern (`ow_rock_salt`, `ow_potash`).
- **Ichthyostega** in der Karbon-Küstenebene, **Eurypteriden** (Seeskorpione, mit Eimer) und **Seelilien** im Karbon-Flachmeer und im Zechsteinmeer.

## Neu in 0.7.0
- **Keine Mod-Biome mehr in der Overworld.** TerraBlender ist entfernt (nicht mehr nötig); in `mods` reicht Fabric API.
- Die Dimension nutzt direkt die normalen Biome (`erdgeschichte:steinkohlewald`, `erdgeschichte:karbon_*`); die Kopien unter `biome/dim/` und alle Struktur-Tags entfallen.
  Weil die Biome in keinem Tag stehen, entstehen dort keine Vanilla-Strukturen.
- In der **Overworld** bleiben nur die Gesteine: Schieferton, Karbon-Sandstein, Kohlenkalk, Tillit, Steinkohle, Toneisenstein, Pyrit, Anthrazit-Erz und Fossilschiefer
  entstehen als Adern im Untergrund (`world/OverworldRocks.java`, Features `ow_*`). Die Werte stehen in `placed_feature/ow_*.json`.
- Bereits erkundete Chunks behalten ihre alten Karbon-Biome; neue Chunks bekommen sie nicht mehr.

## Neu in 0.6.0
- **Dimension ohne Vanilla-Strukturen:** Die Dimension nutzt eigene Biom-Kopien (`worldgen/biome/dim/*.json`), die in keinem Struktur-Tag stehen.
  Wer die Biome ändert, muss die Kopien mitpflegen (das Skript, mit dem sie erzeugt werden, kopiert 1:1).
- **Wurzelboden** (Stigmaria-Horizont) liegt jetzt direkt unter der obersten Bodenschicht (Gras, Erde, Torf, Sand) im Umkreis von 2 Blöcken um jeden Baum
  (`TreeUtil.rootSoil`), auch bei Bäumen, die aus Setzlingen wachsen.
- **Flachmeer:** Trilobiten (Bodenbewohner) und Orthoceras (Nautiloide mit geradem Kegelgehäuse), beide mit Eimer und Spawn-Ei.
- **Glossopteris** (Gondwana-Flora): Baum, Setzling, Blätter; im Eisrand und im Trockenland.
- **Karbon-Trockenland:** ersetzt Savannen; trocken (kein Niederschlag), Grobkies/Rotsand-Flächen, Sandsteinausbisse, Totholz, spärliche Cordaites und Glossopteris.

## Hinweise
- Türen/Tore/Knöpfe nutzen die Vanilla-Eiche als BlockSetType/WoodType (Sounds wie Eiche).
- Schilder, Hängeschilder, Boote und Töpfe mit Setzlingen sind noch nicht enthalten.
