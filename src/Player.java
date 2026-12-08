/**
 * Represents the player in the game.
 *
 * Student Notes: 
 * - Stores the player's name, level, and selected game theme. 
 * - Uses private instance variables to demonstrate encapsulation. 
 * - Uses a constructor to initialize player attributes. 
 * - Uses getter and setter methods to access and modify player data. 
 * - Tracks experience points and completed missions. 
 * - Uses conditional logic to prevent invalid XP values. 
 * - Automatically updates the player's level based on earned XP.
 * - Calculates the remaining XP needed to advance to the next level.
 */

public class Player {

	private String name;
	private int level;
	private GameMode gameMode;
	private int missionsCompleted;
	private int experiencePoints;

	/**
	 * Creates a player with a name and default starting values.
	 *
	 * @param name the player's name
	 */
	public Player(String name) {
		this.name = name;
		this.level = 1;
		this.gameMode = null;
		this.missionsCompleted = 0;
		this.experiencePoints = 0;
	}

	public String getName() {
		return name;
	}

	public int getLevel() {
		return level;
	}

	public GameMode getGameMode() {
		return gameMode;
	}

	public int getMissionsCompleted() {
		return missionsCompleted;
	}

	public int getExperiencePoints() {
		return experiencePoints;
	}
	// Calculate the remaining XP needed to reach the next level
	public int getRemainingXP() {
		return (level * 100) - experiencePoints;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setLevel(int level) {
		this.level = level;
	}

	public void setGameMode(GameMode gameMode) {
		this.gameMode = gameMode;
	}

	// Create a Method to Track Completed Missions
	public void incrementMissionsCompleted() {
		missionsCompleted++;
	}

	// Create a Method to Award Experience Points
	public void addExperiencePoints(int xp) {
		if (xp > 0) {
			experiencePoints += xp;

			// Increase the player's level for every 100 XP earned
			level = 1 + (experiencePoints / 100);
		}
	}
}
