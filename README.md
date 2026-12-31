# DupeGuard | Anti-Duplication Protection

A lightweight experimental anti-dupe protection plugin for Minecraft Java servers, built with the Paper API.

![Platform](https://img.shields.io/badge/Platform-Minecraft%20Java-green)
![Language](https://img.shields.io/badge/Language-Java-blue)
![API](https://img.shields.io/badge/API-Paper-orange)
![License](https://img.shields.io/badge/License-MIT-yellow)
![Status](https://img.shields.io/badge/Status-Experimental-orange)

## Overview

DupeGuard is an experimental Minecraft server plugin designed to detect suspicious item stacks and provide basic protection against certain inventory-related duplication issues.

The plugin includes inventory checks, console logging and staff notifications to help server administrators monitor unusual item behavior.

## Features

- **Inventory Protection** – Checks selected inventory interactions.
- **Item Stack Detection** – Detects item stacks exceeding their normal maximum stack size.
- **Pickup Protection** – Checks suspicious item stacks when players pick them up.
- **Staff Notifications** – Alerts administrators about detected suspicious stacks.
- **Console Logging** – Records suspicious activity.
- **Configurable Settings** – Enable or disable individual checks.

## Commands

| Command | Description |
|---|---|
| `/dupeguard status` | Displays the current protection settings. |
| `/dupeguard reload` | Reloads the plugin configuration. |

## Permissions

| Permission | Description | Default |
|---|---|---|
| `dupeguard.admin` | Allows access to admin commands and staff alerts. | OP |

## Requirements

- Minecraft Java Edition
- Paper 1.21.4
- Java 21

## Installation

1. Download the plugin JAR from the Releases section when available.
2. Place the JAR into your server's `plugins` folder.
3. Restart your server.
4. Configure the plugin in `plugins/DupeGuard/config.yml`.

## Configuration

DupeGuard provides configurable options for:

- Inventory click checks
- Inventory drag checks
- Item pickup checks
- Console logging
- Staff notifications

## Project Status

**EXPERIMENTAL – UNDER DEVELOPMENT**

DupeGuard is currently an early development project.

The plugin only provides basic safeguards against certain suspicious item-stack situations. It does not prevent every duplication exploit.

Bugs, compatibility issues and incomplete features may occur.

Use it on a private test server first. Always maintain regular server backups.

## Compatibility

Currently developed for Paper 1.21.4 with Java 21.

Compatibility with other server versions has not been confirmed.

## Contributing

Bug reports, suggestions and improvements are welcome.

Feel free to open an issue or submit a pull request.

## License

This project is licensed under the MIT License. See the `LICENSE` file for details.
