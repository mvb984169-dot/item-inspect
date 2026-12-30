# Item Inspect (Minecraft 26.3, Fabric, client side)

Hold anything and press R to inspect it. Rebind in Options > Controls.

## Build on GitHub (nothing to install)
1. Unzip this. Sign in at github.com and create a new repository.
2. Click "uploading an existing file", drag in `src`, `build.gradle` and `settings.gradle`, then commit.
3. Click Add file > Create new file, name it `.github/workflows/build.yml`,
   paste in the contents of that file from the zip, then commit.
4. Open the Actions tab and wait for the run to get a green tick.
5. Open the run, download `item-inspect-jar` and unzip it.

The `.github` folder may be hidden on your computer; turn on "show hidden files".

## Install
Install Fabric Loader for 26.3, then put Fabric API (26.3) and this jar in your `mods` folder.

## Notes
- Not compiled or tested yet. If the build or game errors, send me the error text.
- Animations are original, not copied from Valorant. Edit them in Animations.java.
- Attacking, using or switching item type cancels the inspect.
