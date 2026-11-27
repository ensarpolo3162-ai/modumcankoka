# Item Scaler (Minecraft 1.21.4 · Fabric)

Client-side mod. Oyunda **K** tuşuna bas, ayar menüsü açılır.

## Özellikler
- **Item Boyutu:** Eldeki itemin genişliği (X), yüksekliği (Y), uzunluğu (Z) — 0.10 ile 3.00 arası
- **Crosshair:** Özel crosshair aç/kapa, uzunluk, kalınlık, boşluk, orta nokta, kenarlık, renk (RGBA) + canlı önizleme
- **Vuruş Rengi:** Mob/oyuncu hasar aldığında çıkan kırmızı rengi istediğin renge çevir (RGBA) + önizleme
- Ayarlar `config/itemscaler.json` dosyasına kaydedilir. Tuş, Kontroller menüsünden değiştirilebilir.

## GitHub'da derleme
1. GitHub'da yeni bir repo oluştur.
2. Bu klasördeki **tüm dosyaları** (gizli `.github` klasörü dahil) repoya yükle.
3. **Actions** sekmesine gir → "Build" çalışır (2–5 dk).
4. Bitince çalışmaya tıkla → en altta **Artifacts → itemscaler-mod** indir.
5. Zip içindeki `itemscaler-1.0.0.jar` dosyasını `.minecraft/mods` klasörüne at
   (`-sources.jar` olanı değil).

## Gereksinimler
- Fabric Loader 0.16+
- Fabric API (1.21.4)
- Java 21
