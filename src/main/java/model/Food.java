package model;

public abstract class Food {
    private final int amount;
    private final int price;
    private final boolean isVegetarian;

    protected Food(int amount, int price, boolean isVegetarian) {
        this.amount = amount;
        this.price = price;
        this.isVegetarian = isVegetarian;
    }

    public int getAmount() {
        return amount;
    }

    public int getPrice() {
        return price;
    }

    public boolean isVegetarian() {
        return isVegetarian;
    }

    public int getDiscount() {
        return 0;
    }

}
