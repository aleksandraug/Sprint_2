import model.Apple;
import model.Food;
import model.Meat;
import model.constants.Colour;
import service.ShoppingCart;


public class Main {
    public static void main(String[] args) {
        Food meat = new Meat(5, 100);
        Food redApples = new Apple(10, 50, Colour.RED);
        Food greenApples = new Apple(8, 60, Colour.GREEN);

        Food[] items = {meat, redApples, greenApples};
        ShoppingCart cart = new ShoppingCart(items);

        String message = String.format("Общая сумма без скидки: %d", cart.getTotalPriceWithoutDiscount());
        System.out.println(message);
        System.out.printf("Общая сумма со скидкой: %d%n", cart.getTotalPriceWithDiscount());
        System.out.printf("Сумма вегетарианских без скидки: %d%n", cart.getVegetarianTotalWithoutDiscount());

    }
}