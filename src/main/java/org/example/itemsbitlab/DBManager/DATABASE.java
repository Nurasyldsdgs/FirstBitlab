package org.example.itemsbitlab.DBManager;
import org.example.itemsbitlab.Items.items;
import java.util.ArrayList;
import java.util.List;

public class DATABASE {
    private static final ArrayList<items> list = new ArrayList<>();
    static {
        list.add(new items(1L, "Mac Book Pro", "8 GB RAM 256 GB SSD Intel Core i7", 1199.99));
        list.add(new items(2L, "Mac Book Pro", "16 GB RAM 500 GB SSD Apple M1", 1499.99));
        list.add(new items(3L, "Mac Book Pro", "16 GB RAM 1 TB SSD Apple M1", 1799.99));
        list.add(new items(4L, "ASUS Tuf Gaming", "16 GB RAM 500 GB SSD Intel Core i7", 1299.99));
        list.add(new items(5L, "HP ProBook", "8 GB RAM 500 GB SSD Intel Core i5", 999.99));
        list.add(new items(6L, "Lenovo Legion", "32 GB RAM 512 GB SSD Intel Core i7", 1399.99));
    }
    public static List<items> getItem(){
        return list;
    }
}
