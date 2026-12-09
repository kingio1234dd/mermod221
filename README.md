# Mermod – Fabric 26.3 port (unofficial)

Port of ThatPreston's Mermod (github.com/ThatPreston/Mermod, MPL-2.0) from its 26.1 branch to Minecraft 26.3.
Fabric only, needs Fabric API and Architectury API. Not compiled by the porter; see "Known gaps".

Build: Java 25, then `./gradlew build` -> `build/libs/mermod-fabric-4.0.2+26.3.jar`
(or push to GitHub: the Actions workflow builds the jar and attaches it as an artifact).

## Known gaps
- Enchant-glint overlay for the Glowing Pearl modifier is disabled (26.3 reworked glint rendering).
- Trinkets/accessory-slot, Mod Menu, Cloth Config, Figura and Iris compat removed; wear the necklace in the chest slot.
- Swim-arm animation no longer checks for an attack swing (26.3 changed those render-state fields).
- Mixins use defaultRequire=0: if a vanilla method changed, that feature silently does nothing (see latest.log).
