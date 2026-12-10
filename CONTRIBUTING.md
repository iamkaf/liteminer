# Contributing to Liteminer

Bug reports and pull requests are welcome. For anything bigger than a bug fix, open an issue first so we can agree on the approach before you write it.

## Before you open a pull request

- Run the tests. Liteminer's TeaKit suite plays the game for real, so it catches what a build can't. Run it on at least one node your change touches, and say which ones in the pull request:

  ```bash
  just test-check 26.4-fabric
  ```

  Nodes are named `<version>-<loader>`; `just list-nodes` lists them. The suite takes a few minutes per node.

- A fix belongs on every Minecraft version Liteminer supports, not just the one you play on. Most code lives in `common/` and builds for every version. See the README for building.
- If you change behavior, add or update a test in `test/teakit/` that shows it.
- Keep the pull request about one thing.

## Things to know

- Minecraft 1.21.11 through 26.1.2 ship Liteminer 3, which keeps Forge Config API Port so existing addons keep working. Their config classes, entrypoints, and metadata live in `liteminer3/`.
- `com.iamkaf.liteminer.api` is the public addon API. Don't break it; addons depend on it.
- Only edit `en_us.json`. Other languages come from translators.
- Leave version numbers and `changelog.md` alone. They're updated at release time.
