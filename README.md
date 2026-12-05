### Описание мода (English)

**Simple Sprint Fixer** — A lightweight client-side Fabric/Quilt mod that fixes vanilla sprint input quirks and gives you smoother movement control.

**Features:**
- **Ctrl → W Sprint Fix:** In vanilla Minecraft, pressing the Sprint key (`Ctrl`) before pressing `W` (or tapping `Ctrl` right before moving forward) often leaves you walking instead of sprinting. Simple Sprint Fixer buffers your sprint intent for up to 1 second (20 ticks) and automatically starts sprinting as soon as you move forward (canceled if you press Back or Sneak).
- **Hold-to-Always-Sprint Keybind:** Adds a dedicated **"Always Sprint (Hold)"** keybind in Controls (`Simple Sprint Fixer` category). While held, your character will automatically sprint whenever possible—including immediately resuming sprint after stopping, hitting a wall, or finishing item use.
- **Vanilla & Server Safe:** Only triggers sprinting when `canStartSprinting()` is valid (forward movement, sufficient hunger, not using items), keeping behavior compliant with multiplayer servers and anti-cheats.

---

### Описание мода (Русский)

**Simple Sprint Fixer** — лёгкий клиентский мод для Fabric/Quilt, исправляющий проблему с порядком нажатия клавиш спринта и добавляющий удобное удержание постоянного бега.

**Возможности:**
- **Фикс `Ctrl → W`:** В ванильном Minecraft, если нажать клавишу спринта (`Ctrl`) раньше клавиши вперёд (`W`), персонаж часто начинает идти шагом вместо бега. Мод запоминает нажатие спринта (буфер на 20 тиков / 1 секунду) и автоматически включает бег, как только вы начинаете движение вперёд (сбрасывается при нажатии назад или приседания).
- **Кнопка «Всегда спринт (удержание)»:** Добавляет в настройки управления отдельную клавишу в категории **Simple Sprint Fixer**. Пока она зажата, спринт включается автоматически при любой возможности — в том числе мгновенно возобновляется после остановки, столкновения со стеной или использования предмета.
- **Безопасно для серверов:** Спринт активируется только при соблюдении ванильных условий (`canStartSprinting()`), поэтому мод не конфликтует с античитами на серверах.
