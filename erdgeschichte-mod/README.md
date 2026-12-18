# Erdgeschichte (Minecraft 1.21.1 / Fabric)

## Build via GitHub Actions

This repository includes a GitHub Actions workflow at `.github/workflows/build.yml`.
After uploading the project to a GitHub repository, the workflow builds it with Java 21 and Gradle 8.10.2. The resulting JAR is published as an Actions artifact named `erdgeschichte-mod`.

To download it: open the repository's **Actions** tab, select the successful **Build Erdgeschichte Mod** run, and download the `erdgeschichte-mod` artifact.

The artifact is a ZIP containing the built JAR(s). Extract it and place the mod JAR in the Minecraft `mods` folder alongside Fabric API and the compatible Fabric version of TerraBlender.
