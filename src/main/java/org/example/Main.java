package org.example;

import model.Apple;
import model.Food;
import model.Meat;
import model.constants.Colour;
import service.ShoppingCart;


public class Main {
	public static void main(String[] args) {
		Food meat = new Meat(5, 100);
		Food appleRed = new Apple(10, 50, Colour.COLOR_RED);
		Food appleGreen = new Apple(8, 60, Colour.COLOR_GREEN);

		Food[] food = {meat, appleRed, appleGreen};

		ShoppingCart shoppingCart = new ShoppingCart(food);

		System.out.println("Получить общую сумму товаров в корзине без скидки: " + shoppingCart.getFoodSummFromShoppingCartWithoutDiscount());
		System.out.println("Получить общую сумму товаров в корзине со скидкой 60%: " + shoppingCart.getFoodSummFromShoppingCartWithDiscount());
		System.out.println("Получить общую сумму всех вегетарианских продуктов в корзине без скидки: " + shoppingCart.getVeganFoodSummFromShoppingCartWithoutDiscount());
	}
}
