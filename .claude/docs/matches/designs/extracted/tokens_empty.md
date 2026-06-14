# Token Inventory: stitch_empty.html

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

1. `flex`
2. `flex-col`
3. `items-center`
4. `justify-center`
5. `py-20` → vertical padding: 80dp
6. `px-8` → horizontal padding: 32dp
7. `text-center`
8. `gap-4` → gap: 16dp

**[31] `<span>` — "event_busy"**

1. `material-symbols-outlined`
2. `text-6xl` → font-size: 60sp
3. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)

**[32] `<div>`**

1. `space-y-2` → children spaced 8dp vertically

**[33] `<h3>` — "No matches found"**

1. `font-headline`
2. `text-xl` → font-size: 20sp
3. `font-bold` → font-weight: 700 (Bold)
4. `text-on-surface` → color: on-surface (#E2EEDF)

**[34] `<p>` — "Try a different matchday or group filter"**

1. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
2. `text-sm` → font-size: 14sp

### <!-- BOTTOM NAVIGATION BAR -->

**[35] `<nav>`**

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

**[36] `<a>`**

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

- [37] `<span>` `material-symbols-outlined` — "calendar_today"
**[38] `<span>` — "Today"**

1. `font-label`
2. `text-[10px]` → font-size: 10sp
3. `uppercase`
4. `tracking-widest` → letter-spacing: 0.1em (× font-size for sp)
5. `mt-1` → top margin: 4dp

### <!-- Matches Tab (ACTIVE) -->

**[39] `<a>`**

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

**[40] `<span>` — "sports_score"**

1. `material-symbols-outlined`
- _inline style_: `font-variation-settings: 'FILL' 1;`

**[41] `<span>` — "Matches"**

1. `font-label`
2. `text-[10px]` → font-size: 10sp
3. `uppercase`
4. `tracking-widest` → letter-spacing: 0.1em (× font-size for sp)
5. `mt-1` → top margin: 4dp

### <!-- Groups Tab -->

**[42] `<a>`**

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

- [43] `<span>` `material-symbols-outlined` — "grid_view"
**[44] `<span>` — "Groups"**

1. `font-label`
2. `text-[10px]` → font-size: 10sp
3. `uppercase`
4. `tracking-widest` → letter-spacing: 0.1em (× font-size for sp)
5. `mt-1` → top margin: 4dp

### <!-- Teams Tab -->

**[45] `<a>`**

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

- [46] `<span>` `material-symbols-outlined` — "groups"
**[47] `<span>` — "Teams"**

1. `font-label`
2. `text-[10px]` → font-size: 10sp
3. `uppercase`
4. `tracking-widest` → letter-spacing: 0.1em (× font-size for sp)
5. `mt-1` → top margin: 4dp

---
**Total elements**: 47 | **Visual**: 43 | **Layout-only**: 4 | **Total classes**: 302 | **Auto-converted**: 180 (59%)

