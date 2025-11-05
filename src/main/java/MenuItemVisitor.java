public interface MenuItemVisitor {
    void visit(Pizza pizza);
    void visit(Pasta pasta);
    void visit(Drink drink);
}
