package service;

import model.Discountable;
import model.Food;

public class ShoppingCart {

    private final Food[] items;

    public ShoppingCart(Food[] items) {
        if(items==null){
            this.items = new Food[0];
        } else {
            this.items = items;
        }
    }

    public int getTotalPriceWithoutDiscount() {
        int total = 0;

        for (int i = 0; i < items.length; i++) {
            if (items[i] != null) {
                total = total + items[i].getPrice() * items[i].getAmount();
            }
        }

        return total;
    }

    public int getTotalPriceWithDiscount() {
        int total = 0;

        for (int i = 0; i < items.length; i++) {
            if (items[i] != null) {
                int line = items[i].getPrice() * items[i].getAmount();
                int discount = items[i].getDiscount(); // всегда доступно

                line = line * (100 - discount) / 100;
                total = total + line;
            }
        }

        return total;
    }

    public int getVegetarianTotalWithoutDiscount() {
        int total = 0;

        for (int i = 0; i < items.length; i++) {
            if (items[i] != null) {
                if (items[i].isVegetarian()) {
                    total = total + items[i].getPrice() * items[i].getAmount();
                }
            }
        }

        return total;
    }

}
