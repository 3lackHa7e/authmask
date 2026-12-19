# AuthMask

A lightweight **client-side Fabric mod** for **Minecraft 26.2** that hides your password with `*` while typing server login/register commands and keeps those commands out of your chat history.

**Minecraft Version:** `26.2`  
**Mod Loader:** Fabric  
**Environment:** Client-side only

---

## Features

- **Real-time password masking:** Replaces typed password characters with `*` inside the chat input box (supports plugin-namespaced commands like `/authme:login`).
- **Sends the real command:** Only the visual display is masked—pressing **Enter** sends your actual password to the server as normal.
- **No history leaks:** Blocks authentication commands from being saved into **Up-Arrow** chat history and `.minecraft/command_history.txt`.
- **Client-side only:** Works on any multiplayer server running AuthMe or similar verification plugins without needing server-side installation.

### Masked Commands
`/login`, `/l`, `/log`, `/register`, `/reg`, `/changepassword`, `/changepass`, `/cp`, `/unregister`, `/unreg`, `/pass`, `/password`, `/auth`

*(You can add custom commands in `src/main/java/com/example/authmask/AuthMasker.java`.)*

---

## Installation

1. Install **Fabric Loader** for **Minecraft 26.2**.
2. Download the latest `authmask-*.jar` from the **[Releases](https://github.com/3lackHa7e/authmask/releases)** page.
3. Place the `.jar` file into your `.minecraft/mods/` folder.
4. Launch Minecraft 26.2 and join your server.

---

## Notes & Limitations

- Selecting the chat bar and pressing `Ctrl+C` copies the underlying text—avoid copying from the input line while screen sharing.
- Because Minecraft calculates cursor width using the real characters rather than `*`, the blinking cursor may appear slightly offset on passwords with narrow characters (like `i`, `l`, or `.`).

---

## License

This project is licensed under the **MIT License**.

---

**Made with ❤️ by [3lackHa7e](https://www.google.com/search?q=https://github.com/3lackHa7e)**
