package il.ac.tau.cs.software1.inventory;

import java.util.Arrays;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

	private static final int INITIAL_CAPACITY = 100;
	private Collectible[] collArr;
	private int counter;

	public NaiveInventory() {
		this.collArr = new Collectible[INITIAL_CAPACITY];
		this.counter = 0;
	}

	@Override
	public void collect(Collectible collectible) {
		int length = this.collArr.length;
		if (this.counter == length)
			this.collArr = Arrays.copyOf(this.collArr, 2 * length);
		this.collArr[this.counter] = collectible;
		this.counter++;
	}

	@Override
	public float getTotalWeight() {
		float weight = 0;
		Collectible item;
		for(int i = 0; i < this.collArr.length; i++){
			item = this.collArr[i];
			weight += item.getWeight();
		}
		return weight;
	}

	@Override
	public int getCurrentCount() {
		return this.counter;
	}

	// Returns the array of Collectibles that is stored in the field of this class
	public Collectible[] getCollArr() {
		return this.collArr;
	}
}
