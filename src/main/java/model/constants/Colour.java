package model.constants;

import model.Apple;

public class Colour extends Apple {
	public static final String COLOR_RED = "red";
	public static final String COLOR_GREEN = "green";

	public Colour(String colour, int count, double price) {
		super(count, price, colour);
	}

	@Override
	public double getDiscount() {
		return 0; //
	}
}
