package il.ac.tau.cs.software1.inventory;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

	private static final int INITIAL_CAPACITY = 100;

	private Collectible[] objects;
	private int numStored;

	public NaiveInventory() {
		objects = new Collectible[INITIAL_CAPACITY];
		numStored = 0;
	}

	@Override
	public void collect(Collectible collectible) {
		if (numStored == objects.length) {
			Collectible[] temp = objects;
			objects = new Collectible[2*numStored];
			for (int i = 0; i<numStored; i++) {
				objects[i] = temp[i];
			}
		}
		objects[numStored] = collectible;
		numStored++;
	}

	@Override
	public float getTotalWeight() {
		float totalWeight = 0.0f;
		for (int i = 0; i<numStored; i++) {
			totalWeight += objects[i].getWeight();
		}
		return totalWeight;
	}

	@Override
	public int getCurrentCount() {
		return numStored;
	}

	// Returns the array of Collectibles that is stored in the field of this class
	public Collectible[] getCollArr() {
		return objects;
	}
}
