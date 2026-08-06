# BedWars1058 Cosmetics Addon 

A feature-rich cosmetics addon for BedWars1058 that adds visual customization options to your BedWars game modes.

## Features

- **Kill Messages** - Customize death messages and kill notifications
- **Victory Dances** - Celebratory animations when winning matches
- **Death Cries** - Audio effects when players are eliminated
- **Final Kill Effects** - Special particle effects for final kills
- **Projectile Trails** - Visual trails for arrows and projectiles
- **Bed Destruction Effects** - Particle animations when beds are destroyed
- **Spray/Graffiti System** - Paint custom sprays around the arena
- **Shopkeeper Skins** - Custom NPC skins for shop keepers
- **Economy Integration** - Full Vault support for purchasing cosmetics
- **PlaceholderAPI Support** - Display cosmetic info in your server's chat and scoreboards

## Requirements

- **Java 21** or higher
- **Spigot 1.8.8** or compatible server version
- **BedWars1058** plugin installed
- **Vault** (for economy integration)
- **Citizens** (for NPC support)
- **PlaceholderAPI** (optional, for placeholder support)

## Installation

1. Download the latest JAR file from the releases page
2. Place it in your server's `plugins` folder
3. Ensure all dependencies are installed
4. Restart your server
5. Configure `config.yml` to your liking

## Configuration

Edit `plugins/BedWars1058-Cosmetics/config.yml` to customize:

- Lobby server mode
- Database settings (MySQL)
- Cosmetic availability
- Pricing for cosmetics

## Commands

- `/cosmetics` - Open the cosmetics menu
- `/gold <player> <amount>` - Set a player's gold balance *(admin only)*

## Support Dependencies

- **BedWars1058** - Main plugin dependency
- **Vault** - Economy support
- **Citizens** - NPC functionality
- **PlaceholderAPI** - Placeholder variables

## Development

Built with:
- **Build Tool**: Gradle
- **Language**: Java 8+ (compiled from Java 21)
- **Database**: MySQL/HikariCP

### Building from Source

```bash
./gradlew build
