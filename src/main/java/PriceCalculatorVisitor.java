public class PriceCalculatorVisitor implements MenuItemVisitor {
    private double total = 0.0;

    @Override
    public void visit(Pizza pizza) {
        total += pizza.getPrice();
    }

    @Override
    public void visit(Pasta pasta) {
        total += pasta.getPrice();
    }

    @Override
    public void visit(Drink drink) {
        total += drink.getPrice();
    }

    public double getTotal() {
        return total;
    }
}
