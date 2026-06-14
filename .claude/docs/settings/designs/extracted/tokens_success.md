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
- **borderRadius.2xl**: `24px`
- **borderRadius.DEFAULT**: `0.5rem`
- **borderRadius.full**: `9999px`
- **borderRadius.lg**: `1rem`
- **borderRadius.xl**: `1.5rem`
- **fontFamily.body**: `Public Sans`
- **fontFamily.display**: `Outfit`
- **fontFamily.headline**: `Outfit`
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
        .custom-scrollbar::-webkit-scrollbar {
            width: 4px;
        }
        .custom-scrollbar::-webkit-scrollbar-track {
            background: transparent;
        }
        .custom-scrollbar::-webkit-scrollbar-thumb {
            background: #2E4A2C;
            border-radius: 10px;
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
**[2] `<body>`**

1. `bg-background` → background: background (#0A1209)
2. `text-on-surface` → color: on-surface (#E2EEDF)
3. `antialiased`
4. `overflow-hidden`

### <!-- Rule: Suppress Nav Shell as this is a focused task page (Settings) -->

**[3] `<header>`**

1. `fixed` (positioning: fixed — Compose: Box overlay or BottomBar slot)
2. `top-0` → top: 0dp
3. `left-0` → left: 0dp
4. `right-0` → right: 0dp
5. `h-[64px]` → height: 64px
6. `bg-[#0A1209]` → background: #0A1209
7. `border-b` → border-b width: 1dp
8. `border-[#2E4A2C]` → border-width: #2E4A2C
9. `flex`
10. `items-center`
11. `px-4` → horizontal padding: 16dp
12. `z-50` (z-index — Compose has no z-index; layering is order-based)

**[4] `<button>`**

1. `mr-4` → right margin: 16dp
2. `p-2` → padding: 8dp
3. `active:scale-95` (motion: interaction — DROP — touch press feedback)
4. `transition-transform` (motion: transition hint — Entrance/Value family)

**[5] `<span>` — "arrow_back"**

1. `material-symbols-outlined`
2. `text-[#E2EEDF]` → color: #E2EEDF

**[6] `<h1>` — "SETTINGS"**

1. `text-[#86E8AB]` → color: #86E8AB
2. `text-xl` → font-size: 20sp
3. `font-extrabold` → font-weight: 800 (ExtraBold)
4. `tracking-tight` → letter-spacing: -0.025em (× font-size for sp)
5. `uppercase`
6. `font-headline`

**[7] `<main>`**

1. `h-screen` → height: 100vh/vw
2. `pt-[64px]` → top padding: 64px
3. `overflow-y-auto`
4. `custom-scrollbar`

**[8] `<div>`**

1. `px-4` → horizontal padding: 16dp
2. `pt-6` → top padding: 24dp
3. `pb-24` → bottom padding: 96dp
4. `space-y-6` → children spaced 24dp vertically
5. `max-w-2xl`
6. `mx-auto` → horizontal margin: auto

### <!-- Section 1: Language -->

**[9] `<section>`**

1. `space-y-3` → children spaced 12dp vertically

**[10] `<h2>` — "LANGUAGE"**

1. `text-[#A5C0A0]` → color: #A5C0A0
2. `text-xs` → font-size: 12sp
3. `font-bold` → font-weight: 700 (Bold)
4. `tracking-[0.15em]` → letter-spacing: 0.15em
5. `uppercase`
6. `font-label`
7. `px-1` → horizontal padding: 4dp

**[11] `<div>`**

1. `bg-[#141E12]` → background: #141E12
2. `rounded-2xl` → corner-radius: 24dp
3. `border` → border-width: 1dp
4. `border-[#2E4A2C]/30` → border-color: #2E4A2C @ 30%
5. `overflow-hidden`

### <!-- Row 1: English (Selected) -->

**[12] `<div>`**

1. `flex`
2. `items-center`
3. `justify-between`
4. `p-4` → padding: 16dp
5. `active:bg-white/5` (motion: interaction — DROP — touch press feedback)
6. `transition-colors` (motion: transition hint — Entrance/Value family)
7. `cursor-pointer` (motion: web-only — DROP — pointer/hover)
8. `group`

**[13] `<span>` — "English"**

1. `text-[#E2EEDF]` → color: #E2EEDF
2. `font-bold` → font-weight: 700 (Bold)
3. `font-body`

**[14] `<div>`**

1. `w-6` → width: 24dp
2. `h-6` → height: 24dp
3. `rounded-full` → corner-radius: CircleShape
4. `border-2` → border-width: 2dp
5. `border-[#86E8AB]` → border-width: #86E8AB
6. `flex`
7. `items-center`
8. `justify-center`
9. `p-1` → padding: 4dp
10. `bg-[#005227]` → background: #005227

**[15] `<div>`**

1. `w-full` → width: 100%
2. `h-full` → height: 100%
3. `bg-[#86E8AB]` → background: #86E8AB
4. `rounded-full` → corner-radius: CircleShape

**[16] `<div>`**

1. `h-[1px]` → height: 1px
2. `w-full` → width: 100%
3. `bg-[#2E4A2C]/20` → background: #2E4A2C @ 20%

### <!-- Row 2: Persian (Unselected) -->

**[17] `<div>`**

1. `flex`
2. `items-center`
3. `justify-between`
4. `p-4` → padding: 16dp
5. `active:bg-white/5` (motion: interaction — DROP — touch press feedback)
6. `transition-colors` (motion: transition hint — Entrance/Value family)
7. `cursor-pointer` (motion: web-only — DROP — pointer/hover)
8. `group`

**[18] `<span>` — "فارسی"**

1. `text-[#E2EEDF]` → color: #E2EEDF
2. `font-bold` → font-weight: 700 (Bold)
3. `font-body`

**[19] `<div>`**

1. `w-6` → width: 24dp
2. `h-6` → height: 24dp
3. `rounded-full` → corner-radius: CircleShape
4. `border-2` → border-width: 2dp
5. `border-[#5C7A5A]` → border-width: #5C7A5A

### <!-- Section 2: Theme -->

**[20] `<section>`**

1. `space-y-3` → children spaced 12dp vertically

**[21] `<h2>` — "THEME"**

1. `text-[#A5C0A0]` → color: #A5C0A0
2. `text-xs` → font-size: 12sp
3. `font-bold` → font-weight: 700 (Bold)
4. `tracking-[0.15em]` → letter-spacing: 0.15em
5. `uppercase`
6. `font-label`
7. `px-1` → horizontal padding: 4dp

**[22] `<div>`**

1. `bg-[#1E3020]` → background: #1E3020
2. `rounded-2xl` → corner-radius: 24dp
3. `p-1` → padding: 4dp
4. `flex`
5. `items-center`
6. `h-14` → height: 56dp

### <!-- Segment: System (Selected) -->

**[23] `<button>` — "System"**

1. `flex-1`
2. `h-full` → height: 100%
3. `flex`
4. `items-center`
5. `justify-center`
6. `rounded-lg` → corner-radius: 16dp
7. `bg-[#86E8AB]` → background: #86E8AB
8. `text-[#003919]` → color: #003919
9. `font-bold` → font-weight: 700 (Bold)
10. `text-sm` → font-size: 14sp
11. `transition-all` (motion: transition hint — Entrance/Value family)
12. `duration-300` (motion: transition hint — Entrance/Value family)

### <!-- Segment: Light -->

**[24] `<button>` — "Light"**

1. `flex-1`
2. `h-full` → height: 100%
3. `flex`
4. `items-center`
5. `justify-center`
6. `text-[#A5C0A0]` → color: #A5C0A0
7. `font-medium` → font-weight: 500 (Medium)
8. `text-sm` → font-size: 14sp
9. `transition-all` (motion: transition hint — Entrance/Value family)
10. `duration-300` (motion: transition hint — Entrance/Value family)

### <!-- Segment: Dark -->

**[25] `<button>` — "Dark"**

1. `flex-1`
2. `h-full` → height: 100%
3. `flex`
4. `items-center`
5. `justify-center`
6. `text-[#A5C0A0]` → color: #A5C0A0
7. `font-medium` → font-weight: 500 (Medium)
8. `text-sm` → font-size: 14sp
9. `transition-all` (motion: transition hint — Entrance/Value family)
10. `duration-300` (motion: transition hint — Entrance/Value family)

### <!-- Section 3: About -->

**[26] `<section>`**

1. `space-y-3` → children spaced 12dp vertically

**[27] `<h2>` — "TIME ZONE"**

1. `text-[#A5C0A0]` → color: #A5C0A0
2. `text-xs` → font-size: 12sp
3. `font-bold` → font-weight: 700 (Bold)
4. `tracking-[0.15em]` → letter-spacing: 0.15em
5. `uppercase`
6. `font-label`
7. `px-1` → horizontal padding: 4dp

**[28] `<div>`**

1. `bg-[#141E12]` → background: #141E12
2. `rounded-2xl` → corner-radius: 24dp
3. `border` → border-width: 1dp
4. `border-[#2E4A2C]/30` → border-color: #2E4A2C @ 30%
5. `p-4` → padding: 16dp
6. `flex`
7. `items-center`
8. `justify-between`
9. `cursor-pointer` (motion: web-only — DROP — pointer/hover)
10. `active:bg-white/5` (motion: interaction — DROP — touch press feedback)
11. `transition-colors` (motion: transition hint — Entrance/Value family)

- [29] `<div>` `flex flex-col`
**[30] `<span>` — "Time Zone"**

1. `text-[#E2EEDF]` → color: #E2EEDF
2. `font-bold` → font-weight: 700 (Bold)
3. `font-body`

**[31] `<span>` — "Affects match dates & times"**

1. `text-[#A5C0A0]` → color: #A5C0A0
2. `text-xs` → font-size: 12sp
3. `font-medium` → font-weight: 500 (Medium)

**[32] `<div>`**

1. `flex`
2. `items-center`
3. `gap-1` → gap: 4dp

**[33] `<span>` — "GMT-5 (New York)"**

1. `text-[#A5C0A0]` → color: #A5C0A0
2. `text-sm` → font-size: 14sp
3. `font-medium` → font-weight: 500 (Medium)

**[34] `<span>` — "chevron_right"**

1. `material-symbols-outlined`
2. `text-[#5C7A5A]` → color: #5C7A5A

**[35] `<section>`**

1. `space-y-3` → children spaced 12dp vertically

**[36] `<h2>` — "ABOUT"**

1. `text-[#A5C0A0]` → color: #A5C0A0
2. `text-xs` → font-size: 12sp
3. `font-bold` → font-weight: 700 (Bold)
4. `tracking-[0.15em]` → letter-spacing: 0.15em
5. `uppercase`
6. `font-label`
7. `px-1` → horizontal padding: 4dp

**[37] `<div>`**

1. `bg-[#141E12]` → background: #141E12
2. `rounded-2xl` → corner-radius: 24dp
3. `border` → border-width: 1dp
4. `border-[#2E4A2C]/30` → border-color: #2E4A2C @ 30%
5. `p-6` → padding: 24dp
6. `flex`
7. `flex-col`
8. `items-center`

**[38] `<div>`**

1. `w-14` → width: 56dp
2. `h-14` → height: 56dp
3. `bg-[#1E3020]` → background: #1E3020
4. `rounded-full` → corner-radius: CircleShape
5. `flex`
6. `items-center`
7. `justify-center`
8. `mb-4` → bottom margin: 16dp

**[39] `<span>` — "sports_soccer"**

1. `material-symbols-outlined`
2. `text-[#86E8AB]` → color: #86E8AB
3. `text-3xl` → font-size: 30sp
- _inline style_: `font-variation-settings: 'FILL' 1;`

**[40] `<h3>` — "Kickoff 26"**

1. `text-[#E2EEDF]` → color: #E2EEDF
2. `text-xl` → font-size: 20sp
3. `font-bold` → font-weight: 700 (Bold)
4. `font-headline`
5. `mb-1` → bottom margin: 4dp

**[41] `<p>` — "World Cup 2026"**

1. `text-[#A5C0A0]` → color: #A5C0A0
2. `text-sm` → font-size: 14sp
3. `font-medium` → font-weight: 500 (Medium)
4. `mb-6` → bottom margin: 24dp

**[42] `<div>`**

1. `h-[1px]` → height: 1px
2. `w-full` → width: 100%
3. `bg-[#2E4A2C]/20` → background: #2E4A2C @ 20%
4. `mb-6` → bottom margin: 24dp

**[43] `<div>`**

1. `w-full` → width: 100%
2. `flex`
3. `items-center`
4. `justify-between`

**[44] `<span>` — "Version"**

1. `text-[#A5C0A0]` → color: #A5C0A0
2. `text-sm` → font-size: 14sp
3. `font-medium` → font-weight: 500 (Medium)

**[45] `<span>` — "1.0.0"**

1. `text-[#E2EEDF]` → color: #E2EEDF
2. `text-sm` → font-size: 14sp
3. `font-bold` → font-weight: 700 (Bold)

### <!-- Decorative Visual: Stadium Crowd Abstract -->

**[46] `<div>`**

1. `relative`
2. `w-full` → width: 100%
3. `h-32` → height: 128dp
4. `rounded-2xl` → corner-radius: 24dp
5. `overflow-hidden`
6. `mt-8` → top margin: 32dp
7. `opacity-40` → opacity: 0.4
8. `group`

**[47] `<div>`**

1. `absolute` (positioning: absolute — Compose: Box overlay or BottomBar slot)
2. `inset-0` → inset: 0dp
3. `bg-gradient-to-t`
4. `from-[#0A1209]`
5. `to-transparent`
6. `z-10` (z-index — Compose has no z-index; layering is order-based)

**[48] `<img>`**

1. `w-full` → width: 100%
2. `h-full` → height: 100%
3. `object-cover`
4. `group-hover:scale-110` (motion: web-only — DROP — pointer/hover)
5. `transition-transform` (motion: transition hint — Entrance/Value family)
6. `duration-700` (motion: transition hint — Entrance/Value family)

### <!-- Legal Links -->

**[49] `<div>`**

1. `flex`
2. `flex-wrap`
3. `justify-center`
4. `gap-6` → gap: 24dp
5. `pt-4` → top padding: 16dp

**[50] `<a>` — "Privacy Policy"**

1. `text-[#A5C0A0]` → color: #A5C0A0
2. `text-xs` → font-size: 12sp
3. `font-medium` → font-weight: 500 (Medium)
4. `hover:text-[#86E8AB]` (motion: web-only — DROP — pointer/hover)
5. `transition-colors` (motion: transition hint — Entrance/Value family)

**[51] `<a>` — "Terms of Service"**

1. `text-[#A5C0A0]` → color: #A5C0A0
2. `text-xs` → font-size: 12sp
3. `font-medium` → font-weight: 500 (Medium)
4. `hover:text-[#86E8AB]` (motion: web-only — DROP — pointer/hover)
5. `transition-colors` (motion: transition hint — Entrance/Value family)

**[52] `<a>` — "Licenses"**

1. `text-[#A5C0A0]` → color: #A5C0A0
2. `text-xs` → font-size: 12sp
3. `font-medium` → font-weight: 500 (Medium)
4. `hover:text-[#86E8AB]` (motion: web-only — DROP — pointer/hover)
5. `transition-colors` (motion: transition hint — Entrance/Value family)

---
**Total elements**: 52 | **Visual**: 50 | **Layout-only**: 2 | **Total classes**: 267 | **Auto-converted**: 160 (59%)

