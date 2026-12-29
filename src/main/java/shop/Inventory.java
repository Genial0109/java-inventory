package shop;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/** Stock of each product. An item is "low" when its quantity is at or below its reorder level. */
public class Inventory {
    private final Map<String, Integer> quantity = new HashMap<>();
    private final Map<String, Integer> reorderLevel = new HashMap<>();

    public void add(String sku, int qty, int reorderAt) {
        quantity.merge(sku, qty, Integer::sum);
        reorderLevel.put(sku, reorderAt);
    }

    public void sell(String sku, int qty) {
        int have = quantity.getOrDefault(sku, 0);
        if (qty > have) {
            throw new IllegalArgumentException("only " + have + " of " + sku + " in stock");
        }
        quantity.put(sku, have - qty);
    }

    public List<String> lowStock() {
        return quantity.keySet().stream()
                .filter(sku -> quantity.get(sku) <= reorderLevel.get(sku))
                .sorted()
                .collect(Collectors.toList());
    }
}
