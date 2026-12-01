/**
 * Represents a mission or quest in the game.
 *
 * Student Notes:
 * - Stores the mission title, completion status, and XP reward.
 * - Uses private instance variables to demonstrate encapsulation.
 * - Uses a constructor to initialize mission attributes.
 * - Uses getter methods to retrieve mission information.
 * - Uses a boolean variable to track mission completion.
 * - Uses completeMission() to update the mission's state.
 */
public class Mission {

    private String title;
    private boolean completed;
    private int experienceReward;

    public Mission(String title, int experienceReward) {
        this.title = title;
        this.completed = false;
        this.experienceReward = experienceReward;
    }

    public String getTitle() {
        return title;
    }

    public boolean isCompleted() {
        return completed;
    }
    
    public int getExperienceReward() {
    	return experienceReward;
    }

    public void completeMission() {
        completed = true;
    }
}
