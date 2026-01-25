package model;

import model.constants.Colour;
import model.constants.Discount;

import java.awt.*;

public class Apple extends Food implements Discountable {

    private final String colour;

    public Apple(int count, int price, String color) {
        super(count, price, true);
        this.colour = color;
    }
    public String getColour() {
        return colour;
    }

    @Override
    public int getDiscount() {
        if (Colour.RED.equals(getColour())){
            return Discount.RED_APPLE_PERCENT;
        }else {
            return Discount.NO_DISCOUNT_PERCENT;
        }
    }
}
