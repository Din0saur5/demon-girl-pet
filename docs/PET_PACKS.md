# Pet packs — expansion design

The companion should grow into a local pet-pack system modeled after RuneLite
resource packs. The built-in demon girl remains the default pack, while users
can install or author additional companions without changing Java code.

## Proposed first format

Each pet is a folder containing a manifest and one or more transparent images:

```text
pet-name/
  pet.json
  idle.png
  icon.png                 # optional, for the selector
  blink-01.png             # optional future animation frames
  blink-02.png
```

Example manifest:

```json
{
  "formatVersion": 1,
  "id": "my-pet",
  "displayName": "My Pet",
  "author": "Player name",
  "idleImage": "idle.png",
  "defaultHeight": 220,
  "contentRating": "general"
}
```

## Install flow

1. The user chooses a local pet-pack folder or ZIP in plugin settings.
2. The plugin validates paths, file sizes, image dimensions, transparency, and
   the manifest version before loading anything.
3. Valid packs are copied into a dedicated RuneLite profile folder and become
   available in a `Selected pet` dropdown.
4. Invalid packs are rejected with a useful message; the built-in pet remains
   available as a safe fallback.

The first implementation should stay entirely local. A hosted gallery or
community upload service would require moderation, licensing rules, content
ratings, download integrity checks, and Plugin Hub review of all network use.

## Compatibility goals

- Static PNG pets work first.
- Animation is optional and additive; static packs never become invalid.
- Placement, mirroring, scale, opacity, and visibility behavior belong to the
  plugin and work consistently for every installed pet.
- Manifests use versioned fields so future sprite sheets, click reactions, and
  sound can be added without breaking version 1 packs.
