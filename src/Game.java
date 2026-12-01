/**
 * Controls the main game flow and menu system.
 *
 * Student Notes:
 * - Handles the main menu and user selections.
 * - Uses a while loop to keep the game running until the user exits.
 * - Uses a switch statement to execute the selected menu option.
 * - Manages player creation, theme selection, and player information.
 * - Uses an ArrayList<Item> to store and display inventory items.
 * - Uses an ArrayList<Character> to store multiple character types.
 * - Allows users to create and display Warrior, Hacker, and Explorer objects.
 * - Demonstrates polymorphism by executing overridden performAction() methods.
 * - Uses separate methods to organize game functionality.
 * - This class will continue to expand throughout the project.
 * - Creates and manages theme-specific Mission objects.
 * - Stores mission completion status and experience rewards through individual Mission objects.
 * - Uses conditional statements to validate player and theme selections.
 * - Uses a switch statement to select theme-specific missions.
 * - Prevents duplicate mission completion and XP rewards.
 * - Updates player experience points, level, and mission progress.
 * - Displays mission results and updated player statistics.
 */

import java.util.Scanner;
import java.util.ArrayList;

public class Game {

    private Scanner input;
    private Player player;
    private boolean running;
    private ArrayList<Item> inventory;
    private ArrayList<Character> party;
    private Mission fantasyMission;
    private Mission cyberMission;
    private Mission spaceMission;
    
    /**
     * Constructs the game and prepares required resources.
     */
    public Game() {
        input = new Scanner(System.in);
        running = true;
        inventory = new ArrayList<>();
        party = new ArrayList<>();
        
        fantasyMission = new Mission("Slay the ferocious dragon", 50);
        cyberMission = new Mission("Trace the phantom hacker", 50);
        spaceMission = new Mission("Explore the abandoned space station", 50);
    }

    /**
     * Starts the game loop.
     */
    public void start() {
        Utils.printHeader("Welcome to the Java EPIC Final Project");

        while (running) {
            displayMenu();
            int choice = Utils.readInt(input, "Enter your choice: ");

            switch (choice) {
                case 1:
                    createPlayer();
                    break;
                case 2:
                    chooseGameMode();
                    break;
                case 3:
                    viewPlayer();
                    break;
                case 4:
                    startMission();
                    break;
                case 5:
                	addInventoryItem();
                	break;
                case 6:
                	viewInventory();
                	break;
                case 7:
                    addCharacter();
                    break;
                case 8:
                    viewCharacters();
                    break;
                case 9:
                    performCharacterActions();
                    break;
                case 10:
                    exitGame();
                    break;
                default:
                    System.out.println("Invalid choice. Please select a valid menu option.");
            }
        }

        input.close();
    }

    /**
     * Displays the main menu.
     */
    private void displayMenu() {
    	System.out.println("Please select an option from the menu below:");
        System.out.println();
        System.out.println("========== MAIN MENU ==========");
        System.out.println("1. Create Player");
        System.out.println("2. Choose Game Theme");
        System.out.println("3. View Player");
        System.out.println("4. Start Mission");
        System.out.println("5. Add Inventory Item");
        System.out.println("6. View Inventory");
        System.out.println("7. Add Character");
        System.out.println("8. View Characters");
        System.out.println("9. Perform Character Actions");
        System.out.println("10. Exit");
        System.out.println("================================");
    }

    /**
     * Creates a player if one does not already exist.
     */
    private void createPlayer() {
        if (player != null) {
            System.out.println("A player has already been created.");
            return;
        }

        String name = Utils.readNonEmptyString(input, "Enter your player name: ");
        player = new Player(name);

        System.out.println("Player created successfully.");
        System.out.println("Welcome, " + player.getName() + "!");
    }

    /**
     * Allows the user to choose a theme for the project.
     */
    private void chooseGameMode() {
        if (player == null) {
            System.out.println("Create a player first before choosing a theme.");
            return;
        }

        System.out.println();
        System.out.println("Choose your theme:");
        System.out.println("1. Fantasy Dungeon");
        System.out.println("2. Cyber Hacker");
        System.out.println("3. Space Explorer");

        int choice = Utils.readInt(input, "Enter your theme choice: ");

        switch (choice) {
            case 1:
                player.setGameMode(GameMode.FANTASY_DUNGEON);
                break;
            case 2:
                player.setGameMode(GameMode.CYBER_HACKER);
                break;
            case 3:
                player.setGameMode(GameMode.SPACE_EXPLORER);
                break;
            default:
                System.out.println("Invalid theme choice.");
                return;
        }

        System.out.println("Theme selected: " + player.getGameMode().getDisplayName());
    }

    /**
     * Displays current player information.
     */
    private void viewPlayer() {
        if (player == null) {
            System.out.println("No player has been created yet.");
            return;
        }

        Utils.printHeader("PLAYER INFO");
        System.out.println("Name: " + player.getName());
        System.out.println("Level: " + player.getLevel());
        System.out.println("Missions Completed: " + player.getMissionsCompleted());
        System.out.println("Experience Points: " + player.getExperiencePoints());
        System.out.println("Theme: " + (player.getGameMode() == null
                ? "Not selected"
                : player.getGameMode().getDisplayName()));
    }

    /**
     * Create a Method to Start and Complete Missions
     */
    private void startMission() {
    	if (player == null) {
    		System.out.println("Create a player first.");
    		return;
    	}
    	
    	if (player.getGameMode() == null) {
    		System.out.println("Choose a game theme first.");
    		return;
    	}
    	
    	Mission mission;
    	
    	switch (player.getGameMode()) {
    		
    	case FANTASY_DUNGEON:
    		mission = fantasyMission;
    		break;
    	case CYBER_HACKER:
    		mission = cyberMission;
    		break;
    	case SPACE_EXPLORER:
    		mission = spaceMission;
    		break;
    	default:
    		System.out.println("Invalid game theme.");
    		return;
    	}
    	
    	if (mission.isCompleted()) {
    		System.out.println("You already completed this mission.");
    		return;
    	}
    	
    	Utils.printHeader("START MISSION");
    	
    	System.out.println("Mission: " + mission.getTitle());
    	System.out.println(player.getName() + " has successfully completed the mission!");
    	
    	mission.completeMission();
    	player.incrementMissionsCompleted();
    	player.addExperiencePoints(mission.getExperienceReward());
    	
    	Utils.printHeader("MISSION RESULTS");
    	
    	System.out.println("Mission Completed: " + mission.isCompleted());
    	System.out.println("XP Earned: " + mission.getExperienceReward());
    	System.out.println("Total Experience Points " + player.getExperiencePoints());
    	System.out.println("Missions Completed: " + player.getMissionsCompleted());
    	System.out.println("Current Level: " + player.getLevel());
    }
  

    /**
     * Ends the game loop.
     */
    private void exitGame() {
        System.out.println("Exiting program. Thanks for playing.");
        running = false;
    }
    
    // Create a Method to Add Inventory Items
    private void addInventoryItem()
    {
    	if (player == null)
    	{
    		System.out.println("Create a player first.");
    		return;
    	}
    	
    	Utils.printHeader("ADD INVENTORY ITEM");
    	
    	String name = Utils.readNonEmptyString(input, "Enter item name: ");
    	String description = Utils.readNonEmptyString(input, "Enter item description: ");
    	int quantity = Utils.readInt(input, "Enter item quantity: ");
    	
    	if (quantity <= 0)
    	{
    		System.out.println("Quantity must be greater than zero.");
    		return;
    	}
      		Item item = new Item(name, description, quantity);
    		
    		inventory.add(item);
    		
    		System.out.println("Item added successfully!");
    	}
    
    // Create a Method to Display Inventory Items
    private void viewInventory()
    {
    	Utils.printHeader("INVENTORY");
    	
    	if (inventory.isEmpty())
    	{
    		System.out.println("Your inventory is empty.");
    		return;
    	}
    	
    	for (int i = 0; i < inventory.size(); i++)
    	{
    		System.out.println(inventory.get(i).getSummary());
    	}
    }
    
    // Create a Method to Add Characters
    private void addCharacter() {
    	if (player == null)
    	{
    		System.out.println("Create a player first.");
    		return;
    	}
    	
    	Utils.printHeader("ADD  CHARACTER");
    	
    	System.out.println("1. Warrior");
    	System.out.println("2. Hacker");
    	System.out.println("3. Explorer");
    	
    	int choice = Utils.readInt(input,  "Choose character type: ");
    	
    	if (choice < 1 || choice > 3)
    	{
    		System.out.println("Invalid character type.");
    		return;
    	}
    	
    	String name = Utils.readNonEmptyString(input, "Enter character name: ");
    	int power = Utils.readInt(input,  "Enter character power: ");
   
    
    	Character character;
    	
    	switch (choice)
    	{
    	case 1: 
    		character = new Warrior(name, power);
    		break;
    	case 2:
    		character = new Hacker(name, power);
    		break;
    	case 3:
    		character = new Explorer(name, power);
    		break;
    	default:
    		return;
    }
    
    party.add(character);
    
    System.out.println("Character added successfully!");
    }
    
    // Create a Method to Display Characters
    private void viewCharacters() {
    	Utils.printHeader("CHARACTERS");
    	
    	if (party.isEmpty()) {
    		System.out.println("No characters have been added. ");
    		return;
    	}
    	
    	for (int i = 0; i < party.size(); i++) {
    		System.out.println(party.get(i).getSummary());
    	}
    }
    
    // Create a Method to Perform Character Actions
    private void performCharacterActions() {
    	Utils.printHeader("CHARACTER ACTIONS");
    	
    	if (party.isEmpty()) {
    		System.out.println("No characters have been added.");
    		return;
    	}
    	
    	for (int i = 0; i < party.size(); i++) {
    		party.get(i).performAction();
    	}
    }
}
