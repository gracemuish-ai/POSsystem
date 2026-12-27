
package possystem;

import java.util.ArrayList;

public class cart {

    ArrayList<Cartitem> items;

    public cart() {
        items = new ArrayList<>();
    }

    public void addItem(Cartitem item) {
        items.add(item);
    }

    public double getTotal() {

        double total = 0;

        for (Cartitem item : items) {
            total = total + item.getSubtotal();
        }

        return total;
    }
}
    
    
