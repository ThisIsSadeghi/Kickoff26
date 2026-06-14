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
        @keyframes pulse-red {
            0%, 100% { opacity: 1; }
            50% { opacity: 0.5; }
        }
        .animate-pulse-red {
            animation: pulse-red 2s cubic-bezier(0.4, 0, 0.6, 1) infinite;
        }
body {
      min-height: max(884px, 100dvh);
    }
```

## Motion Inventory

Captured animation vocabulary. Bucket each token via the Web-Motion Policy in `.claude/skills/_shared/motion.md`: **KEEP** the 4 non-interaction families (Ambient bg, Loading/Attention loop, Entrance, Value-driven) + honor reduced-motion; **DROP** all touch press (`active:*`, ripple) and pointer/hover (`hover:*`, `group-hover:*`) feedback. Per-element `animate-*` / `transition-*` / `active:` / `hover:` tags are annotated inline in the Elements section below.

### @keyframes (<style> blocks)

- pulse-red

### Keyframe magnitudes

Animated value ranges (the delta each animation moves through). Pin these in the blueprint's `## Motion` **Magnitude** column — they are the only source for scale/translate/opacity/offset amounts (duration/easing come from the shorthand above; the implementer must not invent magnitudes).

- **pulse-red**: opacity 1→0.5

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
4. `bg-primary` → background: primary (#86E8AB)
5. `text-on-primary` → color: on-primary (#003919)
6. `font-bold` → font-weight: 700 (Bold)
7. `text-sm` → font-size: 14sp
8. `transition-all` (motion: transition hint — Entrance/Value family)
9. `shadow-lg` → shadow: ~8dp elevation

**[16] `<button>` — "Knockout"**

1. `flex-1`
2. `py-2` → vertical padding: 8dp
3. `rounded-lg` → corner-radius: 8dp
4. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
5. `font-medium` → font-weight: 500 (Medium)
6. `text-sm` → font-size: 14sp
7. `transition-all` (motion: transition hint — Entrance/Value family)
8. `hover:text-on-surface` (motion: web-only — DROP — pointer/hover)

### <!-- STICKY FILTER ROW -->

**[17] `<div>`**

1. `sticky` (positioning: sticky — Compose: Box overlay or BottomBar slot)
2. `top-[64px]` → top: 64px
3. `z-40` (z-index — Compose has no z-index; layering is order-based)
4. `bg-background/95` → background: background (#0A1209) @ 95%
5. `backdrop-blur-md`
6. `pb-2` → bottom padding: 8dp

### <!-- Matchday Chips -->

**[18] `<div>`**

1. `flex`
2. `overflow-x-auto`
3. `hide-scrollbar`
4. `gap-2` → gap: 8dp
5. `px-4` → horizontal padding: 16dp
6. `py-2` → vertical padding: 8dp

**[19] `<button>` — "Matchday 1"**

1. `whitespace-nowrap`
2. `px-4` → horizontal padding: 16dp
3. `py-2` → vertical padding: 8dp
4. `rounded-full` → corner-radius: CircleShape
5. `bg-primary-container` → background: primary-container (#005227)
6. `text-on-primary-container` → color: on-primary-container (#C8FFD7)
7. `border` → border-width: 1dp
8. `border-primary/20` → border-color: primary (#86E8AB) @ 20%
9. `text-xs` → font-size: 12sp
10. `font-bold` → font-weight: 700 (Bold)
11. `uppercase`
12. `tracking-wider` → letter-spacing: 0.05em (× font-size for sp)

**[20] `<button>` — "Matchday 2"**

1. `whitespace-nowrap`
2. `px-4` → horizontal padding: 16dp
3. `py-2` → vertical padding: 8dp
4. `rounded-full` → corner-radius: CircleShape
5. `bg-surface-variant` → background: surface-variant (#1E3020)
6. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
7. `border` → border-width: 1dp
8. `border-outline-variant` → border-color: outline-variant (#2E4A2C)
9. `text-xs` → font-size: 12sp
10. `font-bold` → font-weight: 700 (Bold)
11. `uppercase`
12. `tracking-wider` → letter-spacing: 0.05em (× font-size for sp)

**[21] `<button>` — "Matchday 3"**

1. `whitespace-nowrap`
2. `px-4` → horizontal padding: 16dp
3. `py-2` → vertical padding: 8dp
4. `rounded-full` → corner-radius: CircleShape
5. `bg-surface-variant` → background: surface-variant (#1E3020)
6. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
7. `border` → border-width: 1dp
8. `border-outline-variant` → border-color: outline-variant (#2E4A2C)
9. `text-xs` → font-size: 12sp
10. `font-bold` → font-weight: 700 (Bold)
11. `uppercase`
12. `tracking-wider` → letter-spacing: 0.05em (× font-size for sp)

**[22] `<button>` — "Matchday 4"**

1. `whitespace-nowrap`
2. `px-4` → horizontal padding: 16dp
3. `py-2` → vertical padding: 8dp
4. `rounded-full` → corner-radius: CircleShape
5. `bg-surface-variant` → background: surface-variant (#1E3020)
6. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
7. `border` → border-width: 1dp
8. `border-outline-variant` → border-color: outline-variant (#2E4A2C)
9. `text-xs` → font-size: 12sp
10. `font-bold` → font-weight: 700 (Bold)
11. `uppercase`
12. `tracking-wider` → letter-spacing: 0.05em (× font-size for sp)

### <!-- Group Chips -->

**[23] `<div>`**

1. `flex`
2. `overflow-x-auto`
3. `hide-scrollbar`
4. `gap-2` → gap: 8dp
5. `px-4` → horizontal padding: 16dp
6. `py-1` → vertical padding: 4dp

**[24] `<button>` — "A"**

1. `min-w-[40px]` → min-width: 40px
2. `h-10` → height: 40dp
3. `flex`
4. `items-center`
5. `justify-center`
6. `rounded-xl` → corner-radius: 24dp
7. `bg-primary` → background: primary (#86E8AB)
8. `text-on-primary` → color: on-primary (#003919)
9. `font-bold` → font-weight: 700 (Bold)
10. `shadow-md` → shadow: ~4dp elevation
11. `shadow-primary/20` → shadow-color: primary (#86E8AB) @ 20%

**[25] `<button>` — "B"**

1. `min-w-[40px]` → min-width: 40px
2. `h-10` → height: 40dp
3. `flex`
4. `items-center`
5. `justify-center`
6. `rounded-xl` → corner-radius: 24dp
7. `bg-surface` → background: surface (#141E12)
8. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
9. `border` → border-width: 1dp
10. `border-outline-variant` → border-color: outline-variant (#2E4A2C)
11. `font-bold` → font-weight: 700 (Bold)

**[26] `<button>` — "C"**

1. `min-w-[40px]` → min-width: 40px
2. `h-10` → height: 40dp
3. `flex`
4. `items-center`
5. `justify-center`
6. `rounded-xl` → corner-radius: 24dp
7. `bg-surface` → background: surface (#141E12)
8. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
9. `border` → border-width: 1dp
10. `border-outline-variant` → border-color: outline-variant (#2E4A2C)
11. `font-bold` → font-weight: 700 (Bold)

**[27] `<button>` — "D"**

1. `min-w-[40px]` → min-width: 40px
2. `h-10` → height: 40dp
3. `flex`
4. `items-center`
5. `justify-center`
6. `rounded-xl` → corner-radius: 24dp
7. `bg-surface` → background: surface (#141E12)
8. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
9. `border` → border-width: 1dp
10. `border-outline-variant` → border-color: outline-variant (#2E4A2C)
11. `font-bold` → font-weight: 700 (Bold)

**[28] `<button>` — "E"**

1. `min-w-[40px]` → min-width: 40px
2. `h-10` → height: 40dp
3. `flex`
4. `items-center`
5. `justify-center`
6. `rounded-xl` → corner-radius: 24dp
7. `bg-surface` → background: surface (#141E12)
8. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
9. `border` → border-width: 1dp
10. `border-outline-variant` → border-color: outline-variant (#2E4A2C)
11. `font-bold` → font-weight: 700 (Bold)

**[29] `<button>` — "F"**

1. `min-w-[40px]` → min-width: 40px
2. `h-10` → height: 40dp
3. `flex`
4. `items-center`
5. `justify-center`
6. `rounded-xl` → corner-radius: 24dp
7. `bg-surface` → background: surface (#141E12)
8. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
9. `border` → border-width: 1dp
10. `border-outline-variant` → border-color: outline-variant (#2E4A2C)
11. `font-bold` → font-weight: 700 (Bold)

### <!-- FIXTURES LIST -->

**[30] `<div>`**

1. `px-4` → horizontal padding: 16dp
2. `space-y-8` → children spaced 32dp vertically
3. `mt-4` → top margin: 16dp

### <!-- SECTION: FRIDAY JUNE 12 -->

**[32] `<header>`**

1. `flex`
2. `items-center`
3. `gap-3` → gap: 12dp
4. `mb-4` → bottom margin: 16dp

**[33] `<div>`**

1. `h-px` → height: 1dp
2. `flex-1`
3. `bg-outline-variant` → background: outline-variant (#2E4A2C)

**[34] `<h2>` — "Friday, June 12"**

1. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
2. `text-[10px]` → font-size: 10sp
3. `font-bold` → font-weight: 700 (Bold)
4. `tracking-[0.2em]` → letter-spacing: 0.2em
5. `uppercase`

**[35] `<div>`**

1. `h-px` → height: 1dp
2. `flex-1`
3. `bg-outline-variant` → background: outline-variant (#2E4A2C)

**[36] `<div>`**

1. `space-y-4` → children spaced 16dp vertically

### <!-- MATCH CARD: LIVE -->

**[37] `<div>`**

1. `bg-surface` → background: surface (#141E12)
2. `rounded-large` → corner-radius: 20dp
3. `p-4` → padding: 16dp
4. `shadow-sm` → shadow: ~1dp elevation
5. `relative`
6. `overflow-hidden`
7. `group`
8. `border` → border-width: 1dp
9. `border-outline-variant/30` → border-color: outline-variant (#2E4A2C) @ 30%
10. `active:scale-[0.98]` (motion: interaction — DROP — touch press feedback)
11. `transition-transform` (motion: transition hint — Entrance/Value family)

**[38] `<div>`**

1. `flex`
2. `justify-between`
3. `items-start`
4. `mb-4` → bottom margin: 16dp

**[39] `<span>` — "Group A"**

1. `bg-primary-container/30` → background: primary-container (#005227) @ 30%
2. `text-primary` → color: primary (#86E8AB)
3. `px-2` → horizontal padding: 8dp
4. `py-0.5` → vertical padding: 2dp
5. `rounded-small` → corner-radius: 6dp
6. `text-[10px]` → font-size: 10sp
7. `font-bold` → font-weight: 700 (Bold)
8. `tracking-wider` → letter-spacing: 0.05em (× font-size for sp)
9. `uppercase`
10. `border` → border-width: 1dp
11. `border-primary/20` → border-color: primary (#86E8AB) @ 20%

**[40] `<button>`**

1. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
2. `hover:text-secondary` (motion: web-only — DROP — pointer/hover)
3. `transition-colors` (motion: transition hint — Entrance/Value family)

**[41] `<span>` — "star"**

1. `material-symbols-outlined`
2. `text-[20px]` → font-size: 20sp

**[42] `<div>`**

1. `flex`
2. `items-center`
3. `justify-between`
4. `gap-2` → gap: 8dp

### <!-- Team Home -->

- [43] `<div>` `flex flex-col items-center flex-1 text-center`
**[44] `<div>`**

1. `w-14` → width: 56dp
2. `h-14` → height: 56dp
3. `rounded-full` → corner-radius: CircleShape
4. `overflow-hidden`
5. `mb-2` → bottom margin: 8dp
6. `bg-surface-variant` → background: surface-variant (#1E3020)
7. `ring-2`
8. `ring-outline-variant` → ring-color: outline-variant (#2E4A2C)
9. `p-0.5` → padding: 2dp

**[45] `<img>`**

1. `w-full` → width: 100%
2. `h-full` → height: 100%
3. `object-cover`
4. `rounded-full` → corner-radius: CircleShape

**[46] `<span>` — "MEX"**

1. `text-lg` → font-size: 18sp
2. `font-bold` → font-weight: 700 (Bold)

**[47] `<span>` — "Mexico"**

1. `text-[10px]` → font-size: 10sp
2. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
3. `uppercase`
4. `font-medium` → font-weight: 500 (Medium)

### <!-- Score/Status Center -->

**[48] `<div>`**

1. `flex`
2. `flex-col`
3. `items-center`
4. `justify-center`
5. `gap-1` → gap: 4dp

**[49] `<div>`**

1. `text-3xl` → font-size: 30sp
2. `font-black` → font-weight: 900 (Black)
3. `font-headline`
4. `flex`
5. `items-center`
6. `gap-3` → gap: 12dp

- [50] `<span>` — "2"
**[51] `<span>` — "-"**

1. `text-primary/30` → color: primary (#86E8AB) @ 30%

- [52] `<span>` — "1"
**[53] `<div>`**

1. `flex`
2. `items-center`
3. `gap-1.5` → gap: 6dp
4. `px-3` → horizontal padding: 12dp
5. `py-1` → vertical padding: 4dp
6. `bg-error-container/20` → background: error-container (#93000A) @ 20%
7. `rounded-full` → corner-radius: CircleShape
8. `border` → border-width: 1dp
9. `border-error/20` → border-color: error (#FFB4AB) @ 20%
10. `animate-pulse-red` (motion: looping 'pulse-red' — looping (family: infer from keyframes))

**[54] `<div>`**

1. `w-1.5` → width: 6dp
2. `h-1.5` → height: 6dp
3. `bg-error` → background: error (#FFB4AB)
4. `rounded-full` → corner-radius: CircleShape

**[55] `<span>` — "Live 67'"**

1. `text-error` → color: error (#FFB4AB)
2. `text-[10px]` → font-size: 10sp
3. `font-black` → font-weight: 900 (Black)
4. `uppercase`
5. `tracking-widest` → letter-spacing: 0.1em (× font-size for sp)

### <!-- Team Away -->

- [56] `<div>` `flex flex-col items-center flex-1 text-center`
**[57] `<div>`**

1. `w-14` → width: 56dp
2. `h-14` → height: 56dp
3. `rounded-full` → corner-radius: CircleShape
4. `overflow-hidden`
5. `mb-2` → bottom margin: 8dp
6. `bg-surface-variant` → background: surface-variant (#1E3020)
7. `ring-2`
8. `ring-outline-variant` → ring-color: outline-variant (#2E4A2C)
9. `p-0.5` → padding: 2dp

**[58] `<img>`**

1. `w-full` → width: 100%
2. `h-full` → height: 100%
3. `object-cover`
4. `rounded-full` → corner-radius: CircleShape

**[59] `<span>` — "NED"**

1. `text-lg` → font-size: 18sp
2. `font-bold` → font-weight: 700 (Bold)

**[60] `<span>` — "Netherlands"**

1. `text-[10px]` → font-size: 10sp
2. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
3. `uppercase`
4. `font-medium` → font-weight: 500 (Medium)

**[61] `<div>`**

1. `mt-6` → top margin: 24dp
2. `flex`
3. `items-center`
4. `justify-center`
5. `gap-1.5` → gap: 6dp
6. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)

**[62] `<span>` — "location_on"**

1. `material-symbols-outlined`
2. `text-sm` → font-size: 14sp

**[63] `<span>` — "Estadio Azteca, Mexico City"**

1. `text-[10px]` → font-size: 10sp
2. `font-bold` → font-weight: 700 (Bold)
3. `uppercase`
4. `tracking-tight` → letter-spacing: -0.025em (× font-size for sp)

### <!-- MATCH CARD: FINAL -->

**[64] `<div>`**

1. `bg-surface` → background: surface (#141E12)
2. `rounded-large` → corner-radius: 20dp
3. `p-4` → padding: 16dp
4. `shadow-sm` → shadow: ~1dp elevation
5. `relative`
6. `overflow-hidden`
7. `group`
8. `border` → border-width: 1dp
9. `border-outline-variant/30` → border-color: outline-variant (#2E4A2C) @ 30%
10. `active:scale-[0.98]` (motion: interaction — DROP — touch press feedback)
11. `transition-transform` (motion: transition hint — Entrance/Value family)
12. `opacity-90` → opacity: 0.9

**[65] `<div>`**

1. `flex`
2. `justify-between`
3. `items-start`
4. `mb-4` → bottom margin: 16dp

**[66] `<span>` — "Group B"**

1. `bg-surface-variant` → background: surface-variant (#1E3020)
2. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
3. `px-2` → horizontal padding: 8dp
4. `py-0.5` → vertical padding: 2dp
5. `rounded-small` → corner-radius: 6dp
6. `text-[10px]` → font-size: 10sp
7. `font-bold` → font-weight: 700 (Bold)
8. `tracking-wider` → letter-spacing: 0.05em (× font-size for sp)
9. `uppercase`
10. `border` → border-width: 1dp
11. `border-outline-variant` → border-color: outline-variant (#2E4A2C)

**[67] `<button>`**

1. `text-secondary` → color: secondary (#FFD700)

**[68] `<span>` — "star"**

1. `material-symbols-outlined`
2. `text-[20px]` → font-size: 20sp
- _inline style_: `font-variation-settings: 'FILL' 1;`

**[69] `<div>`**

1. `flex`
2. `items-center`
3. `justify-between`
4. `gap-2` → gap: 8dp

- [70] `<div>` `flex flex-col items-center flex-1 text-center`
**[71] `<div>`**

1. `w-14` → width: 56dp
2. `h-14` → height: 56dp
3. `rounded-full` → corner-radius: CircleShape
4. `overflow-hidden`
5. `mb-2` → bottom margin: 8dp
6. `bg-surface-variant` → background: surface-variant (#1E3020)
7. `ring-2`
8. `ring-outline-variant` → ring-color: outline-variant (#2E4A2C)
9. `p-0.5` → padding: 2dp

**[72] `<img>`**

1. `w-full` → width: 100%
2. `h-full` → height: 100%
3. `object-cover`
4. `rounded-full` → corner-radius: CircleShape

**[73] `<span>` — "USA"**

1. `text-lg` → font-size: 18sp
2. `font-bold` → font-weight: 700 (Bold)

**[74] `<span>` — "United States"**

1. `text-[10px]` → font-size: 10sp
2. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
3. `uppercase`
4. `font-medium` → font-weight: 500 (Medium)

**[75] `<div>`**

1. `flex`
2. `flex-col`
3. `items-center`
4. `justify-center`
5. `gap-1` → gap: 4dp

**[76] `<div>`**

1. `text-3xl` → font-size: 30sp
2. `font-black` → font-weight: 900 (Black)
3. `font-headline`
4. `flex`
5. `items-center`
6. `gap-3` → gap: 12dp
7. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)

- [77] `<span>` — "1"
- [78] `<span>` — "-"
- [79] `<span>` — "1"
**[80] `<div>`**

1. `px-3` → horizontal padding: 12dp
2. `py-1` → vertical padding: 4dp
3. `bg-surface-variant` → background: surface-variant (#1E3020)
4. `rounded-full` → corner-radius: CircleShape
5. `border` → border-width: 1dp
6. `border-outline-variant` → border-color: outline-variant (#2E4A2C)

**[81] `<span>` — "FT"**

1. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
2. `text-[10px]` → font-size: 10sp
3. `font-black` → font-weight: 900 (Black)
4. `uppercase`
5. `tracking-widest` → letter-spacing: 0.1em (× font-size for sp)

- [82] `<div>` `flex flex-col items-center flex-1 text-center`
**[83] `<div>`**

1. `w-14` → width: 56dp
2. `h-14` → height: 56dp
3. `rounded-full` → corner-radius: CircleShape
4. `overflow-hidden`
5. `mb-2` → bottom margin: 8dp
6. `bg-surface-variant` → background: surface-variant (#1E3020)
7. `ring-2`
8. `ring-outline-variant` → ring-color: outline-variant (#2E4A2C)
9. `p-0.5` → padding: 2dp

**[84] `<img>`**

1. `w-full` → width: 100%
2. `h-full` → height: 100%
3. `object-cover`
4. `rounded-full` → corner-radius: CircleShape

**[85] `<span>` — "ENG"**

1. `text-lg` → font-size: 18sp
2. `font-bold` → font-weight: 700 (Bold)

**[86] `<span>` — "England"**

1. `text-[10px]` → font-size: 10sp
2. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
3. `uppercase`
4. `font-medium` → font-weight: 500 (Medium)

**[87] `<div>`**

1. `mt-6` → top margin: 24dp
2. `flex`
3. `items-center`
4. `justify-center`
5. `gap-1.5` → gap: 6dp
6. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)

**[88] `<span>` — "location_on"**

1. `material-symbols-outlined`
2. `text-sm` → font-size: 14sp

**[89] `<span>` — "SoFi Stadium, Inglewood"**

1. `text-[10px]` → font-size: 10sp
2. `font-bold` → font-weight: 700 (Bold)
3. `uppercase`
4. `tracking-tight` → letter-spacing: -0.025em (× font-size for sp)

### <!-- MATCH CARD: UPCOMING -->

**[90] `<div>`**

1. `bg-surface` → background: surface (#141E12)
2. `rounded-large` → corner-radius: 20dp
3. `p-4` → padding: 16dp
4. `shadow-sm` → shadow: ~1dp elevation
5. `relative`
6. `overflow-hidden`
7. `group`
8. `border` → border-width: 1dp
9. `border-outline-variant/30` → border-color: outline-variant (#2E4A2C) @ 30%
10. `active:scale-[0.98]` (motion: interaction — DROP — touch press feedback)
11. `transition-transform` (motion: transition hint — Entrance/Value family)

**[91] `<div>`**

1. `flex`
2. `justify-between`
3. `items-start`
4. `mb-4` → bottom margin: 16dp

**[92] `<span>` — "Group C"**

1. `bg-tertiary/10` → background: tertiary (#4FC3F7) @ 10%
2. `text-tertiary` → color: tertiary (#4FC3F7)
3. `px-2` → horizontal padding: 8dp
4. `py-0.5` → vertical padding: 2dp
5. `rounded-small` → corner-radius: 6dp
6. `text-[10px]` → font-size: 10sp
7. `font-bold` → font-weight: 700 (Bold)
8. `tracking-wider` → letter-spacing: 0.05em (× font-size for sp)
9. `uppercase`
10. `border` → border-width: 1dp
11. `border-tertiary/20` → border-color: tertiary (#4FC3F7) @ 20%

**[93] `<button>`**

1. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
2. `hover:text-secondary` (motion: web-only — DROP — pointer/hover)
3. `transition-colors` (motion: transition hint — Entrance/Value family)

**[94] `<span>` — "star"**

1. `material-symbols-outlined`
2. `text-[20px]` → font-size: 20sp

**[95] `<div>`**

1. `flex`
2. `items-center`
3. `justify-between`
4. `gap-2` → gap: 8dp

- [96] `<div>` `flex flex-col items-center flex-1 text-center`
**[97] `<div>`**

1. `w-14` → width: 56dp
2. `h-14` → height: 56dp
3. `rounded-full` → corner-radius: CircleShape
4. `overflow-hidden`
5. `mb-2` → bottom margin: 8dp
6. `bg-surface-variant` → background: surface-variant (#1E3020)
7. `ring-2`
8. `ring-outline-variant` → ring-color: outline-variant (#2E4A2C)
9. `p-0.5` → padding: 2dp

**[98] `<img>`**

1. `w-full` → width: 100%
2. `h-full` → height: 100%
3. `object-cover`
4. `rounded-full` → corner-radius: CircleShape

**[99] `<span>` — "ARG"**

1. `text-lg` → font-size: 18sp
2. `font-bold` → font-weight: 700 (Bold)

**[100] `<span>` — "Argentina"**

1. `text-[10px]` → font-size: 10sp
2. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
3. `uppercase`
4. `font-medium` → font-weight: 500 (Medium)

**[101] `<div>`**

1. `flex`
2. `flex-col`
3. `items-center`
4. `justify-center`
5. `gap-1` → gap: 4dp

**[102] `<div>`**

1. `text-3xl` → font-size: 30sp
2. `font-black` → font-weight: 900 (Black)
3. `font-headline`
4. `text-primary` → color: primary (#86E8AB)

- [103] `<span>` — "21:00"
**[104] `<div>`**

1. `px-2` → horizontal padding: 8dp

**[105] `<span>` — "VS"**

1. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
2. `text-[10px]` → font-size: 10sp
3. `font-bold` → font-weight: 700 (Bold)
4. `uppercase`
5. `tracking-widest` → letter-spacing: 0.1em (× font-size for sp)

- [106] `<div>` `flex flex-col items-center flex-1 text-center`
**[107] `<div>`**

1. `w-14` → width: 56dp
2. `h-14` → height: 56dp
3. `rounded-full` → corner-radius: CircleShape
4. `overflow-hidden`
5. `mb-2` → bottom margin: 8dp
6. `bg-surface-variant` → background: surface-variant (#1E3020)
7. `ring-2`
8. `ring-outline-variant` → ring-color: outline-variant (#2E4A2C)
9. `p-0.5` → padding: 2dp

**[108] `<img>`**

1. `w-full` → width: 100%
2. `h-full` → height: 100%
3. `object-cover`
4. `rounded-full` → corner-radius: CircleShape

**[109] `<span>` — "BRA"**

1. `text-lg` → font-size: 18sp
2. `font-bold` → font-weight: 700 (Bold)

**[110] `<span>` — "Brazil"**

1. `text-[10px]` → font-size: 10sp
2. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
3. `uppercase`
4. `font-medium` → font-weight: 500 (Medium)

**[111] `<div>`**

1. `mt-6` → top margin: 24dp
2. `flex`
3. `items-center`
4. `justify-center`
5. `gap-1.5` → gap: 6dp
6. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)

**[112] `<span>` — "location_on"**

1. `material-symbols-outlined`
2. `text-sm` → font-size: 14sp

**[113] `<span>` — "MetLife Stadium, New Jersey"**

1. `text-[10px]` → font-size: 10sp
2. `font-bold` → font-weight: 700 (Bold)
3. `uppercase`
4. `tracking-tight` → letter-spacing: -0.025em (× font-size for sp)

### <!-- SECTION: SATURDAY JUNE 13 -->

**[115] `<header>`**

1. `flex`
2. `items-center`
3. `gap-3` → gap: 12dp
4. `mb-4` → bottom margin: 16dp

**[116] `<div>`**

1. `h-px` → height: 1dp
2. `flex-1`
3. `bg-outline-variant` → background: outline-variant (#2E4A2C)

**[117] `<h2>` — "Saturday, June 13"**

1. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
2. `text-[10px]` → font-size: 10sp
3. `font-bold` → font-weight: 700 (Bold)
4. `tracking-[0.2em]` → letter-spacing: 0.2em
5. `uppercase`

**[118] `<div>`**

1. `h-px` → height: 1dp
2. `flex-1`
3. `bg-outline-variant` → background: outline-variant (#2E4A2C)

**[119] `<div>`**

1. `space-y-4` → children spaced 16dp vertically

### <!-- MATCH CARD: UPCOMING -->

**[120] `<div>`**

1. `bg-surface` → background: surface (#141E12)
2. `rounded-large` → corner-radius: 20dp
3. `p-4` → padding: 16dp
4. `shadow-sm` → shadow: ~1dp elevation
5. `relative`
6. `overflow-hidden`
7. `group`
8. `border` → border-width: 1dp
9. `border-outline-variant/30` → border-color: outline-variant (#2E4A2C) @ 30%
10. `active:scale-[0.98]` (motion: interaction — DROP — touch press feedback)
11. `transition-transform` (motion: transition hint — Entrance/Value family)

**[121] `<div>`**

1. `flex`
2. `justify-between`
3. `items-start`
4. `mb-4` → bottom margin: 16dp

**[122] `<span>` — "Group E"**

1. `bg-secondary/10` → background: secondary (#FFD700) @ 10%
2. `text-secondary` → color: secondary (#FFD700)
3. `px-2` → horizontal padding: 8dp
4. `py-0.5` → vertical padding: 2dp
5. `rounded-small` → corner-radius: 6dp
6. `text-[10px]` → font-size: 10sp
7. `font-bold` → font-weight: 700 (Bold)
8. `tracking-wider` → letter-spacing: 0.05em (× font-size for sp)
9. `uppercase`
10. `border` → border-width: 1dp
11. `border-secondary/20` → border-color: secondary (#FFD700) @ 20%

**[123] `<button>`**

1. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
2. `hover:text-secondary` (motion: web-only — DROP — pointer/hover)
3. `transition-colors` (motion: transition hint — Entrance/Value family)

**[124] `<span>` — "star"**

1. `material-symbols-outlined`
2. `text-[20px]` → font-size: 20sp

**[125] `<div>`**

1. `flex`
2. `items-center`
3. `justify-between`
4. `gap-2` → gap: 8dp

- [126] `<div>` `flex flex-col items-center flex-1 text-center`
**[127] `<div>`**

1. `w-14` → width: 56dp
2. `h-14` → height: 56dp
3. `rounded-full` → corner-radius: CircleShape
4. `overflow-hidden`
5. `mb-2` → bottom margin: 8dp
6. `bg-surface-variant` → background: surface-variant (#1E3020)
7. `ring-2`
8. `ring-outline-variant` → ring-color: outline-variant (#2E4A2C)
9. `p-0.5` → padding: 2dp

**[128] `<img>`**

1. `w-full` → width: 100%
2. `h-full` → height: 100%
3. `object-cover`
4. `rounded-full` → corner-radius: CircleShape

**[129] `<span>` — "ESP"**

1. `text-lg` → font-size: 18sp
2. `font-bold` → font-weight: 700 (Bold)

**[130] `<span>` — "Spain"**

1. `text-[10px]` → font-size: 10sp
2. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
3. `uppercase`
4. `font-medium` → font-weight: 500 (Medium)

**[131] `<div>`**

1. `flex`
2. `flex-col`
3. `items-center`
4. `justify-center`
5. `gap-1` → gap: 4dp

**[132] `<div>`**

1. `text-3xl` → font-size: 30sp
2. `font-black` → font-weight: 900 (Black)
3. `font-headline`
4. `text-primary` → color: primary (#86E8AB)

- [133] `<span>` — "14:00"
**[134] `<div>`**

1. `px-2` → horizontal padding: 8dp

**[135] `<span>` — "VS"**

1. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
2. `text-[10px]` → font-size: 10sp
3. `font-bold` → font-weight: 700 (Bold)
4. `uppercase`
5. `tracking-widest` → letter-spacing: 0.1em (× font-size for sp)

- [136] `<div>` `flex flex-col items-center flex-1 text-center`
**[137] `<div>`**

1. `w-14` → width: 56dp
2. `h-14` → height: 56dp
3. `rounded-full` → corner-radius: CircleShape
4. `overflow-hidden`
5. `mb-2` → bottom margin: 8dp
6. `bg-surface-variant` → background: surface-variant (#1E3020)
7. `ring-2`
8. `ring-outline-variant` → ring-color: outline-variant (#2E4A2C)
9. `p-0.5` → padding: 2dp

**[138] `<img>`**

1. `w-full` → width: 100%
2. `h-full` → height: 100%
3. `object-cover`
4. `rounded-full` → corner-radius: CircleShape

**[139] `<span>` — "GER"**

1. `text-lg` → font-size: 18sp
2. `font-bold` → font-weight: 700 (Bold)

**[140] `<span>` — "Germany"**

1. `text-[10px]` → font-size: 10sp
2. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
3. `uppercase`
4. `font-medium` → font-weight: 500 (Medium)

**[141] `<div>`**

1. `mt-6` → top margin: 24dp
2. `flex`
3. `items-center`
4. `justify-center`
5. `gap-1.5` → gap: 6dp
6. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)

**[142] `<span>` — "location_on"**

1. `material-symbols-outlined`
2. `text-sm` → font-size: 14sp

**[143] `<span>` — "BC Place, Vancouver"**

1. `text-[10px]` → font-size: 10sp
2. `font-bold` → font-weight: 700 (Bold)
3. `uppercase`
4. `tracking-tight` → letter-spacing: -0.025em (× font-size for sp)

### <!-- BOTTOM NAVIGATION BAR -->

**[144] `<nav>`**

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

**[145] `<a>`**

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

- [146] `<span>` `material-symbols-outlined` — "calendar_today"
**[147] `<span>` — "Today"**

1. `font-label`
2. `text-[10px]` → font-size: 10sp
3. `uppercase`
4. `tracking-widest` → letter-spacing: 0.1em (× font-size for sp)
5. `mt-1` → top margin: 4dp

### <!-- Matches Tab (ACTIVE) -->

**[148] `<a>`**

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

**[149] `<span>` — "sports_score"**

1. `material-symbols-outlined`
- _inline style_: `font-variation-settings: 'FILL' 1;`

**[150] `<span>` — "Matches"**

1. `font-label`
2. `text-[10px]` → font-size: 10sp
3. `uppercase`
4. `tracking-widest` → letter-spacing: 0.1em (× font-size for sp)
5. `mt-1` → top margin: 4dp

### <!-- Groups Tab -->

**[151] `<a>`**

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

- [152] `<span>` `material-symbols-outlined` — "grid_view"
**[153] `<span>` — "Groups"**

1. `font-label`
2. `text-[10px]` → font-size: 10sp
3. `uppercase`
4. `tracking-widest` → letter-spacing: 0.1em (× font-size for sp)
5. `mt-1` → top margin: 4dp

### <!-- Teams Tab -->

**[154] `<a>`**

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

- [155] `<span>` `material-symbols-outlined` — "groups"
**[156] `<span>` — "Teams"**

1. `font-label`
2. `text-[10px]` → font-size: 10sp
3. `uppercase`
4. `tracking-widest` → letter-spacing: 0.1em (× font-size for sp)
5. `mt-1` → top margin: 4dp

---
**Total elements**: 156 | **Visual**: 135 | **Layout-only**: 19 | **Total classes**: 782 | **Auto-converted**: 476 (60%)

