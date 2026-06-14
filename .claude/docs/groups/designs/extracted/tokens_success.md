# Token Inventory: stitch_success.html

## Tailwind Config Overrides

- **colors.background**: `#0A1209`
- **colors.error**: `#FFB4AB`
- **colors.error-container**: `#93000A`
- **colors.on-error**: `#690005`
- **colors.on-error-container**: `#FFDAD6`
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
            color: #E2EEDF;
            font-family: 'Public Sans', sans-serif;
            -webkit-tap-highlight-color: transparent;
        }
        .material-symbols-outlined {
            font-variation-settings: 'FILL' 0, 'wght' 400, 'GRAD' 0, 'opsz' 24;
        }
        .no-scrollbar::-webkit-scrollbar {
            display: none;
        }
        .no-scrollbar {
            -ms-overflow-style: none;
            scrollbar-width: none;
        }
        @keyframes pulse-soft {
            0%, 100% { opacity: 1; }
            50% { opacity: 0.5; }
        }
        .animate-pulse-soft {
            animation: pulse-soft 2s cubic-bezier(0.4, 0, 0.6, 1) infinite;
        }
body {
      min-height: max(884px, 100dvh);
    }
```

## Motion Inventory

Captured animation vocabulary. Bucket each token via the Web-Motion Policy in `.claude/skills/_shared/motion.md`: **KEEP** the 4 non-interaction families (Ambient bg, Loading/Attention loop, Entrance, Value-driven) + honor reduced-motion; **DROP** all touch press (`active:*`, ripple) and pointer/hover (`hover:*`, `group-hover:*`) feedback. Per-element `animate-*` / `transition-*` / `active:` / `hover:` tags are annotated inline in the Elements section below.

### @keyframes (<style> blocks)

- pulse-soft

### Keyframe magnitudes

Animated value ranges (the delta each animation moves through). Pin these in the blueprint's `## Motion` **Magnitude** column — they are the only source for scale/translate/opacity/offset amounts (duration/easing come from the shorthand above; the implementer must not invent magnitudes).

- **pulse-soft**: opacity 1→0.5

## Elements

Each class is followed by its deterministic token interpretation when one applies (e.g. `mt-4 → margin-top: 16dp`). Classes with no annotation are layout primitives, state variants, or unrecognised — interpret them yourself.

**Element formats:**
- **Visual elements** (any class converts to a visual token, or has inline style) get a full block with one line per class.
- **Layout-only elements** (only structural classes like `flex`, `items-center`, `justify-between`) get a single compact line — they still appear in order so structural mismatches (Row vs Column, arrangement, alignment) remain visible.
- **Classless text children** (e.g. `<span>Label</span>` inside a button) also appear as a one-liner with their text, so sibling DOM order inside a flex container is preserved — compare it against the Compose content lambda order.

- [1] `<html>` `dark`
**[2] `<body>`**

1. `bg-background` → background: background (#0A1209)
2. `min-h-screen` → min-height: 100vh/vw
3. `pb-24` → bottom padding: 96dp

### <!-- Top App Bar -->

**[3] `<header>`**

1. `bg-background` → background: background (#0A1209)
2. `flex`
3. `items-center`
4. `justify-between`
5. `px-4` → horizontal padding: 16dp
6. `h-16` → height: 64dp
7. `w-full` → width: 100%
8. `sticky` (positioning: sticky — Compose: Box overlay or BottomBar slot)
9. `top-0` → top: 0dp
10. `z-40` (z-index — Compose has no z-index; layering is order-based)

**[4] `<div>`**

1. `flex`
2. `items-center`
3. `gap-4` → gap: 16dp

**[5] `<span>` — "grid_view"**

1. `material-symbols-outlined`
2. `text-primary` → color: primary (#86E8AB)
3. `hover:opacity-80` (motion: web-only — DROP — pointer/hover)
4. `transition-opacity` (motion: transition hint — Entrance/Value family)
5. `cursor-pointer` (motion: web-only — DROP — pointer/hover)

**[6] `<h1>` — "GROUPS"**

1. `font-headline`
2. `text-headline-medium`
3. `font-bold` → font-weight: 700 (Bold)
4. `tracking-tight` → letter-spacing: -0.025em (× font-size for sp)
5. `text-primary` → color: primary (#86E8AB)
6. `uppercase`

**[7] `<div>`**

1. `flex`
2. `items-center`
3. `gap-3` → gap: 12dp

**[8] `<span>` — "search"**

1. `material-symbols-outlined`
2. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)

### <!-- Group Selector (Sticky Row) -->

**[9] `<nav>`**

1. `sticky` (positioning: sticky — Compose: Box overlay or BottomBar slot)
2. `top-16` → top: 64dp
3. `bg-background/95` → background: background (#0A1209) @ 95%
4. `backdrop-blur-md`
5. `z-30` (z-index — Compose has no z-index; layering is order-based)
6. `py-3` → vertical padding: 12dp
7. `overflow-x-auto`
8. `no-scrollbar`
9. `border-b` → border-b width: 1dp
10. `border-outline-variant/30` → border-color: outline-variant (#2E4A2C) @ 30%
11. `px-4` → horizontal padding: 16dp

**[10] `<div>`**

1. `flex`
2. `gap-2` → gap: 8dp
3. `min-w-max`

**[11] `<button>` — "Group A"**

1. `bg-primary` → background: primary (#86E8AB)
2. `text-on-primary` → color: on-primary (#003919)
3. `font-bold` → font-weight: 700 (Bold)
4. `px-5` → horizontal padding: 20dp
5. `py-2` → vertical padding: 8dp
6. `rounded-xl` → corner-radius: 24dp
7. `transition-all` (motion: transition hint — Entrance/Value family)
8. `active:scale-95` (motion: interaction — DROP — touch press feedback)

**[12] `<button>` — "Group B"**

1. `bg-surface-variant` → background: surface-variant (#1E3020)
2. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
3. `font-semibold` → font-weight: 600 (SemiBold)
4. `px-5` → horizontal padding: 20dp
5. `py-2` → vertical padding: 8dp
6. `rounded-xl` → corner-radius: 24dp
7. `transition-all` (motion: transition hint — Entrance/Value family)
8. `hover:bg-outline-variant` (motion: web-only — DROP — pointer/hover)

**[13] `<button>` — "Group C"**

1. `bg-surface-variant` → background: surface-variant (#1E3020)
2. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
3. `font-semibold` → font-weight: 600 (SemiBold)
4. `px-5` → horizontal padding: 20dp
5. `py-2` → vertical padding: 8dp
6. `rounded-xl` → corner-radius: 24dp
7. `transition-all` (motion: transition hint — Entrance/Value family)
8. `hover:bg-outline-variant` (motion: web-only — DROP — pointer/hover)

**[14] `<button>` — "Group D"**

1. `bg-surface-variant` → background: surface-variant (#1E3020)
2. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
3. `font-semibold` → font-weight: 600 (SemiBold)
4. `px-5` → horizontal padding: 20dp
5. `py-2` → vertical padding: 8dp
6. `rounded-xl` → corner-radius: 24dp
7. `transition-all` (motion: transition hint — Entrance/Value family)
8. `hover:bg-outline-variant` (motion: web-only — DROP — pointer/hover)

**[15] `<button>` — "Group E"**

1. `bg-surface-variant` → background: surface-variant (#1E3020)
2. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
3. `font-semibold` → font-weight: 600 (SemiBold)
4. `px-5` → horizontal padding: 20dp
5. `py-2` → vertical padding: 8dp
6. `rounded-xl` → corner-radius: 24dp
7. `transition-all` (motion: transition hint — Entrance/Value family)
8. `hover:bg-outline-variant` (motion: web-only — DROP — pointer/hover)

**[16] `<button>` — "Group F"**

1. `bg-surface-variant` → background: surface-variant (#1E3020)
2. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
3. `font-semibold` → font-weight: 600 (SemiBold)
4. `px-5` → horizontal padding: 20dp
5. `py-2` → vertical padding: 8dp
6. `rounded-xl` → corner-radius: 24dp
7. `transition-all` (motion: transition hint — Entrance/Value family)
8. `hover:bg-outline-variant` (motion: web-only — DROP — pointer/hover)

**[17] `<button>` — "Group G"**

1. `bg-surface-variant` → background: surface-variant (#1E3020)
2. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
3. `font-semibold` → font-weight: 600 (SemiBold)
4. `px-5` → horizontal padding: 20dp
5. `py-2` → vertical padding: 8dp
6. `rounded-xl` → corner-radius: 24dp
7. `transition-all` (motion: transition hint — Entrance/Value family)
8. `hover:bg-outline-variant` (motion: web-only — DROP — pointer/hover)

**[18] `<button>` — "Group H"**

1. `bg-surface-variant` → background: surface-variant (#1E3020)
2. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
3. `font-semibold` → font-weight: 600 (SemiBold)
4. `px-5` → horizontal padding: 20dp
5. `py-2` → vertical padding: 8dp
6. `rounded-xl` → corner-radius: 24dp
7. `transition-all` (motion: transition hint — Entrance/Value family)
8. `hover:bg-outline-variant` (motion: web-only — DROP — pointer/hover)

**[19] `<main>`**

1. `px-4` → horizontal padding: 16dp
2. `py-6` → vertical padding: 24dp
3. `space-y-8` → children spaced 32dp vertically

### <!-- Standings Table -->

**[21] `<div>`**

1. `bg-surface` → background: surface (#141E12)
2. `rounded-xl` → corner-radius: 24dp
3. `overflow-hidden`
4. `shadow-2xl` → shadow: ~24dp elevation
5. `border` → border-width: 1dp
6. `border-outline-variant/20` → border-color: outline-variant (#2E4A2C) @ 20%

**[22] `<div>`**

1. `px-4` → horizontal padding: 16dp
2. `py-3` → vertical padding: 12dp
3. `border-b` → border-b width: 1dp
4. `border-outline-variant/30` → border-color: outline-variant (#2E4A2C) @ 30%
5. `flex`
6. `justify-between`
7. `items-center`
8. `bg-primary-container/10` → background: primary-container (#005227) @ 10%

**[23] `<h2>` — "STANDINGS: GROUP A"**

1. `font-bold` → font-weight: 700 (Bold)
2. `text-on-surface` → color: on-surface (#E2EEDF)
3. `tracking-wide` → letter-spacing: 0.025em (× font-size for sp)

- [24] `<div>` `overflow-x-auto`
**[25] `<table>`**

1. `w-full` → width: 100%
2. `text-left`
3. `border-collapse`

**[27] `<tr>`**

1. `text-[10px]` → font-size: 10sp
2. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
3. `uppercase`
4. `tracking-tighter` → letter-spacing: -0.05em (× font-size for sp)
5. `font-bold` → font-weight: 700 (Bold)
6. `border-b` → border-b width: 1dp
7. `border-outline-variant/20` → border-color: outline-variant (#2E4A2C) @ 20%
8. `bg-surface-variant/30` → background: surface-variant (#1E3020) @ 30%

**[28] `<th>` — "#"**

1. `px-3` → horizontal padding: 12dp
2. `py-3` → vertical padding: 12dp
3. `w-8` → width: 32dp

**[29] `<th>` — "Team"**

1. `px-2` → horizontal padding: 8dp
2. `py-3` → vertical padding: 12dp

**[30] `<th>` — "MP"**

1. `px-2` → horizontal padding: 8dp
2. `py-3` → vertical padding: 12dp
3. `text-center`

**[31] `<th>` — "W"**

1. `px-2` → horizontal padding: 8dp
2. `py-3` → vertical padding: 12dp
3. `text-center`

**[32] `<th>` — "D"**

1. `px-1` → horizontal padding: 4dp
2. `py-3` → vertical padding: 12dp
3. `text-center`

**[33] `<th>` — "L"**

1. `px-1` → horizontal padding: 4dp
2. `py-3` → vertical padding: 12dp
3. `text-center`

**[34] `<th>` — "GF"**

1. `px-2` → horizontal padding: 8dp
2. `py-3` → vertical padding: 12dp
3. `text-center`

**[35] `<th>` — "GA"**

1. `px-2` → horizontal padding: 8dp
2. `py-3` → vertical padding: 12dp
3. `text-center`

**[36] `<th>` — "GD"**

1. `px-2` → horizontal padding: 8dp
2. `py-3` → vertical padding: 12dp
3. `text-center`

**[37] `<th>` — "PTS"**

1. `px-3` → horizontal padding: 12dp
2. `py-3` → vertical padding: 12dp
3. `text-center`
4. `text-primary` → color: primary (#86E8AB)

**[38] `<tbody>`**

1. `text-sm` → font-size: 14sp
2. `font-medium` → font-weight: 500 (Medium)

### <!-- Row 1: Mexico -->

**[39] `<tr>`**

1. `border-b` → border-b width: 1dp
2. `border-outline-variant/10` → border-color: outline-variant (#2E4A2C) @ 10%
3. `bg-primary-container/20` → background: primary-container (#005227) @ 20%
4. `relative`

**[40] `<td>`**

1. `px-3` → horizontal padding: 12dp
2. `py-4` → vertical padding: 16dp
3. `flex`
4. `items-center`
5. `gap-2` → gap: 8dp

**[41] `<div>` — "1"**

1. `absolute` (positioning: absolute — Compose: Box overlay or BottomBar slot)
2. `left-0` → left: 0dp
3. `top-0` → top: 0dp
4. `bottom-0` → bottom: 0dp
5. `w-1` → width: 4dp
6. `bg-primary` → background: primary (#86E8AB)

**[42] `<td>`**

1. `px-2` → horizontal padding: 8dp
2. `py-4` → vertical padding: 16dp

**[43] `<div>`**

1. `flex`
2. `items-center`
3. `gap-2` → gap: 8dp

**[44] `<div>`**

1. `w-5` → width: 20dp
2. `h-5` → height: 20dp
3. `rounded-sm` → corner-radius: 2dp
4. `bg-green-900` → background: green-900
5. `border` → border-width: 1dp
6. `border-outline-variant` → border-color: outline-variant (#2E4A2C)
7. `flex`
8. `items-center`
9. `justify-center`
10. `overflow-hidden`

**[46] `<span>` — "MEX"**

1. `font-bold` → font-weight: 700 (Bold)

**[47] `<td>` — "3"**

1. `px-2` → horizontal padding: 8dp
2. `py-4` → vertical padding: 16dp
3. `text-center`

**[48] `<td>` — "2"**

1. `px-2` → horizontal padding: 8dp
2. `py-4` → vertical padding: 16dp
3. `text-center`

**[49] `<td>` — "1"**

1. `px-1` → horizontal padding: 4dp
2. `py-4` → vertical padding: 16dp
3. `text-center`

**[50] `<td>` — "0"**

1. `px-1` → horizontal padding: 4dp
2. `py-4` → vertical padding: 16dp
3. `text-center`

**[51] `<td>` — "5"**

1. `px-2` → horizontal padding: 8dp
2. `py-4` → vertical padding: 16dp
3. `text-center`

**[52] `<td>` — "2"**

1. `px-2` → horizontal padding: 8dp
2. `py-4` → vertical padding: 16dp
3. `text-center`

**[53] `<td>` — "+3"**

1. `px-2` → horizontal padding: 8dp
2. `py-4` → vertical padding: 16dp
3. `text-center`

**[54] `<td>` — "7"**

1. `px-3` → horizontal padding: 12dp
2. `py-4` → vertical padding: 16dp
3. `text-center`
4. `font-bold` → font-weight: 700 (Bold)
5. `text-primary` → color: primary (#86E8AB)

### <!-- Row 2: Brazil -->

**[55] `<tr>`**

1. `border-b` → border-b width: 1dp
2. `border-outline-variant/10` → border-color: outline-variant (#2E4A2C) @ 10%
3. `bg-primary-container/10` → background: primary-container (#005227) @ 10%
4. `relative`

**[56] `<td>`**

1. `px-3` → horizontal padding: 12dp
2. `py-4` → vertical padding: 16dp
3. `flex`
4. `items-center`
5. `gap-2` → gap: 8dp

**[57] `<div>` — "2"**

1. `absolute` (positioning: absolute — Compose: Box overlay or BottomBar slot)
2. `left-0` → left: 0dp
3. `top-0` → top: 0dp
4. `bottom-0` → bottom: 0dp
5. `w-1` → width: 4dp
6. `bg-primary` → background: primary (#86E8AB)

**[58] `<td>`**

1. `px-2` → horizontal padding: 8dp
2. `py-4` → vertical padding: 16dp

**[59] `<div>`**

1. `flex`
2. `items-center`
3. `gap-2` → gap: 8dp

**[60] `<div>`**

1. `w-5` → width: 20dp
2. `h-5` → height: 20dp
3. `rounded-sm` → corner-radius: 2dp
4. `bg-yellow-600` → background: yellow-600
5. `border` → border-width: 1dp
6. `border-outline-variant` → border-color: outline-variant (#2E4A2C)
7. `flex`
8. `items-center`
9. `justify-center`
10. `overflow-hidden`

**[62] `<span>` — "BRA"**

1. `font-bold` → font-weight: 700 (Bold)

**[63] `<td>` — "3"**

1. `px-2` → horizontal padding: 8dp
2. `py-4` → vertical padding: 16dp
3. `text-center`

**[64] `<td>` — "1"**

1. `px-2` → horizontal padding: 8dp
2. `py-4` → vertical padding: 16dp
3. `text-center`

**[65] `<td>` — "1"**

1. `px-1` → horizontal padding: 4dp
2. `py-4` → vertical padding: 16dp
3. `text-center`

**[66] `<td>` — "1"**

1. `px-1` → horizontal padding: 4dp
2. `py-4` → vertical padding: 16dp
3. `text-center`

**[67] `<td>` — "4"**

1. `px-2` → horizontal padding: 8dp
2. `py-4` → vertical padding: 16dp
3. `text-center`

**[68] `<td>` — "3"**

1. `px-2` → horizontal padding: 8dp
2. `py-4` → vertical padding: 16dp
3. `text-center`

**[69] `<td>` — "+1"**

1. `px-2` → horizontal padding: 8dp
2. `py-4` → vertical padding: 16dp
3. `text-center`

**[70] `<td>` — "4"**

1. `px-3` → horizontal padding: 12dp
2. `py-4` → vertical padding: 16dp
3. `text-center`
4. `font-bold` → font-weight: 700 (Bold)
5. `text-primary` → color: primary (#86E8AB)

### <!-- Row 3: Croatia -->

**[71] `<tr>`**

1. `border-b` → border-b width: 1dp
2. `border-outline-variant/10` → border-color: outline-variant (#2E4A2C) @ 10%

**[72] `<td>` — "3"**

1. `px-3` → horizontal padding: 12dp
2. `py-4` → vertical padding: 16dp

**[73] `<td>`**

1. `px-2` → horizontal padding: 8dp
2. `py-4` → vertical padding: 16dp

**[74] `<div>`**

1. `flex`
2. `items-center`
3. `gap-2` → gap: 8dp

**[75] `<div>`**

1. `w-5` → width: 20dp
2. `h-5` → height: 20dp
3. `rounded-sm` → corner-radius: 2dp
4. `bg-red-800` → background: red-800
5. `border` → border-width: 1dp
6. `border-outline-variant` → border-color: outline-variant (#2E4A2C)
7. `flex`
8. `items-center`
9. `justify-center`
10. `overflow-hidden`

**[77] `<span>` — "CRO"**

1. `font-bold` → font-weight: 700 (Bold)

**[78] `<td>` — "3"**

1. `px-2` → horizontal padding: 8dp
2. `py-4` → vertical padding: 16dp
3. `text-center`

**[79] `<td>` — "1"**

1. `px-2` → horizontal padding: 8dp
2. `py-4` → vertical padding: 16dp
3. `text-center`

**[80] `<td>` — "1"**

1. `px-1` → horizontal padding: 4dp
2. `py-4` → vertical padding: 16dp
3. `text-center`

**[81] `<td>` — "1"**

1. `px-1` → horizontal padding: 4dp
2. `py-4` → vertical padding: 16dp
3. `text-center`

**[82] `<td>` — "3"**

1. `px-2` → horizontal padding: 8dp
2. `py-4` → vertical padding: 16dp
3. `text-center`

**[83] `<td>` — "3"**

1. `px-2` → horizontal padding: 8dp
2. `py-4` → vertical padding: 16dp
3. `text-center`

**[84] `<td>` — "0"**

1. `px-2` → horizontal padding: 8dp
2. `py-4` → vertical padding: 16dp
3. `text-center`

**[85] `<td>` — "4"**

1. `px-3` → horizontal padding: 12dp
2. `py-4` → vertical padding: 16dp
3. `text-center`
4. `font-bold` → font-weight: 700 (Bold)
5. `text-on-surface` → color: on-surface (#E2EEDF)

### <!-- Row 4: Ghana -->

**[87] `<td>` — "4"**

1. `px-3` → horizontal padding: 12dp
2. `py-4` → vertical padding: 16dp

**[88] `<td>`**

1. `px-2` → horizontal padding: 8dp
2. `py-4` → vertical padding: 16dp

**[89] `<div>`**

1. `flex`
2. `items-center`
3. `gap-2` → gap: 8dp

**[90] `<div>`**

1. `w-5` → width: 20dp
2. `h-5` → height: 20dp
3. `rounded-sm` → corner-radius: 2dp
4. `bg-yellow-900` → background: yellow-900
5. `border` → border-width: 1dp
6. `border-outline-variant` → border-color: outline-variant (#2E4A2C)
7. `flex`
8. `items-center`
9. `justify-center`
10. `overflow-hidden`

**[92] `<span>` — "GHA"**

1. `font-bold` → font-weight: 700 (Bold)

**[93] `<td>` — "3"**

1. `px-2` → horizontal padding: 8dp
2. `py-4` → vertical padding: 16dp
3. `text-center`

**[94] `<td>` — "0"**

1. `px-2` → horizontal padding: 8dp
2. `py-4` → vertical padding: 16dp
3. `text-center`

**[95] `<td>` — "1"**

1. `px-1` → horizontal padding: 4dp
2. `py-4` → vertical padding: 16dp
3. `text-center`

**[96] `<td>` — "2"**

1. `px-1` → horizontal padding: 4dp
2. `py-4` → vertical padding: 16dp
3. `text-center`

**[97] `<td>` — "1"**

1. `px-2` → horizontal padding: 8dp
2. `py-4` → vertical padding: 16dp
3. `text-center`

**[98] `<td>` — "7"**

1. `px-2` → horizontal padding: 8dp
2. `py-4` → vertical padding: 16dp
3. `text-center`

**[99] `<td>` — "-6"**

1. `px-2` → horizontal padding: 8dp
2. `py-4` → vertical padding: 16dp
3. `text-center`
4. `text-error` → color: error (#FFB4AB)

**[100] `<td>` — "1"**

1. `px-3` → horizontal padding: 12dp
2. `py-4` → vertical padding: 16dp
3. `text-center`
4. `font-bold` → font-weight: 700 (Bold)
5. `text-on-surface` → color: on-surface (#E2EEDF)

### <!-- Group Fixtures Section -->

**[101] `<section>`**

1. `space-y-4` → children spaced 16dp vertically

- [102] `<div>` `flex items-center justify-between`
**[103] `<h3>` — "Group fixtures"**

1. `text-xl` → font-size: 20sp
2. `font-bold` → font-weight: 700 (Bold)
3. `text-on-surface` → color: on-surface (#E2EEDF)

**[104] `<div>`**

1. `grid`
2. `gap-3` → gap: 12dp

### <!-- Match 2: LIVE (Newest first) -->

**[105] `<div>`**

1. `bg-surface` → background: surface (#141E12)
2. `border-2` → border-width: 2dp
3. `border-primary/20` → border-color: primary (#86E8AB) @ 20%
4. `rounded-xl` → corner-radius: 24dp
5. `p-4` → padding: 16dp
6. `flex`
7. `items-center`
8. `justify-between`
9. `relative`
10. `overflow-hidden`
11. `active:scale-95` (motion: interaction — DROP — touch press feedback)
12. `transition-transform` (motion: transition hint — Entrance/Value family)

**[106] `<div>`**

1. `absolute` (positioning: absolute — Compose: Box overlay or BottomBar slot)
2. `top-0` → top: 0dp
3. `right-0` → right: 0dp
4. `p-1.5` → padding: 6dp

**[107] `<span>`**

1. `flex`
2. `items-center`
3. `gap-1.5` → gap: 6dp
4. `bg-error` → background: error (#FFB4AB)
5. `text-on-error` → color: on-error (#690005)
6. `text-[8px]` → font-size: 8sp
7. `font-black` → font-weight: 900 (Black)
8. `px-2` → horizontal padding: 8dp
9. `py-0.5` → vertical padding: 2dp
10. `rounded-full` → corner-radius: CircleShape
11. `uppercase`
12. `animate-pulse-soft` (motion: looping 'pulse-soft' — looping (family: infer from keyframes))

**[108] `<span>` — "Live 54'"**

1. `w-1` → width: 4dp
2. `h-1` → height: 4dp
3. `bg-on-error` → background: on-error (#690005)
4. `rounded-full` → corner-radius: CircleShape

**[109] `<div>`**

1. `flex`
2. `items-center`
3. `gap-4` → gap: 16dp
4. `flex-1`

**[110] `<div>`**

1. `text-center`
2. `w-12` → width: 48dp

**[111] `<span>` — "CRO"**

1. `block`
2. `font-bold` → font-weight: 700 (Bold)
3. `text-lg` → font-size: 18sp

**[112] `<div>`**

1. `flex`
2. `items-center`
3. `justify-center`
4. `gap-3` → gap: 12dp
5. `bg-primary-container/30` → background: primary-container (#005227) @ 30%
6. `px-4` → horizontal padding: 16dp
7. `py-2` → vertical padding: 8dp
8. `rounded-lg` → corner-radius: 16dp
9. `border` → border-width: 1dp
10. `border-primary/20` → border-color: primary (#86E8AB) @ 20%

**[113] `<span>` — "1"**

1. `text-2xl` → font-size: 24sp
2. `font-extrabold` → font-weight: 800 (ExtraBold)
3. `text-on-surface` → color: on-surface (#E2EEDF)

**[114] `<span>` — "-"**

1. `text-tertiary` → color: tertiary (#4FC3F7)
2. `font-bold` → font-weight: 700 (Bold)
3. `text-xs` → font-size: 12sp
4. `tracking-widest` → letter-spacing: 0.1em (× font-size for sp)

**[115] `<span>` — "1"**

1. `text-2xl` → font-size: 24sp
2. `font-extrabold` → font-weight: 800 (ExtraBold)
3. `text-on-surface` → color: on-surface (#E2EEDF)

**[116] `<div>`**

1. `text-center`
2. `w-12` → width: 48dp

**[117] `<span>` — "GHA"**

1. `block`
2. `font-bold` → font-weight: 700 (Bold)
3. `text-lg` → font-size: 18sp

**[118] `<span>` — "stadium"**

1. `material-symbols-outlined`
2. `text-primary` → color: primary (#86E8AB)

### <!-- Match 1: Finished -->

**[119] `<div>`**

1. `bg-surface` → background: surface (#141E12)
2. `border` → border-width: 1dp
3. `border-outline-variant/30` → border-color: outline-variant (#2E4A2C) @ 30%
4. `rounded-xl` → corner-radius: 24dp
5. `p-4` → padding: 16dp
6. `flex`
7. `items-center`
8. `justify-between`
9. `group`
10. `active:scale-95` (motion: interaction — DROP — touch press feedback)
11. `transition-transform` (motion: transition hint — Entrance/Value family)

**[120] `<div>`**

1. `flex`
2. `items-center`
3. `gap-4` → gap: 16dp
4. `flex-1`

**[121] `<div>`**

1. `text-center`
2. `w-12` → width: 48dp

**[122] `<span>` — "MEX"**

1. `block`
2. `font-bold` → font-weight: 700 (Bold)
3. `text-lg` → font-size: 18sp

**[123] `<div>`**

1. `flex`
2. `items-center`
3. `justify-center`
4. `gap-3` → gap: 12dp
5. `bg-background/50` → background: background (#0A1209) @ 50%
6. `px-4` → horizontal padding: 16dp
7. `py-2` → vertical padding: 8dp
8. `rounded-lg` → corner-radius: 16dp
9. `border` → border-width: 1dp
10. `border-outline-variant/20` → border-color: outline-variant (#2E4A2C) @ 20%

**[124] `<span>` — "2"**

1. `text-2xl` → font-size: 24sp
2. `font-extrabold` → font-weight: 800 (ExtraBold)
3. `text-primary` → color: primary (#86E8AB)

**[125] `<span>` — "FT"**

1. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
2. `font-bold` → font-weight: 700 (Bold)
3. `text-xs` → font-size: 12sp

**[126] `<span>` — "1"**

1. `text-2xl` → font-size: 24sp
2. `font-extrabold` → font-weight: 800 (ExtraBold)
3. `text-on-surface` → color: on-surface (#E2EEDF)

**[127] `<div>`**

1. `text-center`
2. `w-12` → width: 48dp

**[128] `<span>` — "BRA"**

1. `block`
2. `font-bold` → font-weight: 700 (Bold)
3. `text-lg` → font-size: 18sp

**[129] `<span>` — "chevron_right"**

1. `material-symbols-outlined`
2. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
3. `opacity-50` → opacity: 0.5
4. `group-hover:opacity-100` (motion: web-only — DROP — pointer/hover)
5. `transition-opacity` (motion: transition hint — Entrance/Value family)

### <!-- Match 3: Upcoming -->

**[130] `<div>`**

1. `bg-surface` → background: surface (#141E12)
2. `border` → border-width: 1dp
3. `border-outline-variant/30` → border-color: outline-variant (#2E4A2C) @ 30%
4. `rounded-xl` → corner-radius: 24dp
5. `p-4` → padding: 16dp
6. `flex`
7. `items-center`
8. `justify-between`
9. `active:scale-95` (motion: interaction — DROP — touch press feedback)
10. `transition-transform` (motion: transition hint — Entrance/Value family)

**[131] `<div>`**

1. `flex`
2. `items-center`
3. `gap-4` → gap: 16dp
4. `flex-1`

**[132] `<div>`**

1. `text-center`
2. `w-12` → width: 48dp

**[133] `<span>` — "MEX"**

1. `block`
2. `font-bold` → font-weight: 700 (Bold)
3. `text-lg` → font-size: 18sp

- [134] `<div>` `flex-1 flex flex-col items-center`
**[135] `<span>` — "June 24"**

1. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
2. `font-bold` → font-weight: 700 (Bold)
3. `text-xs` → font-size: 12sp
4. `uppercase`
5. `mb-1` → bottom margin: 4dp

**[136] `<div>` — "18:00"**

1. `bg-background/80` → background: background (#0A1209) @ 80%
2. `px-5` → horizontal padding: 20dp
3. `py-2` → vertical padding: 8dp
4. `rounded-lg` → corner-radius: 16dp
5. `border` → border-width: 1dp
6. `border-outline-variant/20` → border-color: outline-variant (#2E4A2C) @ 20%
7. `font-black` → font-weight: 900 (Black)
8. `text-xl` → font-size: 20sp
9. `tracking-tighter` → letter-spacing: -0.05em (× font-size for sp)
10. `text-on-surface` → color: on-surface (#E2EEDF)

**[137] `<div>`**

1. `text-center`
2. `w-12` → width: 48dp

**[138] `<span>` — "GHA"**

1. `block`
2. `font-bold` → font-weight: 700 (Bold)
3. `text-lg` → font-size: 18sp

**[139] `<span>` — "calendar_today"**

1. `material-symbols-outlined`
2. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)

### <!-- Bottom Navigation Bar -->

**[140] `<nav>`**

1. `fixed` (positioning: fixed — Compose: Box overlay or BottomBar slot)
2. `bottom-0` → bottom: 0dp
3. `left-0` → left: 0dp
4. `w-full` → width: 100%
5. `z-50` (z-index — Compose has no z-index; layering is order-based)
6. `flex`
7. `justify-around`
8. `items-center`
9. `px-4` → horizontal padding: 16dp
10. `py-3` → vertical padding: 12dp
11. `pb-safe`
12. `bg-surface` → background: surface (#141E12)
13. `shadow-lg` → shadow: ~8dp elevation
14. `rounded-t-xl` → corner-radius (t): 24dp

**[141] `<button>`**

1. `flex`
2. `flex-col`
3. `items-center`
4. `justify-center`
5. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
6. `hover:text-primary` (motion: web-only — DROP — pointer/hover)
7. `transition-colors` (motion: transition hint — Entrance/Value family)
8. `active:scale-90` (motion: interaction — DROP — touch press feedback)
9. `duration-150` (motion: transition hint — Entrance/Value family)

**[142] `<span>` — "calendar_today"**

1. `material-symbols-outlined`
2. `mb-1` → bottom margin: 4dp

**[143] `<span>` — "Today"**

1. `font-label`
2. `text-label-small`
3. `uppercase`
4. `tracking-tighter` → letter-spacing: -0.05em (× font-size for sp)
5. `text-[10px]` → font-size: 10sp

**[144] `<button>`**

1. `flex`
2. `flex-col`
3. `items-center`
4. `justify-center`
5. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
6. `hover:text-primary` (motion: web-only — DROP — pointer/hover)
7. `transition-colors` (motion: transition hint — Entrance/Value family)
8. `active:scale-90` (motion: interaction — DROP — touch press feedback)
9. `duration-150` (motion: transition hint — Entrance/Value family)

**[145] `<span>` — "sports_soccer"**

1. `material-symbols-outlined`
2. `mb-1` → bottom margin: 4dp

**[146] `<span>` — "Matches"**

1. `font-label`
2. `text-label-small`
3. `uppercase`
4. `tracking-tighter` → letter-spacing: -0.05em (× font-size for sp)
5. `text-[10px]` → font-size: 10sp

**[147] `<button>`**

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
11. `duration-150` (motion: transition hint — Entrance/Value family)

**[148] `<span>` — "groups"**

1. `material-symbols-outlined`
2. `mb-1` → bottom margin: 4dp

**[149] `<span>` — "Groups"**

1. `font-label`
2. `text-label-small`
3. `uppercase`
4. `tracking-tighter` → letter-spacing: -0.05em (× font-size for sp)
5. `text-[10px]` → font-size: 10sp

**[150] `<button>`**

1. `flex`
2. `flex-col`
3. `items-center`
4. `justify-center`
5. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
6. `hover:text-primary` (motion: web-only — DROP — pointer/hover)
7. `transition-colors` (motion: transition hint — Entrance/Value family)
8. `active:scale-90` (motion: interaction — DROP — touch press feedback)
9. `duration-150` (motion: transition hint — Entrance/Value family)

**[151] `<span>` — "shield"**

1. `material-symbols-outlined`
2. `mb-1` → bottom margin: 4dp

**[152] `<span>` — "Teams"**

1. `font-label`
2. `text-label-small`
3. `uppercase`
4. `tracking-tighter` → letter-spacing: -0.05em (× font-size for sp)
5. `text-[10px]` → font-size: 10sp

### <!-- Background Decoration -->

**[153] `<div>`**

1. `fixed` (positioning: fixed — Compose: Box overlay or BottomBar slot)
2. `inset-0` → inset: 0dp
3. `pointer-events-none`
4. `-z-10`
5. `overflow-hidden`

**[154] `<div>`**

1. `absolute` (positioning: absolute — Compose: Box overlay or BottomBar slot)
2. `-top-24` → top: -96dp
3. `-right-24` → right: -96dp
4. `w-64` → width: 256dp
5. `h-64` → height: 256dp
6. `bg-primary/5` → background: primary (#86E8AB) @ 5%
7. `rounded-full` → corner-radius: CircleShape
8. `blur-[100px]`

**[155] `<div>`**

1. `absolute` (positioning: absolute — Compose: Box overlay or BottomBar slot)
2. `top-1/2` → top: 50.0%
3. `-left-32` → left: -128dp
4. `w-96` → width: 384dp
5. `h-96` → height: 384dp
6. `bg-primary-container/5` → background: primary-container (#005227) @ 5%
7. `rounded-full` → corner-radius: CircleShape
8. `blur-[120px]`

---
**Total elements**: 155 | **Visual**: 144 | **Layout-only**: 4 | **Total classes**: 652 | **Auto-converted**: 407 (62%)

