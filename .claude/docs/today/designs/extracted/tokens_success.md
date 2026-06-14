# Token Inventory: stitch_success.html

## Tailwind Config Overrides

- **colors.background**: `#0A1209`
- **colors.error**: `#FFB4AB`
- **colors.on-primary**: `#003919`
- **colors.on-primary-container**: `#C8FFD7`
- **colors.on-surface**: `#E2EEDF`
- **colors.on-surface-variant**: `#A5C0A0`
- **colors.outline**: `#5C7A5A`
- **colors.outline-variant**: `#2E4A2C`
- **colors.primary**: `#86E8AB`
- **colors.primary-container**: `#005227`
- **colors.secondary**: `#FFD700`
- **colors.surface**: `#141E12`
- **colors.surface-variant**: `#1E3020`
- **colors.tertiary**: `#4FC3F7`
- **borderRadius.DEFAULT**: `0.5rem`
- **borderRadius.full**: `9999px`
- **borderRadius.large**: `20px`
- **borderRadius.lg**: `1rem`
- **borderRadius.xl**: `1.5rem`
- **fontFamily.body**: `Public Sans`
- **fontFamily.display**: `Public Sans`
- **fontFamily.headline**: `Public Sans`
- **fontFamily.label**: `Public Sans`

## Global Styles

Inline `<style>` rules that apply globally — these affect every matching element regardless of class list.

```css
body {
      background-color: #0A1209;
      font-family: 'Public Sans', sans-serif;
      color: #E2EEDF;
      -webkit-font-smoothing: antialiased;
    }
    .glass-nav {
      backdrop-filter: blur(12px);
      -webkit-backdrop-filter: blur(12px);
    }
    .custom-scrollbar::-webkit-scrollbar {
      display: none;
    }
    .custom-scrollbar {
      -ms-overflow-style: none;
      scrollbar-width: none;
    }
    .pulse-live {
      animation: pulse 2s cubic-bezier(0.4, 0, 0.6, 1) infinite;
    }
    @keyframes pulse {
      0%, 100% { opacity: 1; }
      50% { opacity: 0.5; }
    }
    .material-symbols-outlined {
      font-variation-settings: 'FILL' 0, 'wght' 400, 'GRAD' 0, 'opsz' 24;
    }
body {
      min-height: max(884px, 100dvh);
    }
```

## Motion Inventory

Captured animation vocabulary. Bucket each token via the Web-Motion Policy in `.claude/skills/_shared/motion.md`: **KEEP** the 4 non-interaction families (Ambient bg, Loading/Attention loop, Entrance, Value-driven) + honor reduced-motion; **DROP** all touch press (`active:*`, ripple) and pointer/hover (`hover:*`, `group-hover:*`) feedback. Per-element `animate-*` / `transition-*` / `active:` / `hover:` tags are annotated inline in the Elements section below.

### @keyframes (<style> blocks)

- pulse

### Keyframe magnitudes

Animated value ranges (the delta each animation moves through). Pin these in the blueprint's `## Motion` **Magnitude** column — they are the only source for scale/translate/opacity/offset amounts (duration/easing come from the shorthand above; the implementer must not invent magnitudes).

- **pulse**: opacity 1→0.5

### JS animation drivers

- timed loop (Value/Ambient)
- count-up number (Value-driven)

## Elements

Each class is followed by its deterministic token interpretation when one applies (e.g. `mt-4 → margin-top: 16dp`). Classes with no annotation are layout primitives, state variants, or unrecognised — interpret them yourself.

**Element formats:**
- **Visual elements** (any class converts to a visual token, or has inline style) get a full block with one line per class.
- **Layout-only elements** (only structural classes like `flex`, `items-center`, `justify-between`) get a single compact line — they still appear in order so structural mismatches (Row vs Column, arrangement, alignment) remain visible.
- **Classless text children** (e.g. `<span>Label</span>` inside a button) also appear as a one-liner with their text, so sibling DOM order inside a flex container is preserved — compare it against the Compose content lambda order.

- [1] `<html>` `dark`
**[2] `<body>`**

1. `max-w-[390px]` → max-width: 390px
2. `mx-auto` → horizontal margin: auto
3. `min-h-screen` → min-height: 100vh/vw
4. `relative`
5. `pb-24` → bottom padding: 96dp
6. `overflow-x-hidden`

### <!-- Top App Bar -->

**[3] `<header>`**

1. `fixed` (positioning: fixed — Compose: Box overlay or BottomBar slot)
2. `top-0` → top: 0dp
3. `left-0` → left: 0dp
4. `right-0` → right: 0dp
5. `z-50` (z-index — Compose has no z-index; layering is order-based)
6. `flex`
7. `justify-between`
8. `items-center`
9. `px-4` → horizontal padding: 16dp
10. `w-full` → width: 100%
11. `h-[64px]` → height: 64px
12. `bg-background/40` → background: background (#0A1209) @ 40%
13. `glass-nav`
14. `border-b` → border-b width: 1dp
15. `border-outline-variant/30` → border-color: outline-variant (#2E4A2C) @ 30%

**[4] `<div>`**

1. `flex`
2. `items-center`
3. `gap-2` → gap: 8dp

**[5] `<span>` — "sports_soccer"**

1. `material-symbols-outlined`
2. `text-primary` → color: primary (#86E8AB)

**[6] `<h1>` — "KICKOFF 26"**

1. `text-headlineMedium`
2. `font-black` → font-weight: 900 (Black)
3. `text-primary` → color: primary (#86E8AB)
4. `tracking-tighter` → letter-spacing: -0.05em (× font-size for sp)

**[7] `<div>`**

1. `flex`
2. `items-center`
3. `gap-3` → gap: 12dp

**[8] `<div>`**

1. `flex`
2. `bg-surface-variant/50` → background: surface-variant (#1E3020) @ 50%
3. `rounded-full` → corner-radius: CircleShape
4. `p-1` → padding: 4dp
5. `border` → border-width: 1dp
6. `border-outline-variant/30` → border-color: outline-variant (#2E4A2C) @ 30%

**[9] `<span>` — "EN"**

1. `bg-primary-container` → background: primary-container (#005227)
2. `text-primary` → color: primary (#86E8AB)
3. `px-3` → horizontal padding: 12dp
4. `py-0.5` → vertical padding: 2dp
5. `rounded-full` → corner-radius: CircleShape
6. `text-[10px]` → font-size: 10sp
7. `font-bold` → font-weight: 700 (Bold)

**[10] `<span>` — "FA"**

1. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
2. `px-3` → horizontal padding: 12dp
3. `py-0.5` → vertical padding: 2dp
4. `text-[10px]` → font-size: 10sp
5. `font-bold` → font-weight: 700 (Bold)

**[11] `<button>`**

1. `w-10` → width: 40dp
2. `h-10` → height: 40dp
3. `flex`
4. `items-center`
5. `justify-center`
6. `rounded-full` → corner-radius: CircleShape
7. `hover:bg-surface-variant/50` (motion: web-only — DROP — pointer/hover)
8. `transition-colors` (motion: transition hint — Entrance/Value family)
9. `active:scale-95` (motion: interaction — DROP — touch press feedback)
10. `transition-transform` (motion: transition hint — Entrance/Value family)

**[12] `<span>` — "settings"**

1. `material-symbols-outlined`
2. `text-on-surface` → color: on-surface (#E2EEDF)

**[13] `<main>`**

1. `pt-20` → top padding: 80dp
2. `px-4` → horizontal padding: 16dp
3. `space-y-6` → children spaced 24dp vertically

**[15] `<div>`**

1. `flex`
2. `justify-between`
3. `items-center`
4. `mb-4` → bottom margin: 16dp

**[16] `<h2>` — "Today's Matches"**

1. `text-on-surface` → color: on-surface (#E2EEDF)
2. `font-bold` → font-weight: 700 (Bold)
3. `text-lg` → font-size: 18sp

**[17] `<button>` — "View All"**

1. `text-primary` → color: primary (#86E8AB)
2. `text-sm` → font-size: 14sp
3. `font-bold` → font-weight: 700 (Bold)
4. `tracking-tight` → letter-spacing: -0.025em (× font-size for sp)

**[18] `<div>`**

1. `flex`
2. `gap-4` → gap: 16dp
3. `overflow-x-auto`
4. `custom-scrollbar`
5. `-mx-4` → horizontal margin: -16dp
6. `px-4` → horizontal padding: 16dp
7. `pb-2` → bottom padding: 8dp

### <!-- Live Card -->

**[19] `<div>`**

1. `min-w-[300px]` → min-width: 300px
2. `bg-surface` → background: surface (#141E12)
3. `border` → border-width: 1dp
4. `border-outline-variant/50` → border-color: outline-variant (#2E4A2C) @ 50%
5. `rounded-xl` → corner-radius: 24dp
6. `p-4` → padding: 16dp
7. `flex`
8. `flex-col`
9. `gap-4` → gap: 16dp
10. `shadow-xl` → shadow: ~16dp elevation

- [20] `<div>` `flex justify-between items-center`
**[21] `<span>` — "GROUP E"**

1. `bg-surface-variant` → background: surface-variant (#1E3020)
2. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
3. `text-[10px]` → font-size: 10sp
4. `px-2` → horizontal padding: 8dp
5. `py-1` → vertical padding: 4dp
6. `rounded` → corner-radius: 8dp
7. `font-black` → font-weight: 900 (Black)
8. `tracking-widest` → letter-spacing: 0.1em (× font-size for sp)

**[22] `<div>`**

1. `flex`
2. `items-center`
3. `gap-1.5` → gap: 6dp
4. `bg-red-900/30` → background: red-900 @ 30%
5. `text-red-400` → color: red-400
6. `px-2` → horizontal padding: 8dp
7. `py-1` → vertical padding: 4dp
8. `rounded-full` → corner-radius: CircleShape
9. `text-[10px]` → font-size: 10sp
10. `font-black` → font-weight: 900 (Black)

**[23] `<div>` — "LIVE 67'"**

1. `w-1.5` → width: 6dp
2. `h-1.5` → height: 6dp
3. `rounded-full` → corner-radius: CircleShape
4. `bg-red-500` → background: red-500
5. `pulse-live`

**[24] `<div>`**

1. `flex`
2. `justify-around`
3. `items-center`
4. `py-2` → vertical padding: 8dp

**[25] `<div>`**

1. `flex`
2. `flex-col`
3. `items-center`
4. `gap-2` → gap: 8dp

**[26] `<img>`**

1. `w-10` → width: 40dp
2. `h-10` → height: 40dp
3. `rounded-full` → corner-radius: CircleShape
4. `shadow-lg` → shadow: ~8dp elevation
5. `border` → border-width: 1dp
6. `border-outline-variant` → border-color: outline-variant (#2E4A2C)

**[27] `<span>` — "ARG"**

1. `text-sm` → font-size: 14sp
2. `font-black` → font-weight: 900 (Black)

**[28] `<div>`**

1. `text-4xl` → font-size: 36sp
2. `font-black` → font-weight: 900 (Black)
3. `flex`
4. `gap-3` → gap: 12dp
5. `text-on-surface` → color: on-surface (#E2EEDF)

- [29] `<span>` — "2"
**[30] `<span>` — "—"**

1. `text-outline-variant` → color: outline-variant (#2E4A2C)
2. `font-light` → font-weight: 300 (Light)
3. `text-2xl` → font-size: 24sp

- [31] `<span>` — "1"
**[32] `<div>`**

1. `flex`
2. `flex-col`
3. `items-center`
4. `gap-2` → gap: 8dp

**[33] `<img>`**

1. `w-10` → width: 40dp
2. `h-10` → height: 40dp
3. `rounded-full` → corner-radius: CircleShape
4. `shadow-lg` → shadow: ~8dp elevation
5. `border` → border-width: 1dp
6. `border-outline-variant` → border-color: outline-variant (#2E4A2C)

**[34] `<span>` — "FRA"**

1. `text-sm` → font-size: 14sp
2. `font-black` → font-weight: 900 (Black)

**[35] `<div>`**

1. `flex`
2. `items-center`
3. `gap-1.5` → gap: 6dp
4. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
5. `text-[10px]` → font-size: 10sp
6. `font-medium` → font-weight: 500 (Medium)
7. `justify-center`
8. `border-t` → border-t width: 1dp
9. `border-outline-variant/20` → border-color: outline-variant (#2E4A2C) @ 20%
10. `pt-3` → top padding: 12dp

**[36] `<span>` — "location_on"**

1. `material-symbols-outlined`
2. `text-[14px]` → font-size: 14sp

- [37] `<span>` — "MetLife Stadium, East Rutherford"
### <!-- Upcoming Card -->

**[38] `<div>`**

1. `min-w-[300px]` → min-width: 300px
2. `bg-surface/60` → background: surface (#141E12) @ 60%
3. `border` → border-width: 1dp
4. `border-outline-variant/30` → border-color: outline-variant (#2E4A2C) @ 30%
5. `rounded-xl` → corner-radius: 24dp
6. `p-4` → padding: 16dp
7. `flex`
8. `flex-col`
9. `gap-4` → gap: 16dp

- [39] `<div>` `flex justify-between items-center`
**[40] `<span>` — "GROUP F"**

1. `bg-surface-variant/50` → background: surface-variant (#1E3020) @ 50%
2. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
3. `text-[10px]` → font-size: 10sp
4. `px-2` → horizontal padding: 8dp
5. `py-1` → vertical padding: 4dp
6. `rounded` → corner-radius: 8dp
7. `font-black` → font-weight: 900 (Black)
8. `tracking-widest` → letter-spacing: 0.1em (× font-size for sp)

**[41] `<span>` — "18:00"**

1. `bg-surface-variant/80` → background: surface-variant (#1E3020) @ 80%
2. `text-on-surface` → color: on-surface (#E2EEDF)
3. `text-xs` → font-size: 12sp
4. `px-3` → horizontal padding: 12dp
5. `py-1` → vertical padding: 4dp
6. `rounded-full` → corner-radius: CircleShape
7. `font-black` → font-weight: 900 (Black)

**[42] `<div>`**

1. `flex`
2. `justify-around`
3. `items-center`
4. `py-2` → vertical padding: 8dp

**[43] `<div>`**

1. `flex`
2. `flex-col`
3. `items-center`
4. `gap-2` → gap: 8dp

**[44] `<img>`**

1. `w-10` → width: 40dp
2. `h-10` → height: 40dp
3. `rounded-full` → corner-radius: CircleShape
4. `opacity-80` → opacity: 0.8

**[45] `<span>` — "BRA"**

1. `text-sm` → font-size: 14sp
2. `font-black` → font-weight: 900 (Black)
3. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)

**[46] `<div>` — "VS"**

1. `text-2xl` → font-size: 24sp
2. `font-black` → font-weight: 900 (Black)
3. `text-on-surface-variant/40` → color: on-surface-variant (#A5C0A0) @ 40%

**[47] `<div>`**

1. `flex`
2. `flex-col`
3. `items-center`
4. `gap-2` → gap: 8dp

**[48] `<img>`**

1. `w-10` → width: 40dp
2. `h-10` → height: 40dp
3. `rounded-full` → corner-radius: CircleShape
4. `opacity-80` → opacity: 0.8

**[49] `<span>` — "JPN"**

1. `text-sm` → font-size: 14sp
2. `font-black` → font-weight: 900 (Black)
3. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)

**[50] `<div>`**

1. `flex`
2. `items-center`
3. `gap-1.5` → gap: 6dp
4. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
5. `text-[10px]` → font-size: 10sp
6. `font-medium` → font-weight: 500 (Medium)
7. `justify-center`
8. `border-t` → border-t width: 1dp
9. `border-outline-variant/20` → border-color: outline-variant (#2E4A2C) @ 20%
10. `pt-3` → top padding: 12dp

**[51] `<span>` — "location_on"**

1. `material-symbols-outlined`
2. `text-[14px]` → font-size: 14sp

- [52] `<span>` — "BMO Field, Toronto"
### <!-- Following -->

**[54] `<h2>` — "Following"**

1. `text-on-surface` → color: on-surface (#E2EEDF)
2. `font-bold` → font-weight: 700 (Bold)
3. `text-lg` → font-size: 18sp
4. `mb-4` → bottom margin: 16dp

**[55] `<div>`**

1. `flex`
2. `gap-3` → gap: 12dp
3. `overflow-x-auto`
4. `custom-scrollbar`
5. `-mx-4` → horizontal margin: -16dp
6. `px-4` → horizontal padding: 16dp

### <!-- Team Chip 1 -->

**[56] `<div>`**

1. `flex`
2. `items-center`
3. `gap-3` → gap: 12dp
4. `bg-surface` → background: surface (#141E12)
5. `border` → border-width: 1dp
6. `border-outline-variant/50` → border-color: outline-variant (#2E4A2C) @ 50%
7. `px-3` → horizontal padding: 12dp
8. `py-2` → vertical padding: 8dp
9. `rounded-xl` → corner-radius: 24dp
10. `min-w-[160px]` → min-width: 160px
11. `shadow-sm` → shadow: ~1dp elevation

**[57] `<img>`**

1. `w-10` → width: 40dp
2. `h-10` → height: 40dp
3. `rounded-full` → corner-radius: CircleShape

**[59] `<div>` — "GER"**

1. `text-xs` → font-size: 12sp
2. `font-black` → font-weight: 900 (Black)

**[60] `<div>` — "vs ARG · Jun 18"**

1. `text-[10px]` → font-size: 10sp
2. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)

### <!-- Team Chip 2 -->

**[61] `<div>`**

1. `flex`
2. `items-center`
3. `gap-3` → gap: 12dp
4. `bg-surface` → background: surface (#141E12)
5. `border` → border-width: 1dp
6. `border-outline-variant/50` → border-color: outline-variant (#2E4A2C) @ 50%
7. `px-3` → horizontal padding: 12dp
8. `py-2` → vertical padding: 8dp
9. `rounded-xl` → corner-radius: 24dp
10. `min-w-[160px]` → min-width: 160px

**[62] `<img>`**

1. `w-10` → width: 40dp
2. `h-10` → height: 40dp
3. `rounded-full` → corner-radius: CircleShape

**[64] `<div>` — "USA"**

1. `text-xs` → font-size: 12sp
2. `font-black` → font-weight: 900 (Black)

**[65] `<div>` — "vs ENG · Jun 21"**

1. `text-[10px]` → font-size: 10sp
2. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)

### <!-- Team Chip 3 -->

**[66] `<div>`**

1. `flex`
2. `items-center`
3. `gap-3` → gap: 12dp
4. `bg-surface` → background: surface (#141E12)
5. `border` → border-width: 1dp
6. `border-outline-variant/50` → border-color: outline-variant (#2E4A2C) @ 50%
7. `px-3` → horizontal padding: 12dp
8. `py-2` → vertical padding: 8dp
9. `rounded-xl` → corner-radius: 24dp
10. `min-w-[160px]` → min-width: 160px

**[67] `<img>`**

1. `w-10` → width: 40dp
2. `h-10` → height: 40dp
3. `rounded-full` → corner-radius: CircleShape

**[69] `<div>` — "KOR"**

1. `text-xs` → font-size: 12sp
2. `font-black` → font-weight: 900 (Black)

**[70] `<div>` — "vs MAR · Jun 19"**

1. `text-[10px]` → font-size: 10sp
2. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)

### <!-- Upcoming List -->

**[72] `<div>`**

1. `flex`
2. `justify-between`
3. `items-center`
4. `mb-4` → bottom margin: 16dp

**[73] `<h2>` — "Upcoming"**

1. `text-on-surface` → color: on-surface (#E2EEDF)
2. `font-bold` → font-weight: 700 (Bold)
3. `text-lg` → font-size: 18sp

**[74] `<button>` — "View All"**

1. `text-primary` → color: primary (#86E8AB)
2. `text-sm` → font-size: 14sp
3. `font-bold` → font-weight: 700 (Bold)
4. `tracking-tight` → letter-spacing: -0.025em (× font-size for sp)

**[75] `<div>`**

1. `space-y-3` → children spaced 12dp vertically

### <!-- Vertical Cards -->

**[76] `<div>`**

1. `bg-surface` → background: surface (#141E12)
2. `rounded-xl` → corner-radius: 24dp
3. `p-4` → padding: 16dp
4. `flex`
5. `items-center`
6. `justify-between`
7. `border` → border-width: 1dp
8. `border-outline-variant/20` → border-color: outline-variant (#2E4A2C) @ 20%

- [77] `<div>` `flex flex-col`
**[78] `<span>` — "Tomorrow"**

1. `text-on-surface` → color: on-surface (#E2EEDF)
2. `font-black` → font-weight: 900 (Black)
3. `text-sm` → font-size: 14sp

**[79] `<span>` — "14:00"**

1. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
2. `text-[11px]` → font-size: 11sp
3. `font-bold` → font-weight: 700 (Bold)

**[80] `<div>`**

1. `flex`
2. `items-center`
3. `gap-4` → gap: 16dp
4. `flex-1`
5. `justify-center`

**[81] `<div>`**

1. `flex`
2. `items-center`
3. `gap-2` → gap: 8dp

**[82] `<span>` — "CAN"**

1. `text-xs` → font-size: 12sp
2. `font-black` → font-weight: 900 (Black)

**[83] `<img>`**

1. `w-6` → width: 24dp
2. `h-4` → height: 16dp
3. `rounded-sm` → corner-radius: 2dp

**[84] `<span>` — "VS"**

1. `text-outline-variant` → color: outline-variant (#2E4A2C)
2. `text-[10px]` → font-size: 10sp
3. `font-bold` → font-weight: 700 (Bold)

**[85] `<div>`**

1. `flex`
2. `items-center`
3. `gap-2` → gap: 8dp

**[86] `<img>`**

1. `w-6` → width: 24dp
2. `h-4` → height: 16dp
3. `rounded-sm` → corner-radius: 2dp

**[87] `<span>` — "ESP"**

1. `text-xs` → font-size: 12sp
2. `font-black` → font-weight: 900 (Black)

**[88] `<span>` — "GROUP B"**

1. `bg-surface-variant/50` → background: surface-variant (#1E3020) @ 50%
2. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
3. `text-[9px]` → font-size: 9sp
4. `px-2` → horizontal padding: 8dp
5. `py-0.5` → vertical padding: 2dp
6. `rounded` → corner-radius: 8dp
7. `font-bold` → font-weight: 700 (Bold)
8. `tracking-tighter` → letter-spacing: -0.05em (× font-size for sp)

**[89] `<div>`**

1. `bg-surface` → background: surface (#141E12)
2. `rounded-xl` → corner-radius: 24dp
3. `p-4` → padding: 16dp
4. `flex`
5. `items-center`
6. `justify-between`
7. `border` → border-width: 1dp
8. `border-outline-variant/20` → border-color: outline-variant (#2E4A2C) @ 20%

- [90] `<div>` `flex flex-col`
**[91] `<span>` — "Tomorrow"**

1. `text-on-surface` → color: on-surface (#E2EEDF)
2. `font-black` → font-weight: 900 (Black)
3. `text-sm` → font-size: 14sp

**[92] `<span>` — "20:00"**

1. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
2. `text-[11px]` → font-size: 11sp
3. `font-bold` → font-weight: 700 (Bold)

**[93] `<div>`**

1. `flex`
2. `items-center`
3. `gap-4` → gap: 16dp
4. `flex-1`
5. `justify-center`

**[94] `<div>`**

1. `flex`
2. `items-center`
3. `gap-2` → gap: 8dp

**[95] `<span>` — "NED"**

1. `text-xs` → font-size: 12sp
2. `font-black` → font-weight: 900 (Black)

**[96] `<img>`**

1. `w-6` → width: 24dp
2. `h-4` → height: 16dp
3. `rounded-sm` → corner-radius: 2dp

**[97] `<span>` — "VS"**

1. `text-outline-variant` → color: outline-variant (#2E4A2C)
2. `text-[10px]` → font-size: 10sp
3. `font-bold` → font-weight: 700 (Bold)

**[98] `<div>`**

1. `flex`
2. `items-center`
3. `gap-2` → gap: 8dp

**[99] `<img>`**

1. `w-6` → width: 24dp
2. `h-4` → height: 16dp
3. `rounded-sm` → corner-radius: 2dp

**[100] `<span>` — "CHN"**

1. `text-xs` → font-size: 12sp
2. `font-black` → font-weight: 900 (Black)

**[101] `<span>` — "GROUP A"**

1. `bg-surface-variant/50` → background: surface-variant (#1E3020) @ 50%
2. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
3. `text-[9px]` → font-size: 9sp
4. `px-2` → horizontal padding: 8dp
5. `py-0.5` → vertical padding: 2dp
6. `rounded` → corner-radius: 8dp
7. `font-bold` → font-weight: 700 (Bold)
8. `tracking-tighter` → letter-spacing: -0.05em (× font-size for sp)

**[102] `<div>`**

1. `bg-surface` → background: surface (#141E12)
2. `rounded-xl` → corner-radius: 24dp
3. `p-4` → padding: 16dp
4. `flex`
5. `items-center`
6. `justify-between`
7. `border` → border-width: 1dp
8. `border-outline-variant/20` → border-color: outline-variant (#2E4A2C) @ 20%

- [103] `<div>` `flex flex-col`
**[104] `<span>` — "Jun 14"**

1. `text-on-surface` → color: on-surface (#E2EEDF)
2. `font-black` → font-weight: 900 (Black)
3. `text-sm` → font-size: 14sp

**[105] `<span>` — "11:00"**

1. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
2. `text-[11px]` → font-size: 11sp
3. `font-bold` → font-weight: 700 (Bold)

**[106] `<div>`**

1. `flex`
2. `items-center`
3. `gap-4` → gap: 16dp
4. `flex-1`
5. `justify-center`

**[107] `<div>`**

1. `flex`
2. `items-center`
3. `gap-2` → gap: 8dp

**[108] `<span>` — "POR"**

1. `text-xs` → font-size: 12sp
2. `font-black` → font-weight: 900 (Black)

**[109] `<img>`**

1. `w-6` → width: 24dp
2. `h-4` → height: 16dp
3. `rounded-sm` → corner-radius: 2dp

**[110] `<span>` — "VS"**

1. `text-outline-variant` → color: outline-variant (#2E4A2C)
2. `text-[10px]` → font-size: 10sp
3. `font-bold` → font-weight: 700 (Bold)

**[111] `<div>`**

1. `flex`
2. `items-center`
3. `gap-2` → gap: 8dp

**[112] `<img>`**

1. `w-6` → width: 24dp
2. `h-4` → height: 16dp
3. `rounded-sm` → corner-radius: 2dp

**[113] `<span>` — "AUS"**

1. `text-xs` → font-size: 12sp
2. `font-black` → font-weight: 900 (Black)

**[114] `<span>` — "GROUP C"**

1. `bg-surface-variant/50` → background: surface-variant (#1E3020) @ 50%
2. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
3. `text-[9px]` → font-size: 9sp
4. `px-2` → horizontal padding: 8dp
5. `py-0.5` → vertical padding: 2dp
6. `rounded` → corner-radius: 8dp
7. `font-bold` → font-weight: 700 (Bold)
8. `tracking-tighter` → letter-spacing: -0.05em (× font-size for sp)

### <!-- Quick Links / Explore -->

**[115] `<section>`**

1. `pb-8` → bottom padding: 32dp

**[116] `<h2>` — "Explore"**

1. `text-on-surface` → color: on-surface (#E2EEDF)
2. `font-bold` → font-weight: 700 (Bold)
3. `text-lg` → font-size: 18sp
4. `mb-4` → bottom margin: 16dp

**[117] `<div>`**

1. `grid`
2. `grid-cols-2`
3. `gap-3` → gap: 12dp

**[118] `<div>`**

1. `bg-surface-variant` → background: surface-variant (#1E3020)
2. `flex`
3. `items-center`
4. `gap-3` → gap: 12dp
5. `p-4` → padding: 16dp
6. `rounded-xl` → corner-radius: 24dp
7. `active:scale-95` (motion: interaction — DROP — touch press feedback)
8. `transition-transform` (motion: transition hint — Entrance/Value family)

**[119] `<span>` — "sports_soccer"**

1. `material-symbols-outlined`
2. `text-primary` → color: primary (#86E8AB)

**[120] `<span>` — "Matches"**

1. `text-sm` → font-size: 14sp
2. `font-black` → font-weight: 900 (Black)

**[121] `<div>`**

1. `bg-surface-variant` → background: surface-variant (#1E3020)
2. `flex`
3. `items-center`
4. `gap-3` → gap: 12dp
5. `p-4` → padding: 16dp
6. `rounded-xl` → corner-radius: 24dp
7. `active:scale-95` (motion: interaction — DROP — touch press feedback)
8. `transition-transform` (motion: transition hint — Entrance/Value family)

**[122] `<span>` — "grid_view"**

1. `material-symbols-outlined`
2. `text-primary` → color: primary (#86E8AB)

**[123] `<span>` — "Groups"**

1. `text-sm` → font-size: 14sp
2. `font-black` → font-weight: 900 (Black)

**[124] `<div>`**

1. `bg-surface-variant` → background: surface-variant (#1E3020)
2. `flex`
3. `items-center`
4. `gap-3` → gap: 12dp
5. `p-4` → padding: 16dp
6. `rounded-xl` → corner-radius: 24dp
7. `active:scale-95` (motion: interaction — DROP — touch press feedback)
8. `transition-transform` (motion: transition hint — Entrance/Value family)

**[125] `<span>` — "groups"**

1. `material-symbols-outlined`
2. `text-primary` → color: primary (#86E8AB)

**[126] `<span>` — "Teams"**

1. `text-sm` → font-size: 14sp
2. `font-black` → font-weight: 900 (Black)

**[127] `<div>`**

1. `bg-surface-variant` → background: surface-variant (#1E3020)
2. `flex`
3. `items-center`
4. `gap-3` → gap: 12dp
5. `p-4` → padding: 16dp
6. `rounded-xl` → corner-radius: 24dp
7. `active:scale-95` (motion: interaction — DROP — touch press feedback)
8. `transition-transform` (motion: transition hint — Entrance/Value family)

**[128] `<span>` — "account_tree"**

1. `material-symbols-outlined`
2. `text-primary` → color: primary (#86E8AB)

**[129] `<span>` — "Bracket"**

1. `text-sm` → font-size: 14sp
2. `font-black` → font-weight: 900 (Black)

### <!-- Bottom Nav Bar -->

**[130] `<nav>`**

1. `fixed` (positioning: fixed — Compose: Box overlay or BottomBar slot)
2. `bottom-0` → bottom: 0dp
3. `w-full` → width: 100%
4. `z-50` (z-index — Compose has no z-index; layering is order-based)
5. `h-[80px]` → height: 80px
6. `bg-surface` → background: surface (#141E12)
7. `flex`
8. `justify-around`
9. `items-center`
10. `px-2` → horizontal padding: 8dp
11. `py-3` → vertical padding: 12dp
12. `rounded-t-large` → corner-radius (t): 20dp
13. `shadow-[0_-4px_12px_rgba(0,0,0,0.5)]` → shadow-color: 0_-4px_12px_rgba(0,0,0,0.5)

### <!-- Today Active -->

**[131] `<a>`**

1. `flex`
2. `flex-col`
3. `items-center`
4. `justify-center`
5. `bg-primary-container` → background: primary-container (#005227)
6. `text-on-primary-container` → color: on-primary-container (#C8FFD7)
7. `rounded-xl` → corner-radius: 24dp
8. `px-5` → horizontal padding: 20dp
9. `py-1` → vertical padding: 4dp
10. `active:scale-90` (motion: interaction — DROP — touch press feedback)
11. `transition-transform` (motion: transition hint — Entrance/Value family)
12. `duration-200` (motion: transition hint — Entrance/Value family)

**[132] `<span>` — "calendar_today"**

1. `material-symbols-outlined`
- _inline style_: `font-variation-settings: 'FILL' 1;`

**[133] `<span>` — "Today"**

1. `font-label`
2. `text-[10px]` → font-size: 10sp
3. `uppercase`
4. `tracking-widest` → letter-spacing: 0.1em (× font-size for sp)
5. `mt-1` → top margin: 4dp

### <!-- Inactive Items -->

**[134] `<a>`**

1. `flex`
2. `flex-col`
3. `items-center`
4. `justify-center`
5. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
6. `hover:text-primary` (motion: web-only — DROP — pointer/hover)
7. `transition-all` (motion: transition hint — Entrance/Value family)
8. `active:scale-90` (motion: interaction — DROP — touch press feedback)
9. `transition-transform` (motion: transition hint — Entrance/Value family)
10. `duration-200` (motion: transition hint — Entrance/Value family)

- [135] `<span>` `material-symbols-outlined` — "sports_score"
**[136] `<span>` — "Matches"**

1. `font-label`
2. `text-[10px]` → font-size: 10sp
3. `uppercase`
4. `tracking-widest` → letter-spacing: 0.1em (× font-size for sp)
5. `mt-1` → top margin: 4dp

**[137] `<a>`**

1. `flex`
2. `flex-col`
3. `items-center`
4. `justify-center`
5. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
6. `hover:text-primary` (motion: web-only — DROP — pointer/hover)
7. `transition-all` (motion: transition hint — Entrance/Value family)
8. `active:scale-90` (motion: interaction — DROP — touch press feedback)
9. `transition-transform` (motion: transition hint — Entrance/Value family)
10. `duration-200` (motion: transition hint — Entrance/Value family)

- [138] `<span>` `material-symbols-outlined` — "grid_view"
**[139] `<span>` — "Groups"**

1. `font-label`
2. `text-[10px]` → font-size: 10sp
3. `uppercase`
4. `tracking-widest` → letter-spacing: 0.1em (× font-size for sp)
5. `mt-1` → top margin: 4dp

**[140] `<a>`**

1. `flex`
2. `flex-col`
3. `items-center`
4. `justify-center`
5. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
6. `hover:text-primary` (motion: web-only — DROP — pointer/hover)
7. `transition-all` (motion: transition hint — Entrance/Value family)
8. `active:scale-90` (motion: interaction — DROP — touch press feedback)
9. `transition-transform` (motion: transition hint — Entrance/Value family)
10. `duration-200` (motion: transition hint — Entrance/Value family)

- [141] `<span>` `material-symbols-outlined` — "groups"
**[142] `<span>` — "Teams"**

1. `font-label`
2. `text-[10px]` → font-size: 10sp
3. `uppercase`
4. `tracking-widest` → letter-spacing: 0.1em (× font-size for sp)
5. `mt-1` → top margin: 4dp

---
**Total elements**: 142 | **Visual**: 123 | **Layout-only**: 13 | **Total classes**: 590 | **Auto-converted**: 396 (67%)

