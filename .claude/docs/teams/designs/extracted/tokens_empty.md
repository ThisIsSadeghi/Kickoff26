# Token Inventory: stitch_empty.html

## Tailwind Config Overrides

- **colors.background**: `#0A1209`
- **colors.error**: `#FFB4AB`
- **colors.error-container**: `#93000A`
- **colors.on-error**: `#690005`
- **colors.on-error-container**: `#FFDAD6`
- **colors.on-primary**: `#003919`
- **colors.on-primary-container**: `#C8FFD7`
- **colors.on-secondary**: `#322D00`
- **colors.on-secondary-container**: `#FFE264`
- **colors.on-surface**: `#E2EEDF`
- **colors.on-surface-variant**: `#A5C0A0`
- **colors.outline**: `#5C7A5A`
- **colors.outline-variant**: `#2E4A2C`
- **colors.primary**: `#86E8AB`
- **colors.primary-container**: `#005227`
- **colors.secondary**: `#FFD700`
- **colors.secondary-container**: `#4C4700`
- **colors.surface**: `#141E12`
- **colors.surface-variant**: `#1E3020`
- **colors.tertiary**: `#4FC3F7`
- **borderRadius.DEFAULT**: `0.5rem`
- **borderRadius.full**: `9999px`
- **borderRadius.lg**: `1rem`
- **borderRadius.xl**: `1.5rem`
- **fontFamily.body**: `Public Sans`
- **fontFamily.display**: `Public Sans`
- **fontFamily.headline**: `Public Sans`
- **fontFamily.label**: `Public Sans`

## Global Styles

Inline `<style>` rules that apply globally — these affect every matching element regardless of class list.

```css
.material-symbols-outlined {
            font-variation-settings: 'FILL' 0, 'wght' 400, 'GRAD' 0, 'opsz' 24;
        }
        .hide-scrollbar::-webkit-scrollbar {
            display: none;
        }
        .hide-scrollbar {
            -ms-overflow-style: none;
            scrollbar-width: none;
        }
        body {
            background-color: #0A1209;
            color: #E2EEDF;
            font-family: 'Public Sans', sans-serif;
        }
body {
      min-height: max(884px, 100dvh);
    }
```

## Motion Inventory

_(no motion detected — static design)_

## Elements

Each class is followed by its deterministic token interpretation when one applies (e.g. `mt-4 → margin-top: 16dp`). Classes with no annotation are layout primitives, state variants, or unrecognised — interpret them yourself.

**Element formats:**
- **Visual elements** (any class converts to a visual token, or has inline style) get a full block with one line per class.
- **Layout-only elements** (only structural classes like `flex`, `items-center`, `justify-between`) get a single compact line — they still appear in order so structural mismatches (Row vs Column, arrangement, alignment) remain visible.
- **Classless text children** (e.g. `<span>Label</span>` inside a button) also appear as a one-liner with their text, so sibling DOM order inside a flex container is preserved — compare it against the Compose content lambda order.

- [1] `<html>` `dark`
- [2] `<body>` `antialiased`
### <!-- TopAppBar -->

**[3] `<header>`**

1. `fixed` (positioning: fixed — Compose: Box overlay or BottomBar slot)
2. `top-0` → top: 0dp
3. `w-full` → width: 100%
4. `h-[64px]` → height: 64px
5. `z-50` (z-index — Compose has no z-index; layering is order-based)
6. `bg-background` → background: background (#0A1209)
7. `border-b` → border-b width: 1dp
8. `border-outline-variant` → border-color: outline-variant (#2E4A2C)
9. `flex`
10. `items-center`
11. `px-4` → horizontal padding: 16dp

**[4] `<div>`**

1. `flex`
2. `items-center`
3. `justify-between`
4. `w-full` → width: 100%

**[5] `<div>`**

1. `flex`
2. `items-center`
3. `gap-3` → gap: 12dp

**[6] `<span>` — "sports_soccer"**

1. `material-symbols-outlined`
2. `text-primary` → color: primary (#86E8AB)

**[7] `<h1>` — "KICKOFF26"**

1. `text-xl` → font-size: 20sp
2. `font-display`
3. `font-black` → font-weight: 900 (Black)
4. `text-primary` → color: primary (#86E8AB)
5. `tracking-tighter` → letter-spacing: -0.05em (× font-size for sp)
6. `uppercase`

**[8] `<div>`**

1. `flex`
2. `items-center`
3. `gap-4` → gap: 16dp

**[9] `<button>` — "search"**

1. `material-symbols-outlined`
2. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
3. `hover:opacity-80` (motion: web-only — DROP — pointer/hover)
4. `transition-opacity` (motion: transition hint — Entrance/Value family)
5. `active:scale-95` (motion: interaction — DROP — touch press feedback)

**[10] `<button>` — "star_outline"**

1. `material-symbols-outlined`
2. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
3. `hover:opacity-80` (motion: web-only — DROP — pointer/hover)
4. `transition-opacity` (motion: transition hint — Entrance/Value family)
5. `active:scale-95` (motion: interaction — DROP — touch press feedback)

**[11] `<main>`**

1. `pt-20` → top padding: 80dp
2. `pb-28` → bottom padding: 112dp
3. `px-4` → horizontal padding: 16dp
4. `flex`
5. `flex-col`
6. `min-h-[calc(100vh-64px-80px)]` → min-height: calc(100vh-64px-80px)

### <!-- Group C Section -->

- [12] `<div>` `flex flex-col items-center justify-center text-center flex-1`
**[13] `<span>` — "star"**

1. `material-symbols-outlined`
2. `text-6xl` → font-size: 60sp
3. `opacity-40` → opacity: 0.4
4. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)

**[14] `<p>` — "No favorite teams yet"**

1. `text-lg` → font-size: 18sp
2. `font-bold` → font-weight: 700 (Bold)
3. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
4. `mt-4` → top margin: 16dp

**[15] `<p>` — "Tap the star on a team to add it to your favorites"**

1. `text-sm` → font-size: 14sp
2. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
3. `opacity-40` → opacity: 0.4
4. `mt-2` → top margin: 8dp

### <!-- BottomNavBar -->

**[16] `<nav>`**

1. `fixed` (positioning: fixed — Compose: Box overlay or BottomBar slot)
2. `bottom-0` → bottom: 0dp
3. `left-0` → left: 0dp
4. `w-full` → width: 100%
5. `h-[80px]` → height: 80px
6. `bg-surface` → background: surface (#141E12)
7. `flex`
8. `justify-around`
9. `items-center`
10. `px-2` → horizontal padding: 8dp
11. `pb-safe`
12. `z-50` (z-index — Compose has no z-index; layering is order-based)
13. `rounded-t-2xl` → corner-radius (t): 16dp
14. `shadow-lg` → shadow: ~8dp elevation
15. `border-t` → border-t width: 1dp
16. `border-outline-variant/10` → border-color: outline-variant (#2E4A2C) @ 10%

### <!-- Today -->

**[17] `<button>`**

1. `flex`
2. `flex-col`
3. `items-center`
4. `justify-center`
5. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
6. `py-1` → vertical padding: 4dp
7. `hover:bg-surface-variant/50` (motion: web-only — DROP — pointer/hover)
8. `rounded-full` → corner-radius: CircleShape
9. `transition-all` (motion: transition hint — Entrance/Value family)
10. `active:scale-95` (motion: interaction — DROP — touch press feedback)
11. `px-3` → horizontal padding: 12dp

**[18] `<span>` — "calendar_today"**

1. `material-symbols-outlined`
2. `mb-1` → bottom margin: 4dp

**[19] `<span>` — "Today"**

1. `font-label`
2. `text-[10px]` → font-size: 10sp
3. `font-medium` → font-weight: 500 (Medium)
4. `tracking-wide` → letter-spacing: 0.025em (× font-size for sp)

### <!-- Matches -->

**[20] `<button>`**

1. `flex`
2. `flex-col`
3. `items-center`
4. `justify-center`
5. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
6. `py-1` → vertical padding: 4dp
7. `hover:bg-surface-variant/50` (motion: web-only — DROP — pointer/hover)
8. `rounded-full` → corner-radius: CircleShape
9. `transition-all` (motion: transition hint — Entrance/Value family)
10. `active:scale-95` (motion: interaction — DROP — touch press feedback)
11. `px-3` → horizontal padding: 12dp

**[21] `<span>` — "sports_soccer"**

1. `material-symbols-outlined`
2. `mb-1` → bottom margin: 4dp

**[22] `<span>` — "Matches"**

1. `font-label`
2. `text-[10px]` → font-size: 10sp
3. `font-medium` → font-weight: 500 (Medium)
4. `tracking-wide` → letter-spacing: 0.025em (× font-size for sp)

### <!-- Groups -->

**[23] `<button>`**

1. `flex`
2. `flex-col`
3. `items-center`
4. `justify-center`
5. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
6. `py-1` → vertical padding: 4dp
7. `hover:bg-surface-variant/50` (motion: web-only — DROP — pointer/hover)
8. `rounded-full` → corner-radius: CircleShape
9. `transition-all` (motion: transition hint — Entrance/Value family)
10. `active:scale-95` (motion: interaction — DROP — touch press feedback)
11. `px-3` → horizontal padding: 12dp

**[24] `<span>` — "format_list_bulleted"**

1. `material-symbols-outlined`
2. `mb-1` → bottom margin: 4dp

**[25] `<span>` — "Groups"**

1. `font-label`
2. `text-[10px]` → font-size: 10sp
3. `font-medium` → font-weight: 500 (Medium)
4. `tracking-wide` → letter-spacing: 0.025em (× font-size for sp)

### <!-- Teams (Active) -->

**[26] `<button>`**

1. `flex`
2. `flex-col`
3. `items-center`
4. `justify-center`
5. `bg-primary-container` → background: primary-container (#005227)
6. `text-on-primary-container` → color: on-primary-container (#C8FFD7)
7. `rounded-full` → corner-radius: CircleShape
8. `px-5` → horizontal padding: 20dp
9. `py-1` → vertical padding: 4dp
10. `transition-all` (motion: transition hint — Entrance/Value family)
11. `active:scale-95` (motion: interaction — DROP — touch press feedback)

**[27] `<span>` — "groups"**

1. `material-symbols-outlined`
2. `mb-1` → bottom margin: 4dp
- _inline style_: `font-variation-settings: 'FILL' 1;`

**[28] `<span>` — "Teams"**

1. `font-label`
2. `text-[10px]` → font-size: 10sp
3. `font-bold` → font-weight: 700 (Bold)
4. `tracking-wide` → letter-spacing: 0.025em (× font-size for sp)

---
**Total elements**: 28 | **Visual**: 25 | **Layout-only**: 3 | **Total classes**: 149 | **Auto-converted**: 75 (50%)

