import java.util.ArrayList;
import java.util.List;

public class RestaurantOrder {
    private final List<MenuItem> items = new ArrayList<>();

    public void addItem(MenuItem item) {
        items.add(item);
    }

    public void applyVisitor(MenuItemVisitor visitor) {
        for (MenuItem item : items) {
            item.accept(visitor);
        }
    }
}
    