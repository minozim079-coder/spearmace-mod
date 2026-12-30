# Spear-Mace & Wind Charge PvP Mod (Fabric 1.16.5)

## الأدوات المضمنة:
1. **Spear-Mace (`spear_mace`)**:
   - **كليك يمين:** اندفاع الرمح للأمام (Spear Lunge).
   - **الضرب أثناء السقوط:** سحقة الصولجان (Mace Smash) تزيد الضرر حسب ارتفاع السقوط مع ارتداد للأعلى وإلغاء ضرر السقوط.
2. **Wind Charge (`wind_charge`)**:
   - تُرمى كالكرة، وعند الاصطدام تطلق موجة هواء تدفع اللاعبين للأعلى/بعيداً (Wind Jump / Knockback) وتُلغي ضرر السقوط.
3. **Heavy Core (`heavy_core`)** و **Breeze Rod (`breeze_rod`)**:
   - مواد الصناعة الخاصة بالـ Spear-Mace والـ Wind Charge.

## كيفية التحويل إلى ملف `.jar` وتشغيله:
1. فك الضغط عن هذا الملف.
2. افتح المجلد في الطرفية (Terminal / CMD) وتأكد من تثبيت **Java 8 أو 16** و **Gradle**.
3. نفّذ الأمر:
   ```bash
   gradle build
   ```
4. ستجد ملف المود الجاهز في:
   `build/libs/spearmace-pvp-1.16.5-1.0.0.jar`
5. ضع الملف مع **Fabric API 1.16.5** داخل مجلد `.minecraft/mods`.

*(ملاحظة: أضف أيقونات PNG بحجم 16x16 داخل `src/main/resources/assets/spearmace/textures/item/` بنفس أسماء العناصر: `spear_mace.png`, `wind_charge.png`, `heavy_core.png`, `breeze_rod.png` حتى لا تظهر بمربعات بنفسجية).*
