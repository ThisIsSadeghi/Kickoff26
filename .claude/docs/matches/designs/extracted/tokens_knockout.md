# Token Inventory: stitch_knockout.html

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
- **borderRadius.large**: `20px`
- **borderRadius.medium**: `12px`
- **borderRadius.small**: `6px`
- **borderRadius.xl**: `1.5rem`
- **fontFamily.body**: `Public Sans`
- **fontFamily.display**: `Outfit`
- **fontFamily.headline**: `Outfit`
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
        .bracket-connector {
            position: absolute;
            border-color: #2E4A2C; /* outline-variant */
            border-style: solid;
            pointer-events: none;
        }
        .connector-right {
            border-width: 1px 1px 1px 0;
            border-radius: 0 8px 8px 0;
        }
        .connector-left {
            border-width: 0 0 1px 0;
        }
```

## Motion Inventory

Captured animation vocabulary. Bucket each token via the Web-Motion Policy in `.claude/skills/_shared/motion.md`: **KEEP** the 4 non-interaction families (Ambient bg, Loading/Attention loop, Entrance, Value-driven) + honor reduced-motion; **DROP** all touch press (`active:*`, ripple) and pointer/hover (`hover:*`, `group-hover:*`) feedback. Per-element `animate-*` / `transition-*` / `active:` / `hover:` tags are annotated inline in the Elements section below.

### JS animation drivers

- toggle/accordion/segment/tab (Value-driven)
- count-up number (Value-driven)

## Elements

Each class is followed by its deterministic token interpretation when one applies (e.g. `mt-4 → margin-top: 16dp`). Classes with no annotation are layout primitives, state variants, or unrecognised — interpret them yourself.

**Element formats:**
- **Visual elements** (any class converts to a visual token, or has inline style) get a full block with one line per class.
- **Layout-only elements** (only structural classes like `flex`, `items-center`, `justify-between`) get a single compact line — they still appear in order so structural mismatches (Row vs Column, arrangement, alignment) remain visible.
- **Classless text children** (e.g. `<span>Label</span>` inside a button) also appear as a one-liner with their text, so sibling DOM order inside a flex container is preserved — compare it against the Compose content lambda order.

- [1] `<html>` `dark`
**[2] `<body>`**

1. `bg-background` → background: background (#0A1209)
2. `text-on-surface` → color: on-surface (#E2EEDF)
3. `font-body`
4. `selection:bg-primary/30`

### <!-- TOP APP BAR -->

**[3] `<header>`**

1. `fixed` (positioning: fixed — Compose: Box overlay or BottomBar slot)
2. `top-0` → top: 0dp
3. `left-0` → left: 0dp
4. `right-0` → right: 0dp
5. `z-50` (z-index — Compose has no z-index; layering is order-based)
6. `h-[64px]` → height: 64px
7. `bg-background` → background: background (#0A1209)
8. `border-b` → border-b width: 1dp
9. `border-outline-variant` → border-color: outline-variant (#2E4A2C)
10. `flex`
11. `justify-between`
12. `items-center`
13. `px-4` → horizontal padding: 16dp
14. `w-full` → width: 100%

**[4] `<div>`**

1. `flex`
2. `items-center`
3. `gap-3` → gap: 12dp

**[5] `<span>` — "sports_soccer"**

1. `material-symbols-outlined`
2. `text-primary` → color: primary (#86E8AB)
3. `text-2xl` → font-size: 24sp

**[6] `<h1>` — "MATCHES"**

1. `font-headline`
2. `text-[22px]` → font-size: 22sp
3. `font-extrabold` → font-weight: 800 (ExtraBold)
4. `tracking-tight` → letter-spacing: -0.025em (× font-size for sp)
5. `text-primary` → color: primary (#86E8AB)
6. `uppercase`

**[7] `<div>`**

1. `flex`
2. `items-center`
3. `gap-4` → gap: 16dp

**[8] `<button>`**

1. `hover:bg-surface-variant/50` (motion: web-only — DROP — pointer/hover)
2. `p-2` → padding: 8dp
3. `rounded-full` → corner-radius: CircleShape
4. `transition-colors` (motion: transition hint — Entrance/Value family)
5. `active:scale-95` (motion: interaction — DROP — touch press feedback)

**[9] `<span>` — "search"**

1. `material-symbols-outlined`
2. `text-on-surface` → color: on-surface (#E2EEDF)

**[10] `<button>`**

1. `hover:bg-surface-variant/50` (motion: web-only — DROP — pointer/hover)
2. `p-2` → padding: 8dp
3. `rounded-full` → corner-radius: CircleShape
4. `transition-colors` (motion: transition hint — Entrance/Value family)
5. `active:scale-95` (motion: interaction — DROP — touch press feedback)

**[11] `<span>` — "star"**

1. `material-symbols-outlined`
2. `text-on-surface` → color: on-surface (#E2EEDF)

**[12] `<main>`**

1. `pt-16` → top padding: 64dp
2. `pb-24` → bottom padding: 96dp
3. `min-h-screen` → min-height: 100vh/vw

### <!-- SEGMENTED CONTROL -->

**[13] `<div>`**

1. `px-4` → horizontal padding: 16dp
2. `py-4` → vertical padding: 16dp

**[14] `<div>`**

1. `bg-surface-variant` → background: surface-variant (#1E3020)
2. `p-1` → padding: 4dp
3. `rounded-xl` → corner-radius: 24dp
4. `flex`

**[15] `<button>` — "Group Stage"**

1. `flex-1`
2. `py-2` → vertical padding: 8dp
3. `rounded-lg` → corner-radius: 8dp
4. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
5. `font-medium` → font-weight: 500 (Medium)
6. `text-sm` → font-size: 14sp
7. `transition-all` (motion: transition hint — Entrance/Value family)
8. `hover:text-on-surface` (motion: web-only — DROP — pointer/hover)

**[16] `<button>` — "Knockout"**

1. `flex-1`
2. `py-2` → vertical padding: 8dp
3. `rounded-lg` → corner-radius: 8dp
4. `bg-primary` → background: primary (#86E8AB)
5. `text-on-primary` → color: on-primary (#003919)
6. `font-bold` → font-weight: 700 (Bold)
7. `text-sm` → font-size: 14sp
8. `transition-all` (motion: transition hint — Entrance/Value family)
9. `shadow-lg` → shadow: ~8dp elevation

### <!-- HORIZONTAL BRACKET CONTAINER -->

- [17] `<div>` `overflow-x-auto hide-scrollbar`
**[18] `<div>`**

1. `flex`
2. `gap-12` → gap: 48dp
3. `px-6` → horizontal padding: 24dp
4. `py-4` → vertical padding: 16dp
5. `min-w-max`
6. `h-[720px]` → height: 720px

### <!-- COLUMN 1: ROUND OF 32 -->

**[19] `<div>`**

1. `flex`
2. `flex-col`
3. `w-48` → width: 192dp
4. `shrink-0`

**[20] `<h3>` — "Round of 32"**

1. `text-[10px]` → font-size: 10sp
2. `font-bold` → font-weight: 700 (Bold)
3. `uppercase`
4. `tracking-widest` → letter-spacing: 0.1em (× font-size for sp)
5. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
6. `text-center`
7. `mb-6` → bottom margin: 24dp

**[21] `<div>`**

1. `flex`
2. `flex-col`
3. `gap-4` → gap: 16dp
4. `flex-1`
5. `justify-between`
6. `py-2` → vertical padding: 8dp

### <!-- Real Match 1 -->

**[22] `<div>`**

1. `bg-surface` → background: surface (#141E12)
2. `border` → border-width: 1dp
3. `border-outline-variant/30` → border-color: outline-variant (#2E4A2C) @ 30%
4. `rounded-medium` → corner-radius: 12dp
5. `p-2` → padding: 8dp
6. `h-16` → height: 64dp
7. `flex`
8. `flex-col`
9. `justify-center`
10. `relative`

**[23] `<div>`**

1. `flex`
2. `justify-between`
3. `items-center`
4. `mb-1` → bottom margin: 4dp

**[24] `<div>`**

1. `flex`
2. `items-center`
3. `gap-2` → gap: 8dp

**[25] `<img>`**

1. `w-4` → width: 16dp
2. `h-4` → height: 16dp
3. `rounded-full` → corner-radius: CircleShape
4. `object-cover`

**[26] `<span>` — "MEX"**

1. `text-[11px]` → font-size: 11sp
2. `font-bold` → font-weight: 700 (Bold)

**[27] `<span>` — "2"**

1. `text-[11px]` → font-size: 11sp
2. `font-black` → font-weight: 900 (Black)
3. `text-primary` → color: primary (#86E8AB)

- [28] `<div>` `flex justify-between items-center`
**[29] `<div>`**

1. `flex`
2. `items-center`
3. `gap-2` → gap: 8dp

**[30] `<img>`**

1. `w-4` → width: 16dp
2. `h-4` → height: 16dp
3. `rounded-full` → corner-radius: CircleShape
4. `object-cover`

**[31] `<span>` — "NED"**

1. `text-[11px]` → font-size: 11sp
2. `font-bold` → font-weight: 700 (Bold)

**[32] `<span>` — "1"**

1. `text-[11px]` → font-size: 11sp
2. `font-black` → font-weight: 900 (Black)

**[33] `<div>`**

1. `bracket-connector`
2. `connector-right`
3. `absolute` (positioning: absolute — Compose: Box overlay or BottomBar slot)
4. `-right-12` → right: -48dp
5. `top-[32px]` → top: 32px
6. `w-12` → width: 48dp
7. `h-10` → height: 40dp

### <!-- Real Match 2 -->

**[34] `<div>`**

1. `bg-surface` → background: surface (#141E12)
2. `border` → border-width: 1dp
3. `border-outline-variant/30` → border-color: outline-variant (#2E4A2C) @ 30%
4. `rounded-medium` → corner-radius: 12dp
5. `p-2` → padding: 8dp
6. `h-16` → height: 64dp
7. `flex`
8. `flex-col`
9. `justify-center`
10. `relative`

**[35] `<div>`**

1. `flex`
2. `justify-between`
3. `items-center`
4. `mb-1` → bottom margin: 4dp

**[36] `<div>`**

1. `flex`
2. `items-center`
3. `gap-2` → gap: 8dp

**[37] `<img>`**

1. `w-4` → width: 16dp
2. `h-4` → height: 16dp
3. `rounded-full` → corner-radius: CircleShape
4. `object-cover`

**[38] `<span>` — "USA"**

1. `text-[11px]` → font-size: 11sp
2. `font-bold` → font-weight: 700 (Bold)

**[39] `<span>` — "1 (4)"**

1. `text-[11px]` → font-size: 11sp
2. `font-black` → font-weight: 900 (Black)
3. `text-primary` → color: primary (#86E8AB)

- [40] `<div>` `flex justify-between items-center`
**[41] `<div>`**

1. `flex`
2. `items-center`
3. `gap-2` → gap: 8dp

**[42] `<img>`**

1. `w-4` → width: 16dp
2. `h-4` → height: 16dp
3. `rounded-full` → corner-radius: CircleShape
4. `object-cover`

**[43] `<span>` — "ENG"**

1. `text-[11px]` → font-size: 11sp
2. `font-bold` → font-weight: 700 (Bold)

**[44] `<span>` — "1 (2)"**

1. `text-[11px]` → font-size: 11sp
2. `font-black` → font-weight: 900 (Black)

**[45] `<div>`**

1. `bracket-connector`
2. `connector-right`
3. `absolute` (positioning: absolute — Compose: Box overlay or BottomBar slot)
4. `-right-12` → right: -48dp
5. `bottom-[32px]` → bottom: 32px
6. `w-12` → width: 48dp
7. `h-10` → height: 40dp
8. `border-t-0` → border-t width: 0dp
9. `rounded-t-none` → corner-radius (t): 0dp

### <!-- Placeholder Match 3-8 -->

**[46] `<div>`**

1. `bg-surface` → background: surface (#141E12)
2. `border` → border-width: 1dp
3. `border-outline-variant/10` → border-color: outline-variant (#2E4A2C) @ 10%
4. `rounded-medium` → corner-radius: 12dp
5. `p-2` → padding: 8dp
6. `h-16` → height: 64dp
7. `flex`
8. `flex-col`
9. `justify-center`
10. `opacity-40` → opacity: 0.4
11. `relative`

**[47] `<div>`**

1. `flex`
2. `justify-between`
3. `items-center`
4. `mb-1` → bottom margin: 4dp

**[48] `<div>`**

1. `flex`
2. `items-center`
3. `gap-2` → gap: 8dp

**[49] `<div>`**

1. `w-4` → width: 16dp
2. `h-4` → height: 16dp
3. `rounded-full` → corner-radius: CircleShape
4. `bg-surface-variant` → background: surface-variant (#1E3020)

**[50] `<span>` — "TBD"**

1. `text-[10px]` → font-size: 10sp
2. `font-medium` → font-weight: 500 (Medium)

- [51] `<div>` `flex justify-between items-center`
**[52] `<div>`**

1. `flex`
2. `items-center`
3. `gap-2` → gap: 8dp

**[53] `<div>`**

1. `w-4` → width: 16dp
2. `h-4` → height: 16dp
3. `rounded-full` → corner-radius: CircleShape
4. `bg-surface-variant` → background: surface-variant (#1E3020)

**[54] `<span>` — "TBD"**

1. `text-[10px]` → font-size: 10sp
2. `font-medium` → font-weight: 500 (Medium)

**[55] `<div>`**

1. `bracket-connector`
2. `connector-right`
3. `absolute` (positioning: absolute — Compose: Box overlay or BottomBar slot)
4. `-right-12` → right: -48dp
5. `top-[32px]` → top: 32px
6. `w-12` → width: 48dp
7. `h-10` → height: 40dp

**[56] `<div>`**

1. `bg-surface` → background: surface (#141E12)
2. `border` → border-width: 1dp
3. `border-outline-variant/10` → border-color: outline-variant (#2E4A2C) @ 10%
4. `rounded-medium` → corner-radius: 12dp
5. `p-2` → padding: 8dp
6. `h-16` → height: 64dp
7. `flex`
8. `flex-col`
9. `justify-center`
10. `opacity-40` → opacity: 0.4
11. `relative`

**[57] `<div>`**

1. `flex`
2. `justify-between`
3. `items-center`
4. `mb-1` → bottom margin: 4dp

**[58] `<div>`**

1. `flex`
2. `items-center`
3. `gap-2` → gap: 8dp

**[59] `<div>`**

1. `w-4` → width: 16dp
2. `h-4` → height: 16dp
3. `rounded-full` → corner-radius: CircleShape
4. `bg-surface-variant` → background: surface-variant (#1E3020)

**[60] `<span>` — "TBD"**

1. `text-[10px]` → font-size: 10sp
2. `font-medium` → font-weight: 500 (Medium)

- [61] `<div>` `flex justify-between items-center`
**[62] `<div>`**

1. `flex`
2. `items-center`
3. `gap-2` → gap: 8dp

**[63] `<div>`**

1. `w-4` → width: 16dp
2. `h-4` → height: 16dp
3. `rounded-full` → corner-radius: CircleShape
4. `bg-surface-variant` → background: surface-variant (#1E3020)

**[64] `<span>` — "TBD"**

1. `text-[10px]` → font-size: 10sp
2. `font-medium` → font-weight: 500 (Medium)

**[65] `<div>`**

1. `bracket-connector`
2. `connector-right`
3. `absolute` (positioning: absolute — Compose: Box overlay or BottomBar slot)
4. `-right-12` → right: -48dp
5. `bottom-[32px]` → bottom: 32px
6. `w-12` → width: 48dp
7. `h-10` → height: 40dp
8. `border-t-0` → border-t width: 0dp
9. `rounded-t-none` → corner-radius (t): 0dp

**[66] `<div>`**

1. `bg-surface` → background: surface (#141E12)
2. `border` → border-width: 1dp
3. `border-outline-variant/10` → border-color: outline-variant (#2E4A2C) @ 10%
4. `rounded-medium` → corner-radius: 12dp
5. `p-2` → padding: 8dp
6. `h-16` → height: 64dp
7. `flex`
8. `flex-col`
9. `justify-center`
10. `opacity-40` → opacity: 0.4
11. `relative`

**[67] `<div>`**

1. `flex`
2. `justify-between`
3. `items-center`
4. `mb-1` → bottom margin: 4dp

**[68] `<div>`**

1. `flex`
2. `items-center`
3. `gap-2` → gap: 8dp

**[69] `<div>`**

1. `w-4` → width: 16dp
2. `h-4` → height: 16dp
3. `rounded-full` → corner-radius: CircleShape
4. `bg-surface-variant` → background: surface-variant (#1E3020)

**[70] `<span>` — "TBD"**

1. `text-[10px]` → font-size: 10sp
2. `font-medium` → font-weight: 500 (Medium)

- [71] `<div>` `flex justify-between items-center`
**[72] `<div>`**

1. `flex`
2. `items-center`
3. `gap-2` → gap: 8dp

**[73] `<div>`**

1. `w-4` → width: 16dp
2. `h-4` → height: 16dp
3. `rounded-full` → corner-radius: CircleShape
4. `bg-surface-variant` → background: surface-variant (#1E3020)

**[74] `<span>` — "TBD"**

1. `text-[10px]` → font-size: 10sp
2. `font-medium` → font-weight: 500 (Medium)

**[75] `<div>`**

1. `bracket-connector`
2. `connector-right`
3. `absolute` (positioning: absolute — Compose: Box overlay or BottomBar slot)
4. `-right-12` → right: -48dp
5. `top-[32px]` → top: 32px
6. `w-12` → width: 48dp
7. `h-10` → height: 40dp

**[76] `<div>`**

1. `bg-surface` → background: surface (#141E12)
2. `border` → border-width: 1dp
3. `border-outline-variant/10` → border-color: outline-variant (#2E4A2C) @ 10%
4. `rounded-medium` → corner-radius: 12dp
5. `p-2` → padding: 8dp
6. `h-16` → height: 64dp
7. `flex`
8. `flex-col`
9. `justify-center`
10. `opacity-40` → opacity: 0.4
11. `relative`

**[77] `<div>`**

1. `flex`
2. `justify-between`
3. `items-center`
4. `mb-1` → bottom margin: 4dp

**[78] `<div>`**

1. `flex`
2. `items-center`
3. `gap-2` → gap: 8dp

**[79] `<div>`**

1. `w-4` → width: 16dp
2. `h-4` → height: 16dp
3. `rounded-full` → corner-radius: CircleShape
4. `bg-surface-variant` → background: surface-variant (#1E3020)

**[80] `<span>` — "TBD"**

1. `text-[10px]` → font-size: 10sp
2. `font-medium` → font-weight: 500 (Medium)

- [81] `<div>` `flex justify-between items-center`
**[82] `<div>`**

1. `flex`
2. `items-center`
3. `gap-2` → gap: 8dp

**[83] `<div>`**

1. `w-4` → width: 16dp
2. `h-4` → height: 16dp
3. `rounded-full` → corner-radius: CircleShape
4. `bg-surface-variant` → background: surface-variant (#1E3020)

**[84] `<span>` — "TBD"**

1. `text-[10px]` → font-size: 10sp
2. `font-medium` → font-weight: 500 (Medium)

**[85] `<div>`**

1. `bracket-connector`
2. `connector-right`
3. `absolute` (positioning: absolute — Compose: Box overlay or BottomBar slot)
4. `-right-12` → right: -48dp
5. `bottom-[32px]` → bottom: 32px
6. `w-12` → width: 48dp
7. `h-10` → height: 40dp
8. `border-t-0` → border-t width: 0dp
9. `rounded-t-none` → corner-radius (t): 0dp

**[86] `<div>`**

1. `bg-surface` → background: surface (#141E12)
2. `border` → border-width: 1dp
3. `border-outline-variant/10` → border-color: outline-variant (#2E4A2C) @ 10%
4. `rounded-medium` → corner-radius: 12dp
5. `p-2` → padding: 8dp
6. `h-16` → height: 64dp
7. `flex`
8. `flex-col`
9. `justify-center`
10. `opacity-40` → opacity: 0.4
11. `relative`

**[87] `<div>`**

1. `flex`
2. `justify-between`
3. `items-center`
4. `mb-1` → bottom margin: 4dp

**[88] `<div>`**

1. `flex`
2. `items-center`
3. `gap-2` → gap: 8dp

**[89] `<div>`**

1. `w-4` → width: 16dp
2. `h-4` → height: 16dp
3. `rounded-full` → corner-radius: CircleShape
4. `bg-surface-variant` → background: surface-variant (#1E3020)

**[90] `<span>` — "TBD"**

1. `text-[10px]` → font-size: 10sp
2. `font-medium` → font-weight: 500 (Medium)

- [91] `<div>` `flex justify-between items-center`
**[92] `<div>`**

1. `flex`
2. `items-center`
3. `gap-2` → gap: 8dp

**[93] `<div>`**

1. `w-4` → width: 16dp
2. `h-4` → height: 16dp
3. `rounded-full` → corner-radius: CircleShape
4. `bg-surface-variant` → background: surface-variant (#1E3020)

**[94] `<span>` — "TBD"**

1. `text-[10px]` → font-size: 10sp
2. `font-medium` → font-weight: 500 (Medium)

**[95] `<div>`**

1. `bracket-connector`
2. `connector-right`
3. `absolute` (positioning: absolute — Compose: Box overlay or BottomBar slot)
4. `-right-12` → right: -48dp
5. `top-[32px]` → top: 32px
6. `w-12` → width: 48dp
7. `h-10` → height: 40dp

**[96] `<div>`**

1. `bg-surface` → background: surface (#141E12)
2. `border` → border-width: 1dp
3. `border-outline-variant/10` → border-color: outline-variant (#2E4A2C) @ 10%
4. `rounded-medium` → corner-radius: 12dp
5. `p-2` → padding: 8dp
6. `h-16` → height: 64dp
7. `flex`
8. `flex-col`
9. `justify-center`
10. `opacity-40` → opacity: 0.4
11. `relative`

**[97] `<div>`**

1. `flex`
2. `justify-between`
3. `items-center`
4. `mb-1` → bottom margin: 4dp

**[98] `<div>`**

1. `flex`
2. `items-center`
3. `gap-2` → gap: 8dp

**[99] `<div>`**

1. `w-4` → width: 16dp
2. `h-4` → height: 16dp
3. `rounded-full` → corner-radius: CircleShape
4. `bg-surface-variant` → background: surface-variant (#1E3020)

**[100] `<span>` — "TBD"**

1. `text-[10px]` → font-size: 10sp
2. `font-medium` → font-weight: 500 (Medium)

- [101] `<div>` `flex justify-between items-center`
**[102] `<div>`**

1. `flex`
2. `items-center`
3. `gap-2` → gap: 8dp

**[103] `<div>`**

1. `w-4` → width: 16dp
2. `h-4` → height: 16dp
3. `rounded-full` → corner-radius: CircleShape
4. `bg-surface-variant` → background: surface-variant (#1E3020)

**[104] `<span>` — "TBD"**

1. `text-[10px]` → font-size: 10sp
2. `font-medium` → font-weight: 500 (Medium)

**[105] `<div>`**

1. `bracket-connector`
2. `connector-right`
3. `absolute` (positioning: absolute — Compose: Box overlay or BottomBar slot)
4. `-right-12` → right: -48dp
5. `bottom-[32px]` → bottom: 32px
6. `w-12` → width: 48dp
7. `h-10` → height: 40dp
8. `border-t-0` → border-t width: 0dp
9. `rounded-t-none` → corner-radius (t): 0dp

### <!-- COLUMN 2: ROUND OF 16 -->

**[106] `<div>`**

1. `flex`
2. `flex-col`
3. `w-48` → width: 192dp
4. `shrink-0`

**[107] `<h3>` — "Round of 16"**

1. `text-[10px]` → font-size: 10sp
2. `font-bold` → font-weight: 700 (Bold)
3. `uppercase`
4. `tracking-widest` → letter-spacing: 0.1em (× font-size for sp)
5. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
6. `text-center`
7. `mb-6` → bottom margin: 24dp

**[108] `<div>`**

1. `flex`
2. `flex-col`
3. `gap-8` → gap: 32dp
4. `flex-1`
5. `justify-around`
6. `py-12` → vertical padding: 48dp

**[109] `<div>`**

1. `bg-surface-variant/30` → background: surface-variant (#1E3020) @ 30%
2. `border` → border-width: 1dp
3. `border-outline-variant/20` → border-color: outline-variant (#2E4A2C) @ 20%
4. `border-dashed`
5. `rounded-medium` → corner-radius: 12dp
6. `p-4` → padding: 16dp
7. `h-24` → height: 96dp
8. `flex`
9. `flex-col`
10. `items-center`
11. `justify-center`
12. `gap-1` → gap: 4dp
13. `opacity-60` → opacity: 0.6
14. `relative`

**[110] `<span>` — "lock"**

1. `material-symbols-outlined`
2. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
3. `text-lg` → font-size: 18sp

**[111] `<span>` — "Decided after"**

1. `text-[8px]` → font-size: 8sp
2. `font-bold` → font-weight: 700 (Bold)
3. `uppercase`
4. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
5. `text-center`
6. `leading-tight` → line-height: 1.25× font-size

- [112] `<br>` — "group stage"
**[113] `<div>`**

1. `bracket-connector`
2. `connector-right`
3. `absolute` (positioning: absolute — Compose: Box overlay or BottomBar slot)
4. `-right-12` → right: -48dp
5. `top-[48px]` → top: 48px
6. `w-12` → width: 48dp
7. `h-20` → height: 80dp

**[114] `<div>`**

1. `bg-surface-variant/30` → background: surface-variant (#1E3020) @ 30%
2. `border` → border-width: 1dp
3. `border-outline-variant/20` → border-color: outline-variant (#2E4A2C) @ 20%
4. `border-dashed`
5. `rounded-medium` → corner-radius: 12dp
6. `p-4` → padding: 16dp
7. `h-24` → height: 96dp
8. `flex`
9. `flex-col`
10. `items-center`
11. `justify-center`
12. `gap-1` → gap: 4dp
13. `opacity-60` → opacity: 0.6
14. `relative`

**[115] `<span>` — "lock"**

1. `material-symbols-outlined`
2. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
3. `text-lg` → font-size: 18sp

**[116] `<span>` — "Decided after"**

1. `text-[8px]` → font-size: 8sp
2. `font-bold` → font-weight: 700 (Bold)
3. `uppercase`
4. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
5. `text-center`
6. `leading-tight` → line-height: 1.25× font-size

- [117] `<br>` — "group stage"
**[118] `<div>`**

1. `bracket-connector`
2. `connector-right`
3. `absolute` (positioning: absolute — Compose: Box overlay or BottomBar slot)
4. `-right-12` → right: -48dp
5. `bottom-[48px]` → bottom: 48px
6. `w-12` → width: 48dp
7. `h-20` → height: 80dp
8. `border-t-0` → border-t width: 0dp
9. `rounded-t-none` → corner-radius (t): 0dp

**[119] `<div>`**

1. `bg-surface-variant/30` → background: surface-variant (#1E3020) @ 30%
2. `border` → border-width: 1dp
3. `border-outline-variant/20` → border-color: outline-variant (#2E4A2C) @ 20%
4. `border-dashed`
5. `rounded-medium` → corner-radius: 12dp
6. `p-4` → padding: 16dp
7. `h-24` → height: 96dp
8. `flex`
9. `flex-col`
10. `items-center`
11. `justify-center`
12. `gap-1` → gap: 4dp
13. `opacity-60` → opacity: 0.6
14. `relative`

**[120] `<span>` — "lock"**

1. `material-symbols-outlined`
2. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
3. `text-lg` → font-size: 18sp

**[121] `<span>` — "Decided after"**

1. `text-[8px]` → font-size: 8sp
2. `font-bold` → font-weight: 700 (Bold)
3. `uppercase`
4. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
5. `text-center`
6. `leading-tight` → line-height: 1.25× font-size

- [122] `<br>` — "group stage"
**[123] `<div>`**

1. `bracket-connector`
2. `connector-right`
3. `absolute` (positioning: absolute — Compose: Box overlay or BottomBar slot)
4. `-right-12` → right: -48dp
5. `top-[48px]` → top: 48px
6. `w-12` → width: 48dp
7. `h-20` → height: 80dp

**[124] `<div>`**

1. `bg-surface-variant/30` → background: surface-variant (#1E3020) @ 30%
2. `border` → border-width: 1dp
3. `border-outline-variant/20` → border-color: outline-variant (#2E4A2C) @ 20%
4. `border-dashed`
5. `rounded-medium` → corner-radius: 12dp
6. `p-4` → padding: 16dp
7. `h-24` → height: 96dp
8. `flex`
9. `flex-col`
10. `items-center`
11. `justify-center`
12. `gap-1` → gap: 4dp
13. `opacity-60` → opacity: 0.6
14. `relative`

**[125] `<span>` — "lock"**

1. `material-symbols-outlined`
2. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
3. `text-lg` → font-size: 18sp

**[126] `<span>` — "Decided after"**

1. `text-[8px]` → font-size: 8sp
2. `font-bold` → font-weight: 700 (Bold)
3. `uppercase`
4. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
5. `text-center`
6. `leading-tight` → line-height: 1.25× font-size

- [127] `<br>` — "group stage"
**[128] `<div>`**

1. `bracket-connector`
2. `connector-right`
3. `absolute` (positioning: absolute — Compose: Box overlay or BottomBar slot)
4. `-right-12` → right: -48dp
5. `bottom-[48px]` → bottom: 48px
6. `w-12` → width: 48dp
7. `h-20` → height: 80dp
8. `border-t-0` → border-t width: 0dp
9. `rounded-t-none` → corner-radius (t): 0dp

### <!-- COLUMN 3: QUARTER-FINALS -->

**[129] `<div>`**

1. `flex`
2. `flex-col`
3. `w-48` → width: 192dp
4. `shrink-0`

**[130] `<h3>` — "Quarter-Finals"**

1. `text-[10px]` → font-size: 10sp
2. `font-bold` → font-weight: 700 (Bold)
3. `uppercase`
4. `tracking-widest` → letter-spacing: 0.1em (× font-size for sp)
5. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
6. `text-center`
7. `mb-6` → bottom margin: 24dp

**[131] `<div>`**

1. `flex`
2. `flex-col`
3. `gap-12` → gap: 48dp
4. `flex-1`
5. `justify-around`
6. `py-24` → vertical padding: 96dp

**[132] `<div>`**

1. `bg-surface-variant/20` → background: surface-variant (#1E3020) @ 20%
2. `border` → border-width: 1dp
3. `border-outline-variant/20` → border-color: outline-variant (#2E4A2C) @ 20%
4. `border-dashed`
5. `rounded-medium` → corner-radius: 12dp
6. `p-4` → padding: 16dp
7. `h-28` → height: 112dp
8. `flex`
9. `flex-col`
10. `items-center`
11. `justify-center`
12. `gap-1` → gap: 4dp
13. `opacity-40` → opacity: 0.4
14. `relative`

**[133] `<span>` — "lock"**

1. `material-symbols-outlined`
2. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
3. `text-lg` → font-size: 18sp

**[134] `<span>` — "Decided after"**

1. `text-[8px]` → font-size: 8sp
2. `font-bold` → font-weight: 700 (Bold)
3. `uppercase`
4. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
5. `text-center`
6. `leading-tight` → line-height: 1.25× font-size

- [135] `<br>` — "group stage"
**[136] `<div>`**

1. `bracket-connector`
2. `connector-right`
3. `absolute` (positioning: absolute — Compose: Box overlay or BottomBar slot)
4. `-right-12` → right: -48dp
5. `top-[56px]` → top: 56px
6. `w-12` → width: 48dp
7. `h-40` → height: 160dp

**[137] `<div>`**

1. `bg-surface-variant/20` → background: surface-variant (#1E3020) @ 20%
2. `border` → border-width: 1dp
3. `border-outline-variant/20` → border-color: outline-variant (#2E4A2C) @ 20%
4. `border-dashed`
5. `rounded-medium` → corner-radius: 12dp
6. `p-4` → padding: 16dp
7. `h-28` → height: 112dp
8. `flex`
9. `flex-col`
10. `items-center`
11. `justify-center`
12. `gap-1` → gap: 4dp
13. `opacity-40` → opacity: 0.4
14. `relative`

**[138] `<span>` — "lock"**

1. `material-symbols-outlined`
2. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
3. `text-lg` → font-size: 18sp

**[139] `<span>` — "Decided after"**

1. `text-[8px]` → font-size: 8sp
2. `font-bold` → font-weight: 700 (Bold)
3. `uppercase`
4. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
5. `text-center`
6. `leading-tight` → line-height: 1.25× font-size

- [140] `<br>` — "group stage"
**[141] `<div>`**

1. `bracket-connector`
2. `connector-right`
3. `absolute` (positioning: absolute — Compose: Box overlay or BottomBar slot)
4. `-right-12` → right: -48dp
5. `bottom-[56px]` → bottom: 56px
6. `w-12` → width: 48dp
7. `h-40` → height: 160dp
8. `border-t-0` → border-t width: 0dp
9. `rounded-t-none` → corner-radius (t): 0dp

### <!-- COLUMN 4: SEMI-FINALS -->

**[142] `<div>`**

1. `flex`
2. `flex-col`
3. `w-48` → width: 192dp
4. `shrink-0`

**[143] `<h3>` — "Semi-Finals"**

1. `text-[10px]` → font-size: 10sp
2. `font-bold` → font-weight: 700 (Bold)
3. `uppercase`
4. `tracking-widest` → letter-spacing: 0.1em (× font-size for sp)
5. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
6. `text-center`
7. `mb-6` → bottom margin: 24dp

**[144] `<div>`**

1. `flex`
2. `flex-col`
3. `flex-1`
4. `justify-center`
5. `py-32` → vertical padding: 128dp

**[145] `<div>`**

1. `bg-surface-variant/10` → background: surface-variant (#1E3020) @ 10%
2. `border` → border-width: 1dp
3. `border-outline-variant/20` → border-color: outline-variant (#2E4A2C) @ 20%
4. `border-dashed`
5. `rounded-medium` → corner-radius: 12dp
6. `p-4` → padding: 16dp
7. `h-32` → height: 128dp
8. `flex`
9. `flex-col`
10. `items-center`
11. `justify-center`
12. `gap-1` → gap: 4dp
13. `opacity-30` → opacity: 0.3
14. `relative`

**[146] `<span>` — "lock"**

1. `material-symbols-outlined`
2. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
3. `text-lg` → font-size: 18sp

**[147] `<span>` — "Decided after"**

1. `text-[8px]` → font-size: 8sp
2. `font-bold` → font-weight: 700 (Bold)
3. `uppercase`
4. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
5. `text-center`
6. `leading-tight` → line-height: 1.25× font-size

- [148] `<br>` — "group stage"
**[149] `<div>`**

1. `bracket-connector`
2. `connector-left`
3. `absolute` (positioning: absolute — Compose: Box overlay or BottomBar slot)
4. `-right-12` → right: -48dp
5. `top-[64px]` → top: 64px
6. `w-12` → width: 48dp

### <!-- COLUMN 5: FINAL -->

**[150] `<div>`**

1. `flex`
2. `flex-col`
3. `w-56` → width: 224dp
4. `shrink-0`

**[151] `<h3>` — "Final"**

1. `text-[10px]` → font-size: 10sp
2. `font-bold` → font-weight: 700 (Bold)
3. `uppercase`
4. `tracking-widest` → letter-spacing: 0.1em (× font-size for sp)
5. `text-primary` → color: primary (#86E8AB)
6. `text-center`
7. `mb-6` → bottom margin: 24dp

- [152] `<div>` `flex flex-col flex-1 justify-center items-center`
**[153] `<div>`**

1. `bg-primary-container/20` → background: primary-container (#005227) @ 20%
2. `border-2` → border-width: 2dp
3. `border-secondary/50` → border-color: secondary (#FFD700) @ 50%
4. `rounded-xl` → corner-radius: 24dp
5. `p-8` → padding: 32dp
6. `w-full` → width: 100%
7. `flex`
8. `flex-col`
9. `items-center`
10. `justify-center`
11. `gap-4` → gap: 16dp
12. `shadow-xl` → shadow: ~16dp elevation
13. `shadow-primary/5` → shadow-color: primary (#86E8AB) @ 5%
14. `relative`

**[154] `<span>` — "emoji_events"**

1. `material-symbols-outlined`
2. `text-secondary` → color: secondary (#FFD700)
3. `text-5xl` → font-size: 48sp
4. `drop-shadow-md`

- [155] `<div>` `text-center`
**[156] `<span>` — "July 19, 2026"**

1. `text-[10px]` → font-size: 10sp
2. `font-black` → font-weight: 900 (Black)
3. `uppercase`
4. `tracking-widest` → letter-spacing: 0.1em (× font-size for sp)
5. `text-primary` → color: primary (#86E8AB)
6. `block`
7. `mb-1` → bottom margin: 4dp

**[157] `<span>` — "MetLife Stadium"**

1. `text-xs` → font-size: 12sp
2. `font-bold` → font-weight: 700 (Bold)
3. `text-on-surface` → color: on-surface (#E2EEDF)

**[158] `<span>` — "NEW JERSEY, USA"**

1. `text-[8px]` → font-size: 8sp
2. `font-medium` → font-weight: 500 (Medium)
3. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
4. `block`
5. `mt-2` → top margin: 8dp
6. `opacity-60` → opacity: 0.6

### <!-- BOTTOM NAVIGATION BAR -->

**[159] `<nav>`**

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

### <!-- Today Tab -->

**[160] `<a>`**

1. `flex`
2. `flex-col`
3. `items-center`
4. `justify-center`
5. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
6. `hover:text-primary` (motion: web-only — DROP — pointer/hover)
7. `transition-all` (motion: transition hint — Entrance/Value family)
8. `active:scale-90` (motion: interaction — DROP — touch press feedback)

- [161] `<span>` `material-symbols-outlined` — "calendar_today"
**[162] `<span>` — "Today"**

1. `font-label`
2. `text-[10px]` → font-size: 10sp
3. `uppercase`
4. `tracking-widest` → letter-spacing: 0.1em (× font-size for sp)
5. `mt-1` → top margin: 4dp

### <!-- Matches Tab (ACTIVE) -->

**[163] `<a>`**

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

**[164] `<span>` — "sports_score"**

1. `material-symbols-outlined`
- _inline style_: `font-variation-settings: 'FILL' 1;`

**[165] `<span>` — "Matches"**

1. `font-label`
2. `text-[10px]` → font-size: 10sp
3. `uppercase`
4. `tracking-widest` → letter-spacing: 0.1em (× font-size for sp)
5. `mt-1` → top margin: 4dp

### <!-- Groups Tab -->

**[166] `<a>`**

1. `flex`
2. `flex-col`
3. `items-center`
4. `justify-center`
5. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
6. `hover:text-primary` (motion: web-only — DROP — pointer/hover)
7. `transition-all` (motion: transition hint — Entrance/Value family)
8. `active:scale-90` (motion: interaction — DROP — touch press feedback)

- [167] `<span>` `material-symbols-outlined` — "grid_view"
**[168] `<span>` — "Groups"**

1. `font-label`
2. `text-[10px]` → font-size: 10sp
3. `uppercase`
4. `tracking-widest` → letter-spacing: 0.1em (× font-size for sp)
5. `mt-1` → top margin: 4dp

### <!-- Teams Tab -->

**[169] `<a>`**

1. `flex`
2. `flex-col`
3. `items-center`
4. `justify-center`
5. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
6. `hover:text-primary` (motion: web-only — DROP — pointer/hover)
7. `transition-all` (motion: transition hint — Entrance/Value family)
8. `active:scale-90` (motion: interaction — DROP — touch press feedback)

- [170] `<span>` `material-symbols-outlined` — "groups"
**[171] `<span>` — "Teams"**

1. `font-label`
2. `text-[10px]` → font-size: 10sp
3. `uppercase`
4. `tracking-widest` → letter-spacing: 0.1em (× font-size for sp)
5. `mt-1` → top margin: 4dp

---
**Total elements**: 171 | **Visual**: 149 | **Layout-only**: 22 | **Total classes**: 846 | **Auto-converted**: 489 (57%)

