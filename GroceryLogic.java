package console;

public class GroceryLogic {

    private GroceryItem[] cart = new GroceryItem[50];
    private int count = 0;

    // Add Item
    public void addItem(GroceryItem item) {
        cart[count++] = item;
    }

    // Remove Item
    public boolean removeItem(String name) {
        for (int i = 0; i < count; i++) {
            if (cart[i].getItemName().equalsIgnoreCase(name)) {
                for (int j = i; j < count - 1; j++) {
                    cart[j] = cart[j + 1];
                }
                count--;
                return true;
            }
        }
        return false;
    }

    // Show Items
    public void showItems() {
        if (count == 0) {
            System.out.println("Cart is Empty!");
            return;
        }

        System.out.println("Item\tQty\tPrice\tTotal");
        for (int i = 0; i < count; i++) {
            GroceryItem g = cart[i];
            System.out.println(
                g.getItemName() + "\t" +
                g.getQuantity() + "\t" +
                g.getPrice() + "\t" +
                g.getTotal()
            );
        }
    }

    // Calculate Bill
    public double calculateTotal() {
        double total = 0;
        for (int i = 0; i < count; i++) {
            total += cart[i].getTotal();
        }
        return total;
    }

    // Clear Cart
    public void clearCart() {
        count = 0;
    }

    public boolean isEmpty() {
        return count == 0;
    }
}
