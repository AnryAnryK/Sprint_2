package service;

import model.Food;

import static model.constants.Discount.DISCOUNT_FOR_APPLE_COLOR_RED;

public class ShoppingCart {
	private Food[] food;

	public ShoppingCart(Food[] food) {
		this.food = food;
	}

	public Double getFoodSummFromShoppingCartWithoutDiscount() {
		double allPrice = 0.0;
		for (Food foods : food) {
			allPrice += foods.getAmount() * foods.getPrice();
//			System.out.println("amount: " + foods.getAmount() + "  price: " + foods.getPrice() + "  allPrice: " + allPrice);
		}
		return allPrice;
	}

	public Double getFoodSummFromShoppingCartWithDiscount() {
		double allPrice = 0.0;
		for (Food foods : food) {
			allPrice += (foods.getAmount() * foods.getPrice()) - (((foods.getAmount() * foods.getPrice()) * foods.getDiscount() / 100));
//			System.out.println("amount: " + foods.getAmount() + "  price: " + foods.getPrice() + "  allPrice: " + allPrice);
		}
		return allPrice;
	}

	public Double getVeganFoodSummFromShoppingCartWithoutDiscount() {
		double allPrice = 0.0;
		for (Food foods : food) {
			if (foods.isVegetarian()) {
				allPrice += foods.getAmount() * foods.getPrice();
//				System.out.println("amount: " + foods.getAmount() + "  price: " + foods.getPrice() + "  allPrice: " + allPrice);
			}
		}
		return allPrice;
	}
}