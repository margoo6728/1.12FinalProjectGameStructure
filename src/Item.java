/**
 * Represents an inventory item in the game.
 *
 * Student Notes: 
 * - Stores the item's name, description, and quantity. 
 * - Uses  * private instance variables to demonstrate encapsulation. 
 * - Uses a constructor  * to initialize inventory item attributes. 
 * - Uses getter and setter methods to access and modify item data. 
 * - Uses getSummary() to return formatted inventory information.
 */

public class Item {

	// Declare Private Fields
	private String name;
	private String description;
	private int quantity;

	// Create a Constructor for Inventory Items
	public Item(String name, String description, int quantity) {
		this.name = name;
		this.description = description;
		this.quantity = quantity;
	}

	// Create Getter Methods
	public String getName() {
		return name;
	}

	public String getDescription() {
		return description;
	}

	public int getQuantity() {
		return quantity;
	}

	// Create Setter Methods
	public void setName(String name) {
		this.name = name;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	// Create a Method to Return Inventory Summary
	public String getSummary() {
		return "Item: " + name + " | Description: " + description + " | Quantity: " + quantity;
	}
}
