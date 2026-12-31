# DupeGuard

A lightweight Paper plugin that adds basic safeguards and logging for suspicious oversized item stacks.

![Platform](https://img.shields.io/badge/Platform-Minecraft%20Java-green)
![Language](https://img.shields.io/badge/Language-Java-blue)
![API](https://img.shields.io/badge/API-Paper-orange)
![License](https://img.shields.io/badge/License-MIT-yellow)
![Status](https://img.shields.io/badge/Status-Experimental-orange)

## Overview

DupeGuard checks selected inventory interactions for item stacks whose amount exceeds the material's normal maximum stack size. Suspicious interactions are cancelled and can be logged to the console and reported to online staff.

## Features

- Checks inventory click interactions.
- Checks inventory drag interactions.
- Checks item pickups.
- Cancels the checked interaction when an oversized stack is detected.
- Optional console logging and staff notifications.
- Configurable checks in `config.yml`.

## Important limitations

**DupeGuard does not prevent every duplication exploit.** Minecraft duplication bugs can involve server-version-specific behavior, plugin conflicts, crashes, rollback systems or other edge cases. This plugin is an experimental baseline safeguard, not a complete anti-dupe solution or a replacement for regular backups and server updates.

## Requirements

- Minecraft Java server running Paper 1.21.4.
- Java 21.
- Gradle to build from source.

## Build

```bash
gradle build
```

The plugin JAR will be available in `build/libs/`.

## Installation

1. Build the project or download a tested release JAR.
2. Place the JAR in the server's `plugins/` directory.
3. Restart the server.
4. Review `plugins/DupeGuard/config.yml`.

## Commands

| Command | Description |
|---|---|
| `/dupeguard status` | Displays the configured checks. |
| `/dupeguard reload` | Reloads the configuration. |

## Permissions

| Permission | Description | Default |
|---|---|---|
| `dupeguard.admin` | Allows admin commands and staff alerts. | OP |

## Configuration

The generated `config.yml` lets you enable or disable click, drag and pickup checks, console logging and staff notifications.

## Project Status

**EXPERIMENTAL – UNDER DEVELOPMENT**

This project is an early prototype. Test it on a private test server, review console output and check compatibility with your other plugins before considering production use.

## Contributing

Bug reports and pull requests are welcome. Include your Paper build, Java version and relevant server log output.

## License

This project is licensed under the MIT License. See `LICENSE` for details.
