public class Main {
    public static void main(String[] args) {
        RestaurantOrder order = new RestaurantOrder();
        order.addItem(new Pizza("Margherita", 8.5));
        order.addItem(new Pasta("Carbonara", 9.0));
        order.addItem(new Drink("Cola", 2.5));

        System.out.println("Receipt");
        ReceiptPrinterVisitor printer = new ReceiptPrinterVisitor();
        order.applyVisitor(printer);

        PriceCalculatorVisitor calculator = new PriceCalculatorVisitor();
        order.applyVisitor(calculator);
        System.out.println("Total: $" + calculator.getTotal());
    }
}
