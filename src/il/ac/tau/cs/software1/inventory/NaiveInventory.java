package il.ac.tau.cs.software1.inventory;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

	private static final int INITIAL_CAPACITY = 100;

	private Collectible[] collectibleArr;
	private int storedItems;

	public NaiveInventory() {
		collectibleArr = new Collectible[INITIAL_CAPACITY];
		storedItems = 0;
	}

	@Override
	public void collect(Collectible collectible) {
		if (collectibleArr.length == storedItems){
			Collectible[] newCollectibleArr = new Collectible[collectibleArr.length * 2];

			for (int i = 0; i < collectibleArr.length; i++) {
				newCollectibleArr[i] = collectibleArr[i];
			}

			this.collectibleArr = newCollectibleArr;
		} 
		collectibleArr[storedItems] = collectible;
		storedItems++;
	}

	@Override
	public float getTotalWeight() {
		float totalWeight = 0;

		for (int i = 0; i < storedItems; i++) {
				totalWeight += collectibleArr[i].getWeight();
		}
		

		return totalWeight;
	}

	@Override
	public int getCurrentCount() {
		return storedItems;
	}

	public Collectible[] getCollArr() {
		return collectibleArr;
	}
}
