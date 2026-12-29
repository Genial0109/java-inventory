package shop;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.Test;

class InventoryTest {
    @Test
    void itemAtReorderLevelIsLow() {
        Inventory inv = new Inventory();
        inv.add("tea", 5, 5);
        inv.add("rice", 20, 5);
        assertEquals(List.of("tea"), inv.lowStock());
    }
}
