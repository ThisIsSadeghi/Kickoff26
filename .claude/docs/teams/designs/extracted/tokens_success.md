# Token Inventory: stitch_success.html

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

### <!-- Filter Row -->

**[12] `<section>`**

1. `mb-6` → bottom margin: 24dp
2. `overflow-x-auto`
3. `hide-scrollbar`
4. `-mx-4` → horizontal margin: -16dp
5. `px-4` → horizontal padding: 16dp

**[13] `<div>`**

1. `flex`
2. `gap-2` → gap: 8dp
3. `min-w-max`

**[14] `<button>` — "All"**

1. `px-5` → horizontal padding: 20dp
2. `py-2` → vertical padding: 8dp
3. `bg-primary` → background: primary (#86E8AB)
4. `text-on-primary` → color: on-primary (#003919)
5. `rounded-full` → corner-radius: CircleShape
6. `font-bold` → font-weight: 700 (Bold)
7. `text-sm` → font-size: 14sp
8. `tracking-wide` → letter-spacing: 0.025em (× font-size for sp)

**[15] `<button>` — "A"**

1. `px-5` → horizontal padding: 20dp
2. `py-2` → vertical padding: 8dp
3. `bg-surface-variant` → background: surface-variant (#1E3020)
4. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
5. `rounded-full` → corner-radius: CircleShape
6. `font-medium` → font-weight: 500 (Medium)
7. `text-sm` → font-size: 14sp
8. `tracking-wide` → letter-spacing: 0.025em (× font-size for sp)
9. `border` → border-width: 1dp
10. `border-outline-variant` → border-color: outline-variant (#2E4A2C)

**[16] `<button>` — "B"**

1. `px-5` → horizontal padding: 20dp
2. `py-2` → vertical padding: 8dp
3. `bg-surface-variant` → background: surface-variant (#1E3020)
4. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
5. `rounded-full` → corner-radius: CircleShape
6. `font-medium` → font-weight: 500 (Medium)
7. `text-sm` → font-size: 14sp
8. `tracking-wide` → letter-spacing: 0.025em (× font-size for sp)
9. `border` → border-width: 1dp
10. `border-outline-variant` → border-color: outline-variant (#2E4A2C)

**[17] `<button>` — "C"**

1. `px-5` → horizontal padding: 20dp
2. `py-2` → vertical padding: 8dp
3. `bg-surface-variant` → background: surface-variant (#1E3020)
4. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
5. `rounded-full` → corner-radius: CircleShape
6. `font-medium` → font-weight: 500 (Medium)
7. `text-sm` → font-size: 14sp
8. `tracking-wide` → letter-spacing: 0.025em (× font-size for sp)
9. `border` → border-width: 1dp
10. `border-outline-variant` → border-color: outline-variant (#2E4A2C)

**[18] `<button>` — "D"**

1. `px-5` → horizontal padding: 20dp
2. `py-2` → vertical padding: 8dp
3. `bg-surface-variant` → background: surface-variant (#1E3020)
4. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
5. `rounded-full` → corner-radius: CircleShape
6. `font-medium` → font-weight: 500 (Medium)
7. `text-sm` → font-size: 14sp
8. `tracking-wide` → letter-spacing: 0.025em (× font-size for sp)
9. `border` → border-width: 1dp
10. `border-outline-variant` → border-color: outline-variant (#2E4A2C)

**[19] `<button>` — "E"**

1. `px-5` → horizontal padding: 20dp
2. `py-2` → vertical padding: 8dp
3. `bg-surface-variant` → background: surface-variant (#1E3020)
4. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
5. `rounded-full` → corner-radius: CircleShape
6. `font-medium` → font-weight: 500 (Medium)
7. `text-sm` → font-size: 14sp
8. `tracking-wide` → letter-spacing: 0.025em (× font-size for sp)
9. `border` → border-width: 1dp
10. `border-outline-variant` → border-color: outline-variant (#2E4A2C)

**[20] `<button>` — "F"**

1. `px-5` → horizontal padding: 20dp
2. `py-2` → vertical padding: 8dp
3. `bg-surface-variant` → background: surface-variant (#1E3020)
4. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
5. `rounded-full` → corner-radius: CircleShape
6. `font-medium` → font-weight: 500 (Medium)
7. `text-sm` → font-size: 14sp
8. `tracking-wide` → letter-spacing: 0.025em (× font-size for sp)
9. `border` → border-width: 1dp
10. `border-outline-variant` → border-color: outline-variant (#2E4A2C)

**[21] `<button>` — "G"**

1. `px-5` → horizontal padding: 20dp
2. `py-2` → vertical padding: 8dp
3. `bg-surface-variant` → background: surface-variant (#1E3020)
4. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
5. `rounded-full` → corner-radius: CircleShape
6. `font-medium` → font-weight: 500 (Medium)
7. `text-sm` → font-size: 14sp
8. `tracking-wide` → letter-spacing: 0.025em (× font-size for sp)
9. `border` → border-width: 1dp
10. `border-outline-variant` → border-color: outline-variant (#2E4A2C)

**[22] `<button>` — "H"**

1. `px-5` → horizontal padding: 20dp
2. `py-2` → vertical padding: 8dp
3. `bg-surface-variant` → background: surface-variant (#1E3020)
4. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
5. `rounded-full` → corner-radius: CircleShape
6. `font-medium` → font-weight: 500 (Medium)
7. `text-sm` → font-size: 14sp
8. `tracking-wide` → letter-spacing: 0.025em (× font-size for sp)
9. `border` → border-width: 1dp
10. `border-outline-variant` → border-color: outline-variant (#2E4A2C)

**[23] `<button>` — "I"**

1. `px-5` → horizontal padding: 20dp
2. `py-2` → vertical padding: 8dp
3. `bg-surface-variant` → background: surface-variant (#1E3020)
4. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
5. `rounded-full` → corner-radius: CircleShape
6. `font-medium` → font-weight: 500 (Medium)
7. `text-sm` → font-size: 14sp
8. `tracking-wide` → letter-spacing: 0.025em (× font-size for sp)
9. `border` → border-width: 1dp
10. `border-outline-variant` → border-color: outline-variant (#2E4A2C)

**[24] `<button>` — "J"**

1. `px-5` → horizontal padding: 20dp
2. `py-2` → vertical padding: 8dp
3. `bg-surface-variant` → background: surface-variant (#1E3020)
4. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
5. `rounded-full` → corner-radius: CircleShape
6. `font-medium` → font-weight: 500 (Medium)
7. `text-sm` → font-size: 14sp
8. `tracking-wide` → letter-spacing: 0.025em (× font-size for sp)
9. `border` → border-width: 1dp
10. `border-outline-variant` → border-color: outline-variant (#2E4A2C)

**[25] `<button>` — "K"**

1. `px-5` → horizontal padding: 20dp
2. `py-2` → vertical padding: 8dp
3. `bg-surface-variant` → background: surface-variant (#1E3020)
4. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
5. `rounded-full` → corner-radius: CircleShape
6. `font-medium` → font-weight: 500 (Medium)
7. `text-sm` → font-size: 14sp
8. `tracking-wide` → letter-spacing: 0.025em (× font-size for sp)
9. `border` → border-width: 1dp
10. `border-outline-variant` → border-color: outline-variant (#2E4A2C)

**[26] `<button>` — "L"**

1. `px-5` → horizontal padding: 20dp
2. `py-2` → vertical padding: 8dp
3. `bg-surface-variant` → background: surface-variant (#1E3020)
4. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
5. `rounded-full` → corner-radius: CircleShape
6. `font-medium` → font-weight: 500 (Medium)
7. `text-sm` → font-size: 14sp
8. `tracking-wide` → letter-spacing: 0.025em (× font-size for sp)
9. `border` → border-width: 1dp
10. `border-outline-variant` → border-color: outline-variant (#2E4A2C)

### <!-- Group A Section -->

**[27] `<section>`**

1. `mb-10` → bottom margin: 40dp

**[28] `<h2>` — "GROUP A"**

1. `text-xs` → font-size: 12sp
2. `font-black` → font-weight: 900 (Black)
3. `tracking-[0.2em]` → letter-spacing: 0.2em
4. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
5. `uppercase`
6. `mb-4` → bottom margin: 16dp
7. `pl-1` → left padding: 4dp

**[29] `<div>`**

1. `grid`
2. `grid-cols-2`
3. `gap-4` → gap: 16dp

### <!-- Canada Card -->

**[30] `<div>`**

1. `bg-[#192317]` → background: #192317
2. `rounded-xl` → corner-radius: 24dp
3. `p-4` → padding: 16dp
4. `relative`
5. `flex`
6. `flex-col`
7. `items-center`

**[31] `<div>` — "A"**

1. `absolute` (positioning: absolute — Compose: Box overlay or BottomBar slot)
2. `top-2` → top: 8dp
3. `left-2` → left: 8dp
4. `bg-secondary-container` → background: secondary-container (#4C4700)
5. `text-on-secondary-container` → color: on-secondary-container (#FFE264)
6. `w-6` → width: 24dp
7. `h-6` → height: 24dp
8. `flex`
9. `items-center`
10. `justify-center`
11. `rounded-full` → corner-radius: CircleShape
12. `text-[10px]` → font-size: 10sp
13. `font-bold` → font-weight: 700 (Bold)

**[32] `<button>` — "star"**

1. `absolute` (positioning: absolute — Compose: Box overlay or BottomBar slot)
2. `top-2` → top: 8dp
3. `right-2` → right: 8dp
4. `material-symbols-outlined`
5. `text-secondary` → color: secondary (#FFD700)
6. `text-lg` → font-size: 18sp
- _inline style_: `font-variation-settings: 'FILL' 1;`

**[33] `<img>`**

1. `w-full` → width: 100%
2. `h-16` → height: 64dp
3. `object-cover`
4. `rounded-lg` → corner-radius: 16dp
5. `mb-3` → bottom margin: 12dp
6. `shadow-md` → shadow: ~4dp elevation

- [34] `<div>` `text-center`
**[35] `<p>` — "Canada"**

1. `text-on-surface` → color: on-surface (#E2EEDF)
2. `font-bold` → font-weight: 700 (Bold)
3. `text-sm` → font-size: 14sp

**[36] `<p>` — "CAN"**

1. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
2. `text-xs` → font-size: 12sp
3. `font-medium` → font-weight: 500 (Medium)
4. `uppercase`
5. `tracking-widest` → letter-spacing: 0.1em (× font-size for sp)

### <!-- USA Card -->

**[37] `<div>`**

1. `bg-[#192317]` → background: #192317
2. `rounded-xl` → corner-radius: 24dp
3. `p-4` → padding: 16dp
4. `relative`
5. `flex`
6. `flex-col`
7. `items-center`

**[38] `<div>` — "A"**

1. `absolute` (positioning: absolute — Compose: Box overlay or BottomBar slot)
2. `top-2` → top: 8dp
3. `left-2` → left: 8dp
4. `bg-secondary-container` → background: secondary-container (#4C4700)
5. `text-on-secondary-container` → color: on-secondary-container (#FFE264)
6. `w-6` → width: 24dp
7. `h-6` → height: 24dp
8. `flex`
9. `items-center`
10. `justify-center`
11. `rounded-full` → corner-radius: CircleShape
12. `text-[10px]` → font-size: 10sp
13. `font-bold` → font-weight: 700 (Bold)

**[39] `<button>` — "star"**

1. `absolute` (positioning: absolute — Compose: Box overlay or BottomBar slot)
2. `top-2` → top: 8dp
3. `right-2` → right: 8dp
4. `material-symbols-outlined`
5. `text-on-surface-variant/40` → color: on-surface-variant (#A5C0A0) @ 40%
6. `text-lg` → font-size: 18sp

**[40] `<img>`**

1. `w-full` → width: 100%
2. `h-16` → height: 64dp
3. `object-cover`
4. `rounded-lg` → corner-radius: 16dp
5. `mb-3` → bottom margin: 12dp
6. `shadow-md` → shadow: ~4dp elevation

- [41] `<div>` `text-center`
**[42] `<p>` — "United States"**

1. `text-on-surface` → color: on-surface (#E2EEDF)
2. `font-bold` → font-weight: 700 (Bold)
3. `text-sm` → font-size: 14sp

**[43] `<p>` — "USA"**

1. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
2. `text-xs` → font-size: 12sp
3. `font-medium` → font-weight: 500 (Medium)
4. `uppercase`
5. `tracking-widest` → letter-spacing: 0.1em (× font-size for sp)

### <!-- Group B Section -->

**[44] `<section>`**

1. `mb-10` → bottom margin: 40dp

**[45] `<h2>` — "GROUP B"**

1. `text-xs` → font-size: 12sp
2. `font-black` → font-weight: 900 (Black)
3. `tracking-[0.2em]` → letter-spacing: 0.2em
4. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
5. `uppercase`
6. `mb-4` → bottom margin: 16dp
7. `pl-1` → left padding: 4dp

**[46] `<div>`**

1. `grid`
2. `grid-cols-2`
3. `gap-4` → gap: 16dp

### <!-- Mexico Card -->

**[47] `<div>`**

1. `bg-[#192317]` → background: #192317
2. `rounded-xl` → corner-radius: 24dp
3. `p-4` → padding: 16dp
4. `relative`
5. `flex`
6. `flex-col`
7. `items-center`

**[48] `<div>` — "B"**

1. `absolute` (positioning: absolute — Compose: Box overlay or BottomBar slot)
2. `top-2` → top: 8dp
3. `left-2` → left: 8dp
4. `bg-secondary-container` → background: secondary-container (#4C4700)
5. `text-on-secondary-container` → color: on-secondary-container (#FFE264)
6. `w-6` → width: 24dp
7. `h-6` → height: 24dp
8. `flex`
9. `items-center`
10. `justify-center`
11. `rounded-full` → corner-radius: CircleShape
12. `text-[10px]` → font-size: 10sp
13. `font-bold` → font-weight: 700 (Bold)

**[49] `<button>` — "star"**

1. `absolute` (positioning: absolute — Compose: Box overlay or BottomBar slot)
2. `top-2` → top: 8dp
3. `right-2` → right: 8dp
4. `material-symbols-outlined`
5. `text-on-surface-variant/40` → color: on-surface-variant (#A5C0A0) @ 40%
6. `text-lg` → font-size: 18sp

**[50] `<img>`**

1. `w-full` → width: 100%
2. `h-16` → height: 64dp
3. `object-cover`
4. `rounded-lg` → corner-radius: 16dp
5. `mb-3` → bottom margin: 12dp
6. `shadow-md` → shadow: ~4dp elevation

- [51] `<div>` `text-center`
**[52] `<p>` — "Mexico"**

1. `text-on-surface` → color: on-surface (#E2EEDF)
2. `font-bold` → font-weight: 700 (Bold)
3. `text-sm` → font-size: 14sp

**[53] `<p>` — "MEX"**

1. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
2. `text-xs` → font-size: 12sp
3. `font-medium` → font-weight: 500 (Medium)
4. `uppercase`
5. `tracking-widest` → letter-spacing: 0.1em (× font-size for sp)

### <!-- England Card -->

**[54] `<div>`**

1. `bg-[#192317]` → background: #192317
2. `rounded-xl` → corner-radius: 24dp
3. `p-4` → padding: 16dp
4. `relative`
5. `flex`
6. `flex-col`
7. `items-center`

**[55] `<div>` — "B"**

1. `absolute` (positioning: absolute — Compose: Box overlay or BottomBar slot)
2. `top-2` → top: 8dp
3. `left-2` → left: 8dp
4. `bg-secondary-container` → background: secondary-container (#4C4700)
5. `text-on-secondary-container` → color: on-secondary-container (#FFE264)
6. `w-6` → width: 24dp
7. `h-6` → height: 24dp
8. `flex`
9. `items-center`
10. `justify-center`
11. `rounded-full` → corner-radius: CircleShape
12. `text-[10px]` → font-size: 10sp
13. `font-bold` → font-weight: 700 (Bold)

**[56] `<button>` — "star"**

1. `absolute` (positioning: absolute — Compose: Box overlay or BottomBar slot)
2. `top-2` → top: 8dp
3. `right-2` → right: 8dp
4. `material-symbols-outlined`
5. `text-on-surface-variant/40` → color: on-surface-variant (#A5C0A0) @ 40%
6. `text-lg` → font-size: 18sp

**[57] `<img>`**

1. `w-full` → width: 100%
2. `h-16` → height: 64dp
3. `object-cover`
4. `rounded-lg` → corner-radius: 16dp
5. `mb-3` → bottom margin: 12dp
6. `shadow-md` → shadow: ~4dp elevation

- [58] `<div>` `text-center`
**[59] `<p>` — "England"**

1. `text-on-surface` → color: on-surface (#E2EEDF)
2. `font-bold` → font-weight: 700 (Bold)
3. `text-sm` → font-size: 14sp

**[60] `<p>` — "ENG"**

1. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
2. `text-xs` → font-size: 12sp
3. `font-medium` → font-weight: 500 (Medium)
4. `uppercase`
5. `tracking-widest` → letter-spacing: 0.1em (× font-size for sp)

### <!-- Group C Section -->

**[61] `<section>`**

1. `mb-10` → bottom margin: 40dp

**[62] `<h2>` — "GROUP C"**

1. `text-xs` → font-size: 12sp
2. `font-black` → font-weight: 900 (Black)
3. `tracking-[0.2em]` → letter-spacing: 0.2em
4. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
5. `uppercase`
6. `mb-4` → bottom margin: 16dp
7. `pl-1` → left padding: 4dp

**[63] `<div>`**

1. `grid`
2. `grid-cols-2`
3. `gap-4` → gap: 16dp

### <!-- Argentina Card -->

**[64] `<div>`**

1. `bg-[#192317]` → background: #192317
2. `rounded-xl` → corner-radius: 24dp
3. `p-4` → padding: 16dp
4. `relative`
5. `flex`
6. `flex-col`
7. `items-center`

**[65] `<div>` — "C"**

1. `absolute` (positioning: absolute — Compose: Box overlay or BottomBar slot)
2. `top-2` → top: 8dp
3. `left-2` → left: 8dp
4. `bg-secondary-container` → background: secondary-container (#4C4700)
5. `text-on-secondary-container` → color: on-secondary-container (#FFE264)
6. `w-6` → width: 24dp
7. `h-6` → height: 24dp
8. `flex`
9. `items-center`
10. `justify-center`
11. `rounded-full` → corner-radius: CircleShape
12. `text-[10px]` → font-size: 10sp
13. `font-bold` → font-weight: 700 (Bold)

**[66] `<button>` — "star"**

1. `absolute` (positioning: absolute — Compose: Box overlay or BottomBar slot)
2. `top-2` → top: 8dp
3. `right-2` → right: 8dp
4. `material-symbols-outlined`
5. `text-on-surface-variant/40` → color: on-surface-variant (#A5C0A0) @ 40%
6. `text-lg` → font-size: 18sp

**[67] `<img>`**

1. `w-full` → width: 100%
2. `h-16` → height: 64dp
3. `object-cover`
4. `rounded-lg` → corner-radius: 16dp
5. `mb-3` → bottom margin: 12dp
6. `shadow-md` → shadow: ~4dp elevation

- [68] `<div>` `text-center`
**[69] `<p>` — "Argentina"**

1. `text-on-surface` → color: on-surface (#E2EEDF)
2. `font-bold` → font-weight: 700 (Bold)
3. `text-sm` → font-size: 14sp

**[70] `<p>` — "ARG"**

1. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
2. `text-xs` → font-size: 12sp
3. `font-medium` → font-weight: 500 (Medium)
4. `uppercase`
5. `tracking-widest` → letter-spacing: 0.1em (× font-size for sp)

### <!-- France Card -->

**[71] `<div>`**

1. `bg-[#192317]` → background: #192317
2. `rounded-xl` → corner-radius: 24dp
3. `p-4` → padding: 16dp
4. `relative`
5. `flex`
6. `flex-col`
7. `items-center`

**[72] `<div>` — "C"**

1. `absolute` (positioning: absolute — Compose: Box overlay or BottomBar slot)
2. `top-2` → top: 8dp
3. `left-2` → left: 8dp
4. `bg-secondary-container` → background: secondary-container (#4C4700)
5. `text-on-secondary-container` → color: on-secondary-container (#FFE264)
6. `w-6` → width: 24dp
7. `h-6` → height: 24dp
8. `flex`
9. `items-center`
10. `justify-center`
11. `rounded-full` → corner-radius: CircleShape
12. `text-[10px]` → font-size: 10sp
13. `font-bold` → font-weight: 700 (Bold)

**[73] `<button>` — "star"**

1. `absolute` (positioning: absolute — Compose: Box overlay or BottomBar slot)
2. `top-2` → top: 8dp
3. `right-2` → right: 8dp
4. `material-symbols-outlined`
5. `text-on-surface-variant/40` → color: on-surface-variant (#A5C0A0) @ 40%
6. `text-lg` → font-size: 18sp

**[74] `<img>`**

1. `w-full` → width: 100%
2. `h-16` → height: 64dp
3. `object-cover`
4. `rounded-lg` → corner-radius: 16dp
5. `mb-3` → bottom margin: 12dp
6. `shadow-md` → shadow: ~4dp elevation

- [75] `<div>` `text-center`
**[76] `<p>` — "France"**

1. `text-on-surface` → color: on-surface (#E2EEDF)
2. `font-bold` → font-weight: 700 (Bold)
3. `text-sm` → font-size: 14sp

**[77] `<p>` — "FRA"**

1. `text-on-surface-variant` → color: on-surface-variant (#A5C0A0)
2. `text-xs` → font-size: 12sp
3. `font-medium` → font-weight: 500 (Medium)
4. `uppercase`
5. `tracking-widest` → letter-spacing: 0.1em (× font-size for sp)

### <!-- BottomNavBar -->

**[78] `<nav>`**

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

**[79] `<button>`**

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

**[80] `<span>` — "calendar_today"**

1. `material-symbols-outlined`
2. `mb-1` → bottom margin: 4dp

**[81] `<span>` — "Today"**

1. `font-label`
2. `text-[10px]` → font-size: 10sp
3. `font-medium` → font-weight: 500 (Medium)
4. `tracking-wide` → letter-spacing: 0.025em (× font-size for sp)

### <!-- Matches -->

**[82] `<button>`**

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

**[83] `<span>` — "sports_soccer"**

1. `material-symbols-outlined`
2. `mb-1` → bottom margin: 4dp

**[84] `<span>` — "Matches"**

1. `font-label`
2. `text-[10px]` → font-size: 10sp
3. `font-medium` → font-weight: 500 (Medium)
4. `tracking-wide` → letter-spacing: 0.025em (× font-size for sp)

### <!-- Groups -->

**[85] `<button>`**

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

**[86] `<span>` — "format_list_bulleted"**

1. `material-symbols-outlined`
2. `mb-1` → bottom margin: 4dp

**[87] `<span>` — "Groups"**

1. `font-label`
2. `text-[10px]` → font-size: 10sp
3. `font-medium` → font-weight: 500 (Medium)
4. `tracking-wide` → letter-spacing: 0.025em (× font-size for sp)

### <!-- Teams (Active) -->

**[88] `<button>`**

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

**[89] `<span>` — "groups"**

1. `material-symbols-outlined`
2. `mb-1` → bottom margin: 4dp
- _inline style_: `font-variation-settings: 'FILL' 1;`

**[90] `<span>` — "Teams"**

1. `font-label`
2. `text-[10px]` → font-size: 10sp
3. `font-bold` → font-weight: 700 (Bold)
4. `tracking-wide` → letter-spacing: 0.025em (× font-size for sp)

---
**Total elements**: 90 | **Visual**: 82 | **Layout-only**: 8 | **Total classes**: 543 | **Auto-converted**: 387 (71%)

