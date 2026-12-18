# Erdgeschichte (Minecraft 1.21.1 / Fabric)

## Build via GitHub Actions

This repository includes a GitHub Actions workflow at `.github/workflows/build.yml`.
After uploading the project to a GitHub repository, the workflow builds it with Java 21 and Gradle 8.10.2. The resulting JAR is published as an Actions artifact named `erdgeschichte-mod`.

To download it: open the repository's **Actions** tab, select the successful **Build Erdgeschichte Mod** run, and download the `erdgeschichte-mod` artifact.

The artifact is a ZIP containing the built JAR(s). Extract it and place the mod JAR in the Minecraft `mods` folder alongside Fabric API and the compatible Fabric version of TerraBlender.

## Inhalt (Version 0.2.0)

**Steinkohlewald (Karbon)** – ersetzt einen Teil der Vanilla-Sümpfe (TerraBlender).

- Bäume: Sigillaria, Lepidodendron, Calamites (eigene Feature-Klassen in `worldgen/feature/`)
- **Setzlinge** für alle drei Bäume (Drop aus Blättern, wachsen mit Knochenmehl/Zeit; stehen auf Erde, Gras, Torf)
- **Holzsets** je Baum: entrindeter Stamm, Holz, entrindetes Holz, Bretter, Treppe, Stufe, Zaun, Zauntor, Tür, Falltür, Knopf, Druckplatte
  (alle Rezepte vorhanden; Stämme lassen sich mit der Axt entrinden)
- **Inkohlung**: Torf (Brennstoff) -> Ofen -> Braunkohle -> Schmelzofen/Ofen -> Kohle; Anthrazit-Erz in der Tiefe (bester Brennstoff)
- **Fossilschiefer** mit Pflanzenabdrücken (droppt Pflanzenfossilien; 4 Fossilien -> Fossilschiefer)
- Bodenpflanzen: Schachtelhalm, Samenfarn
- Sumpf: Tümpel mit Torfrand, Torfscheiben, Kohleflöze (Kohleblöcke)
- Biom-Tags: Mineshafts und Ruined Portals können im Steinkohlewald erscheinen
- Eigener Kreativ-Reiter "Erdgeschichte"

## Hinweise
- Türen/Tore/Knöpfe nutzen die Vanilla-Eiche als BlockSetType/WoodType (Sounds wie Eiche).
- Schilder, Hängeschilder, Boote und Töpfe mit Setzlingen sind noch nicht enthalten.
