# PUTXZ CILENT (Fabric, Minecraft Java 1.21.11)

Fitur: boost FPS (hapus partikel/efek), indikator shield merah/hijau, anti-lag item/arrow/minecart/armor stand,
indikator jumlah minecart di rail, zoom (tahan C, scroll 2x-5x), panel on/off (Shift Kanan).

## Cara dapat .jar (tanpa install apa-apa)
1. Buat repo baru di GitHub, upload SEMUA isi folder ini (termasuk folder .github).
2. Buka tab **Actions** -> tunggu workflow "Build PUTXZ CILENT" hijau.
3. Buka run-nya -> **Artifacts** -> download `putxz-client-jar` (isinya file .jar).
4. Taruh .jar + Fabric API 1.21.11 di folder `mods`. Jalankan dengan Fabric Loader 0.18.1+ dan Java 21.

## Build lokal
Java 21 + Gradle 9.x: `gradle build` -> hasil di `build/libs/`.

Config: `.minecraft/config/putxzclient.json` (zoomDefault, zoomMax, cullDistance, dll).
