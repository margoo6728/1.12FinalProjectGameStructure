/**
 * Defines the available themes for the final project.
 * 
 * Student Notes:
 * - Uses an enum to define the available game themes.
 * - Stores a display name for each game theme.
 * - Uses a constructor to initialize each display name.
 * - Uses getDisplayName() to return the selected theme's name.
 * - Supports theme selection and theme-specific mission logic.
 */

public enum GameMode {
    FANTASY_DUNGEON("Fantasy Dungeon"),
    CYBER_HACKER("Cyber Hacker"),
    SPACE_EXPLORER("Space Explorer");

    private final String displayName;

    GameMode(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
