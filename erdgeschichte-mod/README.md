# Erdgeschichte (Minecraft 1.21.1 / Fabric)

## Build via GitHub Actions

This repository includes a GitHub Actions workflow at `.github/workflows/build.yml`.
After uploading the project to a GitHub repository, the workflow builds it with Java 21 and Gradle 8.10.2. The resulting JAR is published as an Actions artifact named `erdgeschichte-mod`.

To download it: open the repository's **Actions** tab, select the successful **Build Erdgeschichte Mod** run, and download the `erdgeschichte-mod` artifact.

The artifact is a ZIP containing the built JAR(s). Extract it and place the mod JAR in the Minecraft `mods` folder alongside Fabric API and the compatible Fabric version of TerraBlender.

## Inhalt (Version 0.4.0)

**Steinkohlewald (Karbon)** – ersetzt einen Teil der Vanilla-Sümpfe (TerraBlender).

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
- Neue Biome (TerraBlender, ersetzen Vanilla-Biome in der Mod-Region): 
  - `karbon_flachmeer` (ersetzt warme/lauwarme Ozeane; Kohlenkalk-Meeresboden, Korallen, Seegurken)
  - `karbon_kuestenebene` (ersetzt Mangrovensumpf; Delta mit Sand/Ton, Psaronius, Calamites)
  - `karbon_gebirgsrand` (ersetzt Windgepeitschte Hügel; Basalt, Tuff, Magma, Lavaseen, Aschepartikel)
  - `karbon_eisrand` (ersetzt Verschneite Ebenen; Tillit, kalte Cordaites-Bestände)

## Hinweise
- Türen/Tore/Knöpfe nutzen die Vanilla-Eiche als BlockSetType/WoodType (Sounds wie Eiche).
- Schilder, Hängeschilder, Boote und Töpfe mit Setzlingen sind noch nicht enthalten.
