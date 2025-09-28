// You must implement the logic inside these methods.

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class InventoryManager {

    // Task 1: Use a Map to store product SKUs and their stock quantities.
	
	private Map<String, Integer> productStock = new HashMap<>();
    
	public void addProductStock(String sku, int quantity) {
        // TODO: Add the product SKU and its initial stock quantity.
        // If the product already exists, this should INCREASE its stock by the given quantity.
		productStock.put(sku, productStock.getOrDefault(sku, 0) + quantity);
    }

    public int getProductStock(String sku) {
        // TODO: Return the current stock quantity for a specific product SKU.
        // If the product does not exist, return 0.
        return productStock.getOrDefault(sku, 0);
    }

    // Task 2: Use a Set to store the unique names of product categories.
    
    private Set<String> categories = new HashSet<>();
    
    public void addCategory(String categoryName) {
        // TODO: Add a new, unique product category name to the set.
    	categories.add(categoryName);
    }

    public Set<String> getAvailableCategories() {
        // TODO: Return the set of all unique product categories.
        return new HashSet<>(categories);
    }

    // Task 3: Use a List to maintain a chronological log of sales.
    
    private List<String> salesHistory = new ArrayList<>();
    
    public void recordSale(String sku) {
        // TODO: Add the SKU of a sold product to the sales history log.
        // This list should maintain the order of sales as they happen.
    	salesHistory.add(sku);
    }

    public List<String> getSalesHistory() {
        // TODO: Return the complete list of sales transactions.
    	return new ArrayList<>(salesHistory);
    }
}
