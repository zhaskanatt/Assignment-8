public class ReceiptPrinterVisitor implements MenuItemVisitor {
    @Override
    public void visit(Pizza pizza) {
        System.out.println("Pizza: " + pizza.getName() + " - $" + pizza.getPrice());
    }

    @Override
    public void visit(Pasta pasta) {
        System.out.println("Pasta: " + pasta.getName() + " - $" + pasta.getPrice());
    }

    @Override
    public void visit(Drink drink) {
        System.out.println("Drink: " + drink.getName() + " - $" + drink.getPrice());
    }
}
