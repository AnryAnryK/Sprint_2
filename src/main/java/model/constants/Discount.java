package model.constants;

import model.Food;

public class Discount extends Food {

	public static final double DISCOUNT_FOR_APPLE_COLOR_RED = 60;

	public Discount(int amount, double price, boolean isVegetarian) {
		super(amount, price, isVegetarian);

	}

	@Override
	public double getDiscount() {
		return 0;
	}//
}
