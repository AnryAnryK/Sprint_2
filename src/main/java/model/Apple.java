package model;

import static model.constants.Colour.COLOR_RED;
import static model.constants.Discount.DISCOUNT_FOR_APPLE_COLOR_RED;

public class Apple extends Food {

	public String colour;

	public Apple(int amount, double price, String colour) {
		super(amount, price, true);
		this.colour = colour;
	}

	@Override
	public Double getDiscount() {
		if (colour.equals(COLOR_RED)) {
		 return DISCOUNT_FOR_APPLE_COLOR_RED;}
	else  {return (double) 0.0;}
}
}