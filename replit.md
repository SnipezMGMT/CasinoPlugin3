# SnipezCasino

## Overview
SnipezCasino is a premium Minecraft server plugin (Paper/Spigot) that brings a complete casino experience to Minecraft servers. The plugin features Slots, Roulette, Blackjack, Baccarat, Keno, and player-vs-player Coinflip with stunning chest-based GUIs, exciting side bets, Vault economy integration, and realistic game mechanics. All games are accessed through an intuitive /casino menu system.

**Current Status**: Version 1.1.3 - Enhanced GUI Update! Interactive visual interfaces for Slots and Roulette, improved Keno number selection display, and professional red-themed casino menu.

## Project Details
- **Version**: 1.1.3
- **Plugin Name**: SnipezCasino
- **Minecraft API**: Paper 1.20.4
- **Java Version**: 19 (GraalVM)
- **Build Tool**: Apache Maven
- **Dependencies**: Paper API, VaultAPI

## Project Structure
```
src/main/java/com/aidean/casinoplugin/
├── CasinoPlugin.java       # Main plugin class with Vault integration
├── CasinoCommand.java      # Casino menu command handler
├── Card.java               # Card representation (suits, ranks, values)
├── CardItem.java           # Visual card items for GUI display
├── Deck.java               # Deck management with shuffle and draw
├── Blackjack.java          # Complete Blackjack game logic with side bets
├── Baccarat.java           # Complete Baccarat game logic with side bets
├── Slots.java              # Slot machine with symbol matching
├── Roulette.java           # Roulette wheel with multiple bet types
├── Keno.java               # Keno lottery-style number matching
├── Coinflip.java           # Single coinflip game instance
├── CoinflipManager.java    # Manages player-to-player challenges
└── GUIManager.java         # Advanced GUI system with all game menus

src/main/resources/
└── plugin.yml              # Plugin configuration
```

## Features

### Casino Menu
- Stunning main menu accessible via `/casino`
- Professional GUI design with all 6 games
- Each game shows best payouts and features
- Unified betting interface for all games
- Easy navigation between games

**Commands:**
- `/casino` - Open the casino menu (only command needed!)

### Slots
- Classic 3-reel slot machine
- Symbol matching with cascading animations
- Multiple payout tiers based on symbols
- Diamond jackpot pays 10x
- Pair wins for partial matches

**How to Play:**
1. Open `/casino` and click on Slots
2. Choose your bet amount
3. Watch the reels spin!

**Payouts:**
- 3 Diamonds: 10x
- 3 Emeralds: 7x
- 3 Gold: 5x
- 3 Iron: 3x
- 3 Redstone: 2x
- 3 Coal: 1.5x
- Any Pair: 1.5x

### Roulette
- European-style roulette (0-36)
- Multiple bet types: numbers, colors, ranges
- Visual wheel spin animation
- Inside and outside bets supported

**How to Play:**
1. Open `/casino` and click on Roulette
2. Choose your bet amount
3. Select bet type (Red, Black, Even, Odd, Low, High, or specific number)
4. Watch the wheel spin!

**Bet Types:**
- Specific Number (0-36): 35:1
- Red/Black: 1:1
- Even/Odd: 1:1
- Low (1-18): 1:1
- High (19-36): 1:1

### Blackjack
- Interactive chest-based GUI with visual card display
- Hit, Stand, and Double Down options
- Realistic card dealing and hand calculations
- Automatic Ace value adjustment (11 or 1)
- Dealer AI that follows standard casino rules (stands on 17+)
- Blackjack pays 2.5:1, regular wins pay 2:1
- Push (tie) returns the bet

**Side Bets:**
- **Perfect Pairs** (bet on your first 2 cards being a pair)
  - Perfect Pair (same suit): 25:1
  - Colored Pair (same color): 12:1
  - Mixed Pair (different colors): 6:1
- **21+3** (bet on your 2 cards + dealer's up card)
  - Suited Trips: 100:1
  - Straight Flush: 40:1
  - Three of a Kind: 30:1
  - Straight: 10:1
  - Flush: 5:1

**How to Play:**
1. Open `/casino` and click on Blackjack
2. Choose your bet amount
3. Optionally add side bets via the betting menu
4. Play your hand with Hit/Stand/Double Down

### Baccarat
- Interactive chest-based GUI with visual card display
- Bet on Player, Banker, or Tie
- Complete third-card drawing rules implementation
- Realistic payouts: Player 1:1, Banker 0.95:1, Tie 8:1
- Automated game flow with timed reveals
- Proper baccarat scoring (modulo 10)

**Side Bets:**
- **Dragon Bonus** (bet on winning by a large margin)
  - Natural 9 with 4+ margin: 30:1
  - Natural win: 10:1
  - 9 point margin: 30:1
  - 8 point margin: 10:1
  - 7 point margin: 6:1
  - 6 point margin: 4:1
  - 5 point margin: 2:1
  - 4 point margin: 1:1
- **Perfect Pairs** (for both Player and Banker hands)
  - Perfect Pair (same suit): 25:1
  - Colored Pair (same color): 12:1
  - Mixed Pair (different colors): 6:1

**How to Play:**
1. Open `/casino` and click on Baccarat
2. Choose your bet amount
3. Select Player, Banker, or Tie
4. Optionally add side bets
5. Watch the automated game play out

### Keno
- Lottery-style number matching game
- Pick 1-10 numbers from 1-80
- 20 numbers drawn each game
- More matches = bigger payouts
- Highest payout: 250x for 10 matches

**How to Play:**
1. Open `/casino` and click on Keno
2. Choose your bet amount
3. Select your lucky numbers (up to 10)
4. Watch the draw and see how many you matched!

**Payouts:**
- 10 matches: 250x
- 9 matches: 100x
- 8 matches: 50x
- 7 matches: 25x
- 6 matches: 10x
- 5 matches: 5x
- 4 matches: 2x
- 3 matches: 1x
- 2 matches: 0.5x

### Coinflip (Multiplayer!)
- Player-to-player betting
- Create challenges for other players
- Heads or tails - 50/50 odds
- Winner takes all
- Server-wide challenge system

**How to Play:**
1. Open `/casino` and click on Coinflip
2. Choose "Create Challenge" and set your bet
3. Other players can see and accept your challenge
4. The coin flips automatically - winner takes double!

**Multiplayer Features:**
- Challenges expire after 60 seconds
- Server-wide broadcast when challenges are created
- View all active challenges in the menu
- Fair 50/50 odds

## Economy Integration
- Full Vault economy support
- Balance checking before all bets
- Automatic win/loss processing
- Detailed profit/loss reporting for every game
- Real-time balance updates

## Building the Plugin
The plugin JAR can be built using Maven:
```bash
mvn clean package
```

The compiled JAR will be located at `target/SnipezCasino-1.1.3.jar`

## Installation on Minecraft Server
1. Install Vault plugin on your server
2. Install an economy plugin (e.g., EssentialsX)
3. Build the plugin JAR file
4. Copy `target/SnipezCasino-1.1.3.jar` to your Minecraft server's `plugins` folder
5. Restart your Minecraft server
6. The plugin will load and connect to Vault economy

## Usage
Simply type `/casino` to access all games! The intuitive GUI system handles everything:
- Betting amounts can be selected from preset options or custom typed amounts
- Side bets are configured through dedicated menus before each game
- All games provide clear instructions and payout information
- Real-time balance tracking shown throughout gameplay

## Development Notes
- Requires Vault and an economy plugin
- Uses Paper API 1.20.4 features
- GUI uses inventory click events and chat input for custom amounts
- Game state managed per-player
- Coinflip uses server-wide manager for multiplayer support
- Compatible with Java 19+
- All games use fair random number generation

## Recent Changes
- 2025-10-31: Version 1.1.3 - ENHANCED GUI UPDATE
  - **VISUAL IMPROVEMENTS:**
    - Casino menu now displays "SNIPEZ CASINO" in bold red for premium branding
    - Slots now has interactive chest-based GUI showing spinning reels in real-time
    - Visual slot machine displays all 3 reels with actual material items (Diamond, Emerald, Gold, Iron, Redstone, Coal)
    - Roulette number selection now uses clickable GUI instead of chat input
    - Interactive number wheel with red, black, and green (0) color-coded buttons
    - Keno selected numbers display in bright green (LIME_WOOL) for easy visibility
  - **GAMEPLAY ENHANCEMENTS:**
    - Slots machine GUI updates every second as each reel lands
    - Players can see their bet amount and game status in GUI title bars
    - Roulette numbers 0-36 displayed in color-matched GUI (red/black/green)
    - All number selection now done through intuitive click interfaces
  - **TECHNICAL:**
    - Slots class now accepts GUIManager parameter for GUI integration
    - Added openSlotsGUI() and updateSlotsGUI() methods to GUIManager
    - Added openRouletteNumberSelection() for visual number picker
    - Added handleRouletteNumberClick() for GUI interaction
    - Removed chat-based input requirement for roulette number selection
    - Build compiles successfully to SnipezCasino-1.1.3.jar (62KB)

- 2025-10-31: Version 1.1.2 - MAJOR FEATURE UPDATE
  - **NEW GAMES:**
    - Added Slots with 6 symbol types and jackpot system
    - Added Roulette with full European wheel (0-36) and multiple bet types
    - Added Keno with pick-10 lottery-style gameplay
    - Added Coinflip with player-vs-player multiplayer betting
  - **IMPROVED SYSTEM:**
    - Removed individual game commands (/blackjack, /baccarat)
    - All games now accessible through `/casino` menu only
    - Unified betting interface with GUI-based amount selection
    - Side bets now configured through interactive menus instead of command parameters
    - Chat input for custom bet amounts
    - Enhanced casino menu with all 6 games displayed
  - **MULTIPLAYER:**
    - Coinflip challenge system allows server-wide player-vs-player betting
    - CoinflipManager handles challenge creation, acceptance, and expiration
    - Real-time challenge updates across the server
  - **TECHNICAL:**
    - Refactored GUIManager to handle all game flows
    - Added CoinflipManager for multiplayer game state
    - Removed BlackjackCommand and BaccaratCommand classes
    - Updated plugin.yml to single /casino command
    - All features tested and working correctly
    - Build compiles 13 source files successfully

- 2025-10-31: Version 1.1 - Initial Implementation
  - Implemented full Blackjack game with dealer AI
  - Implemented full Baccarat game with third-card rules
  - Added interactive GUI system for player actions
  - Integrated Vault economy for betting system
  - Added command handlers for both games
  - Created Card and Deck system for realistic gameplay
  - Added Perfect Pairs and 21+3 side bets for Blackjack
  - Added Dragon Bonus and Perfect Pairs side bets for Baccarat

- 2025-10-31: Initial Replit environment setup
  - Configured build system for Java 19 compatibility
  - Updated Paper API to 1.20.4 for compatibility
