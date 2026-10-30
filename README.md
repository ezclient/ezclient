<p align="center">
  <img src="docs/banner.png" alt="ezclient" width="600" />
</p>

<p align="center">
  <b>A Minecraft launcher and PvP client for 17 versions, from classic 1.8.9 PvP to 26.3.</b><br/>
  Similar to Lunar Client or Badlion: built-in HUD mods, zoom, cosmetics, your own cape and a launcher that sets up everything for you.
</p>

<p align="center">
  <img src="docs/screenshots/launcher-home.jpg" alt="ezclient launcher" width="820" />
</p>

---

## How to use ezclient

ezclient is **self-hosted**: there is no central ezclient server, no account and no official download.
You build it yourself and decide who uses it, for example you and your friends.

| What you want | What to do | Time |
|---|---|---|
| **Just try it** (singleplayer, test accounts) | [Quick start](#quick-start-test-on-your-pc) | ~10 min |
| **Your own ezclient** with real Minecraft accounts and cosmetics your friends can see | [Tutorial 1](#tutorial-1-set-up-microsoft-login) (Microsoft app), [Tutorial 2](#tutorial-2-run-your-own-cosmetics-server-cloudflare-free) (cosmetics server), [Tutorial 3](#tutorial-3-build-the-installer) (installer) | ~1 h plus waiting for Mojang |

Cosmetics are shared between everyone who uses the **same** cosmetics server. Without a server, the launcher and the
client mod work normally, just without cosmetics.

**Requirements:** Windows 10 or 11 · [Node.js](https://nodejs.org) 22 or newer (LTS) · internet access.
Java and Minecraft are downloaded automatically.

---

## Contents

- [Features](#features)
- [Screenshots](#screenshots)
- [Supported versions](#supported-versions)
- [Quick start (test on your PC)](#quick-start-test-on-your-pc)
- [Tutorial 1: Set up Microsoft login](#tutorial-1-set-up-microsoft-login)
- [Tutorial 2: Run your own cosmetics server (Cloudflare, free)](#tutorial-2-run-your-own-cosmetics-server-cloudflare-free)
- [Tutorial 3: Build the installer](#tutorial-3-build-the-installer)
- [Cosmetics](#cosmetics)
- [Languages](#languages)
- [Branding](#branding)
- [For developers](#for-developers)
- [Fair play and legal](#fair-play-and-legal)
- [License](#license)

---

## Features

| Part | Folder | What it does |
|---|---|---|
| **Launcher** | `launcher/` | Installs Minecraft, Java and Fabric automatically · server list with live player counts and one-click join · mods, resource packs and shaders from Modrinth (categories, sorting, Iris check) · 96 cosmetics with a 3D preview · upload your own cape (with editor) · news · Microsoft login · works offline after the first start · 6 languages |
| **Client mod** | `mod/` (1.14.4 – 26.3) and `mod-legacy/` (1.8.9 – 1.13.2) | Custom main menu and loading screen · ezclient menu (**Right Shift**) with HUD editor, mod cards and cosmetics wardrobe · 20 modules · zoom (**C**) · Discord status |
| **Cosmetics server** | `backend/` | Stores who wears what, accepts custom capes and serves 3D models, textures, thumbnails and news. You run your own, for free on Cloudflare. |
| **Branding** | `branding/` | Original logos plus a script that renders every size |

**Modules:** FPS · CPS · Ping · Coordinates · Clock · Server address · Memory · Keystrokes · Armor status · Potion effects ·
Toggle sprint · Combo counter · Reach display · Speed · Compass · Item counter · Crosshair · Zoom · Discord status · Cosmetics.
Every HUD module can be dragged anywhere (it snaps to edges). Right-click a module to change its settings.

---

## Screenshots

### Launcher

<table>
  <tr>
    <td><img src="docs/screenshots/launcher-cosmetics.jpg" alt="Cosmetics in the launcher" /></td>
    <td><img src="docs/screenshots/launcher-mods.jpg" alt="Mods from Modrinth" /></td>
  </tr>
  <tr>
    <td align="center">Cosmetics with a 3D preview and your own cape</td>
    <td align="center">Mods, resource packs and shaders from Modrinth</td>
  </tr>
  <tr>
    <td><img src="docs/screenshots/launcher-servers.jpg" alt="Server list" /></td>
    <td><img src="docs/screenshots/launcher-home.jpg" alt="Home" /></td>
  </tr>
  <tr>
    <td align="center">Server list with live player counts</td>
    <td align="center">Home: pick a version and play</td>
  </tr>
</table>

### In game

<table>
  <tr>
    <td><img src="docs/screenshots/game-menu.jpg" alt="ezclient menu" /></td>
    <td><img src="docs/screenshots/game-mods.jpg" alt="Mod cards" /></td>
  </tr>
  <tr>
    <td align="center">Right Shift: HUD editor</td>
    <td align="center">All modules as cards</td>
  </tr>
  <tr>
    <td><img src="docs/screenshots/game-wardrobe.jpg" alt="Cosmetics wardrobe" /></td>
    <td><img src="docs/screenshots/game-cosmetics.jpg" alt="Crown and custom cape" /></td>
  </tr>
  <tr>
    <td align="center">Cosmetics wardrobe in game</td>
    <td align="center">Crown plus an uploaded custom cape</td>
  </tr>
  <tr>
    <td><img src="docs/screenshots/game-title.jpg" alt="Main menu" /></td>
    <td><img src="docs/screenshots/game-1.8.9.jpg" alt="1.8.9" /></td>
  </tr>
  <tr>
    <td align="center">Custom main menu</td>
    <td align="center">Same features on 1.8.9</td>
  </tr>
</table>

---

## Supported versions

The launcher only lists versions where **everything** works (HUD, menus, zoom, cosmetics, custom cape):

| Version | Built from | Note |
|---|---|---|
| **26.3**, **26.2**, **26.1.2** | `mod/` (Fabric) | current releases |
| **1.21.11**, **1.20.6**, **1.19.4**, **1.18.2**, **1.17.1** | `mod/` (Fabric) | |
| **1.16.5**, **1.15.2**, **1.14.4** | `mod/` (Fabric) | the launcher starts these with Java 17 instead of Java 8 (the mod needs it, works fine) |
| **1.13.2**, **1.12.2**, **1.11.2**, **1.10.2**, **1.9.4**, **1.8.9** | `mod-legacy/` (Legacy Fabric) | separate code for the old engine, but it looks the same |

---

## Quick start (test on your PC)

Download this repository (**Code → Download ZIP**, then unpack it) or clone it. You need [Node.js](https://nodejs.org) (LTS).

1. Double-click **`start-backend.bat`**. This starts a test cosmetics server on your PC. Keep the window open.
2. Double-click **`start-launcher.bat`**. The first start builds the mod and installs everything, which takes a few minutes.
3. Click **Sign in** (top right) and create an **offline account**. Offline accounts only exist in this test mode.
4. Pick a version and press **LAUNCH**.

In game:
- **Right Shift** opens the ezclient menu: drag modules with the mouse, right-click a module for its settings,
  "Mods" shows all modules as cards and "Cosmetics" opens the wardrobe (try on, wear, upload your own cape).
- Hold **C** to zoom. The mouse wheel changes the zoom level.
- Change keys under Options → Controls → category "ezclient".

> The finished launcher (installer) only accepts real Microsoft accounts. For that, follow
> [Tutorial 1](#tutorial-1-set-up-microsoft-login).

---

## Tutorial 1: Set up Microsoft login

Every launcher (Lunar, Badlion, Prism …) has its own app registered with Microsoft. Without one, nobody can sign in
with a real Minecraft account in the finished launcher. The code is ready; it only needs an **Application (client) ID**.

> **Privacy:** Whatever you enter at Microsoft (name, phone, card for verification) is only seen by Microsoft.
> Players only see the app name "ezclient". Tip: use a separate Microsoft account just for the project.

### Step 1: Get a directory (only if Azure shows a warning)

Open <https://portal.azure.com/#view/Microsoft_AAD_RegisteredApps/ApplicationsListBlade>.
If you see the warning *"The ability to create applications outside of a directory has been deprecated"*,
your account has no directory yet. Click **"sign up for Azure"** in the warning (or go to <https://azure.microsoft.com/free>)
and create the free Azure account. It asks for a phone number and a card to confirm you are a real person.
Registering an app costs nothing. Afterwards, open the link above again; the warning is gone.

### Step 2: Register the app

1. On the **App registrations** page, click **+ New registration**.
2. Fill in:
   - **Name:** `ezclient`. The name must not contain Minecraft, Mojang, Microsoft or Xbox.
   - **Supported account types:** **Personal Microsoft accounts only**.
   - **Redirect URI:** platform **Public client/native (mobile & desktop)**, value
     `https://login.microsoftonline.com/common/oauth2/nativeclient`
3. Click **Register**.
4. In the left menu, open **Authentication**, set **Allow public client flows** to **Yes** and click **Save**.
5. Open **Overview** and copy two values:
   - **Application (client) ID**: goes into the launcher.
   - **Directory (tenant) ID**: only needed for the Mojang form.

### Step 3: Ask Mojang to approve the app

New apps are blocked by Minecraft until Mojang approves them. Fill in the form at <https://aka.ms/mce-reviewappid>
**once**. It asks for:

- the **Application (client) ID** and the **Directory (tenant) ID** from step 2,
- the **email address** of the Microsoft account you used in Azure,
- a short description. You can use this:

> ezclient is a free Minecraft: Java Edition launcher and PvP client (similar to Lunar Client or Badlion). Players sign
> in with their own Microsoft account so the launcher can start the official game, which is always downloaded directly
> from Mojang's servers and never redistributed. Sign-in uses the standard OAuth 2.0 authorization code flow with PKCE as
> a public desktop client (scopes: XboxLive.signin offline_access). Tokens are stored only on the player's PC, encrypted
> by the operating system, and are never sent to our servers. Our cosmetics server identifies players through the
> standard Mojang session server join/hasJoined handshake. The client only adds fair-play features (HUD, zoom,
> cosmetics) and no cheats.

Reviews can take a week or longer. Do not submit the form several times.

### Step 4: Put the ID into the launcher

Open `launcher/src/main/constants.ts` and enter the Application (client) ID:

```ts
export const MS_CLIENT_ID = process.env.EZCLIENT_MS_CLIENT_ID ?? 'your-application-client-id';
```

The ID is not secret; every launcher ships its own. To test without changing the file, set the environment variable
`EZCLIENT_MS_CLIENT_ID` instead. Then build a new installer ([Tutorial 3](#tutorial-3-build-the-installer)).

### Troubleshooting

| Message in the launcher | Cause / fix |
|---|---|
| *Microsoft sign-in is not set up yet (Azure client ID missing)* | `MS_CLIENT_ID` is empty (step 4). |
| *Mojang has not approved the ezclient Azure app yet* | The Microsoft part works; Mojang has not approved the app yet (step 3). It works without any change once they do. |
| *Microsoft sign-in failed: AADSTS70002 …* | **Allow public client flows** is not set to Yes (step 2.4). |
| *This Microsoft account has no Xbox profile yet* | The player must sign in once on minecraft.net. |
| *This Microsoft account does not own Minecraft: Java Edition* | The player needs to buy Minecraft: Java Edition. |

### How sign-in works (for the curious)

The Minecraft login token never leaves the player's PC. To prove who they are to the cosmetics server, the launcher
joins Mojang's session server with a random ID from our server, just like joining a normal Minecraft server.
Our server then asks Mojang who joined with that ID (`hasJoined`) and issues its own 30-day session, which the game
also receives. Sessions are only stored as a SHA-256 hash.

---

## Tutorial 2: Run your own cosmetics server (Cloudflare, free)

The cosmetics server stores who wears what. Everyone who wants cosmetics runs their own: `backend/` runs as a
**Cloudflare Worker**, free, with HTTPS, without your own server or domain. A Cloudflare account only needs an
email address. Players see each other's cosmetics when they use the same server.

### One-time setup

1. Create an account at <https://dash.cloudflare.com/sign-up> and confirm your email.
2. In the dashboard, open **Workers & Pages** and choose your **workers.dev subdomain**, for example `ezclient`.
   It becomes part of the public server address, so don't use your real name.
3. In the `backend` folder, run:
   ```
   npm install
   npx wrangler login
   npx wrangler d1 create ezclient
   npx wrangler kv namespace create CAPES
   ```
   `wrangler login` opens your browser; click **Allow**. The last two commands print IDs. Put them into
   `backend/wrangler.jsonc` (`database_id` and `id`, replacing `local`).
4. Run `npm run deploy`. The server now runs at `https://api.<your-subdomain>.workers.dev`.
5. Tell the launcher about it, in one of two ways:
   - **In the launcher:** Settings → **Cosmetics server** → paste the address. Every player can do this, also with
     an installer someone else built.
   - **As the default for your installer:** put the address into `launcher/src/main/constants.ts` and build a new
     installer. Then your players don't have to enter anything.
     ```ts
     export const API_URL = 'https://api.<your-subdomain>.workers.dev';
     ```

### Updating

After changing cosmetics, `backend/news.json` or the server code, run `npm run deploy` in the `backend` folder.

### Good to know

- The online server has **no test mode**: only real Microsoft accounts can change cosmetics.
- The free plan allows 100,000 requests per day. Models, textures and thumbnails don't count. That is plenty to start
  with (roughly a few hundred players per day). Above that, Workers Paid costs $5 per month.
- Data: who wears what and the sessions are stored in a Cloudflare D1 database (`backend/migrations/`); custom capes are
  stored in Cloudflare KV.
- Test locally: `start-backend.bat` (or `npm run dev` in `backend`) starts the same server at `http://127.0.0.1:8777`,
  with test mode enabled.

---

## Tutorial 3: Build the installer

1. Fill in `MS_CLIENT_ID` (tutorial 1) and, if you like, `API_URL` (tutorial 2) in `launcher/src/main/constants.ts`.
2. Build the mod for all 17 versions: double-click **`build-mod.bat`**. It downloads its own JDK into `.tools/`.
3. Build the installer:
   ```
   cd launcher
   npm install
   npm run dist
   ```
   The installer is created in `launcher/release/` (for example `ezclient Setup 0.2.0.exe`).
4. Give the `.exe` to your players. If your copy of the project is on GitHub, you can publish it there:
   **Releases → Draft a new release**, create a tag (for example `v0.2.0`), attach the `.exe` and click
   **Publish release**.

> Windows SmartScreen warns about unsigned programs ("Windows protected your PC" → "More info" → "Run anyway").
> A code-signing certificate removes that warning.

---

## Cosmetics

There are **96 cosmetics**: 43 capes (19 in HD), 20 hats, 8 face, 8 back, 10 wings and 7 pets, each with a rarity
(common, rare, epic, legendary). They are **data driven**: the server delivers a 3D model (JSON) and a texture,
so new cosmetics need **no mod update**.

- **Launcher:** open **Cosmetics**. Hover a card to try it on in the 3D preview, click to wear it.
- **In game:** Right Shift → **Cosmetics**, the same wardrobe.
- All ezclient players see your cosmetics. Hats hide under helmets, wings and backpacks hide under elytra.
- Wings flap, the halo floats and spins, pets bob; the animations are described in the model.

### Add new cosmetics

`backend/tools/generate-cosmetics.mjs` creates all models, textures and the catalog
(`node tools/generate-cosmetics.mjs` in `backend`). Then render the thumbnails (`npm run thumbnails` in `launcher`)
and run `npm run deploy` in `backend`. You can also add files by hand:

| File | Content |
|---|---|
| `backend/cosmetics.json` | Catalog: `id`, `type` (`cape`, `hat`, `face`, `back`, `wings`, `pet`), `rarity`, names per language |
| `backend/models/<id>.json` | 3D model; the format is described at the top of `mod/src/main/java/eu/ezclient/cosmetics/CosmeticModel.java` |
| `backend/textures/<capes\|hats\|face\|back\|wings\|pets>/<id>.png` | Texture (capes may be HD, e.g. 256×128) |
| `backend/thumbnails/<id>.png` | Thumbnail (created by `npm run thumbnails`) |

### Custom capes

Every player can upload **any image as a cape**:

- **Launcher:** Cosmetics → Capes → **Upload cape** → choose an image (PNG, JPG, WebP, GIF). The editor offers
  fill / fit / stretch, a background color and the inside of the cape, with a live 3D preview. Logos with a
  transparent background are fitted automatically.
- **In game:** Right Shift → Cosmetics → **Upload cape** (file picker), or drag a PNG/JPG into the game window.
- Ready-made cape files (64×32, HD and OptiFine format) are used as they are.

**Remove an inappropriate cape** (in the `backend` folder, after `npx wrangler login`):

```
npm run capes                          downloads all custom capes into backend/data/capes/ to look at
npm run capes -- remove <file name>    removes that cape (file name without .png) for every player immediately
```

---

## Languages

Launcher and mod are available in **English (default), German, French, Spanish, Turkish and Russian**.

- **Launcher:** Settings → Language. New game folders start in the same language.
- **Mod:** follows the game language (Minecraft Options → Language).

| Where | File |
|---|---|
| Launcher | `launcher/src/shared/i18n/<language>.ts` (`en.ts` is the template; the build fails if a text is missing in another language) |
| Mod | `mod/lang/translations.mjs`, then run `node mod/lang/translations.mjs` |

---

## Branding

The original logos live in `branding/source/`. `branding/resize.ps1` creates every size for the launcher, the mod,
the installer and GitHub:

```
powershell -ExecutionPolicy Bypass -File branding\resize.ps1
```

New logos: replace the files in `branding/source/` (same names) and run the script again.
`docs/github-avatar.png` is the picture for a GitHub profile or organization.

---

## For developers

| Task | Command |
|---|---|
| Build the mod for all versions (downloads JDK 25 into `.tools/`) | `build-mod.bat` |
| Build one version | `cd mod && gradlew build -Pmc=1.21.11` or `cd mod-legacy && gradlew build -Pmc=1.12.2` |
| Start the launcher | `cd launcher && npm start` |
| Test a version without the UI | `cd launcher && npm run build && node scripts/test-launch.cjs 26.3` |
| Launcher screenshots | `EZCLIENT_SCREENSHOTS=<folder>` (+ `EZCLIENT_TEST_LANG=de`, `EZCLIENT_TEST_PLAY=26.3`, `EZCLIENT_TEST_CAPE=<image>`) |
| In-game screenshots | `EZ_SHOTS=<folder>` (+ `QUICKPLAY=<world>`, `EZ_CAPE=<image>`) with `test-launch.cjs` |
| Cosmetics server on your PC (test mode, `http://127.0.0.1:8777`) | `start-backend.bat` or `cd backend && npm run dev` |
| Update the online cosmetics server | `cd backend && npm run deploy` |
| Regenerate cosmetics and thumbnails | `cd backend && node tools/generate-cosmetics.mjs`, then `cd launcher && npm run thumbnails` |

### Multi-version build

`mod/` and `mod-legacy/` are each **one** source tree for many versions. Differences between versions live in comment
blocks (`//#if MC >= 1.20 … //#else … //#endif`, resolved by `gradle/preprocessor.gradle`) or as plain renames in
`versions/<version>.renames`. Per-version settings (Fabric API or Yarn/Legacy Fabric API, Java) are in
`versions/<version>.properties`. Version differences are bundled in a few classes: `compat/Mc`, `ui/Draw` and
`ui/screen/EzScreen` in `mod/` (plus a `GuiGraphics` replacement for versions before 1.20), and `Ez` and `Events`
in `mod-legacy/`.

**Add a new version** (e.g. 26.4): create `mod/versions/26.4.properties`, run `build-mod.bat` and fix errors with
`//#if` blocks. The launcher lists the version automatically once `launcher/client-mods/<version>` exists.

### Project layout

```
launcher/src/core/      install and start (Mojang, Java, Fabric, Modrinth), plain Node
launcher/src/main/      Electron main process: window, accounts, settings, game start, skins
launcher/src/renderer/  UI (HTML/CSS/TypeScript, 3D preview with three.js)
launcher/src/shared/    shared types and translations
gradle/preprocessor.gradle  version preprocessor (//#if blocks) for mod/ and mod-legacy/
mod/versions/           settings and renames per Minecraft version (1.14.4 – 26.3)
mod-legacy/             the same mod for 1.8.9 – 1.13.2 (Legacy Fabric, Java 8), with its own versions/
mod/src/main/java/eu/ezclient/
  compat/               bridge to Minecraft functions that differ between versions
  module/               modules (HUD, zoom, Discord, cosmetics) and settings
  ui/                   drawing helpers, ezclient menu, mod cards, main menu
  cosmetics/            load cosmetics and draw 3D models on players
  discord/              Discord Rich Presence
  mixin/                hooks into Minecraft
backend/                cosmetics server (Cloudflare Worker: src/worker.mjs, database: migrations/) and cosmetics generator
branding/               original logos and the resize script
docs/                   banner, icons and the screenshots in this README
```

---

## Fair play and legal

- **No cheats.** Servers like Hypixel only allow mods without an unfair advantage (HUD, zoom, FPS, cosmetics, like
  Lunar). ezclient only contains such features.
- Minecraft files are always downloaded directly from Mojang and never redistributed.
- ezclient is not an official Minecraft product. It is not approved by or associated with Mojang or Microsoft.
  "Minecraft" must not be part of the product name (Mojang brand guidelines).
- Font: [Inter](https://rsms.me/inter/) (SIL Open Font License; the license is next to the font files).

---

## License

The source code is released under the [MIT License](LICENSE): you may use, change and share it, also in your own
projects, as long as the license text stays included.

The **ezclient name and logos** (`branding/`, the logo images in `docs/`, `launcher/assets/` and the mod's
`textures/gui/`) are not part of that license. If you publish a modified version, please give it your own name
and logo so players don't confuse it with ezclient.

Third-party parts keep their own licenses: the Inter font (SIL Open Font License 1.1), and the libraries the
launcher installs from npm. Fabric, Fabric API, Legacy Fabric, Minecraft and the optional mods from Modrinth
(Sodium, Lithium, FerriteCore, Mod Menu …) are downloaded by the launcher from their official sources and are not
part of this repository.

## Contributing

Bug reports and pull requests are welcome, see [CONTRIBUTING.md](CONTRIBUTING.md). Security problems: please use
the private report described in [SECURITY.md](SECURITY.md).
