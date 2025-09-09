package service;

import model.Food;

import static model.constants.Discount.DISCOUNT_FOR_APPLE_COLOR_RED;

public class ShoppingCart extends Food {
	public Food[] food;

	public ShoppingCart(int amount, double price, boolean isVegetarian, Food[] food) {
		super(amount, price, isVegetarian);
		this.food = food;
	}


	public double getFoodSummFromShoppingCartWithoutDiscount(int amount, double price) {
		double summ = getAmount() * getPrice();
		return summ;
	}


	public double getFoodSummFromShoppingCartWithDiscount(int amount, double price) {
		Double summ = (getAmount() * getPrice()) * (DISCOUNT_FOR_APPLE_COLOR_RED / 100);
		return summ;
	}


	public double getVeganFoodSummFromShoppingCartWithoutDiscount(boolean isVegetarian, int amount, double price) {
		this.isVegetarian();
		Double summ = getAmount() * getPrice();
		return summ;
	}
}
