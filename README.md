# Demon Girl Pet

A cosmetic RuneLite overlay plugin that adds a draggable demon-girl companion
to the game view.

## Features

- Draws the transparent character art as a RuneLite overlay.
- Starts above the chatbox and can be moved with RuneLite's normal
  <kbd>Alt</kbd>-drag overlay controls.
- Provides settings for visibility, display height, opacity, and a horizontal
  mirror (`Flip on Y axis`).
- Keeps RuneLite's draggable overlay and movable snap squares.
- Can hide with either the chatbox or side panel when the chosen panel closes.
- Uses a 256-pixel companion asset for sharp display from 60–220 pixels, with
  a 110-pixel default height.

## Moving the companion

Hold <kbd>Alt</kbd> in RuneLite, then drag the companion. RuneLite's snap
squares can be used to attach it to a standard overlay position.

## Run locally

RuneLite plugin development requires JDK 11 or newer.

```sh
./gradlew run
```

## Possible future additions

1. Decide whether she should stay as a polished static desktop companion or
   use a small hand-authored animation set.
2. Add optional idle motion, blinking, and click reactions without obscuring
   game controls.
3. Test the chatbox and side-panel visibility switches across fixed,
   resizable, and bottom-line RuneLite layouts.
4. Add the local, versioned pet-pack format described in
   `docs/PET_PACKS.md`, allowing users to install their own transparent pets.
5. Add optional screenshots and more bundled companions.

## License

The plugin code and bundled artwork are distributed under the BSD 2-Clause
License. Copyright 2026 Din0saur5.
