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


		ShoppingCart shoppingCartMeat = new ShoppingCart(5, 100, false, food);

		ShoppingCart shoppingVegeterianAppleRed = new ShoppingCart(10, 50, true, food);

		ShoppingCart shoppingVegeterianAppleGreen = new ShoppingCart(8, 60, true, food);

		System.out.println("=========================================================================================");
		System.out.println("Получить общую сумму товаров в корзине без скидки: " + (shoppingCartMeat.getFoodSummFromShoppingCartWithoutDiscount(5, 100) + (shoppingVegeterianAppleRed.getFoodSummFromShoppingCartWithoutDiscount(10, 50) + (shoppingVegeterianAppleGreen.getFoodSummFromShoppingCartWithoutDiscount(8, 60)))));

		System.out.println("=========================================================================================");
		System.out.println("Получить общую сумму товаров в корзине со скидкой 60%: " + (shoppingCartMeat.getFoodSummFromShoppingCartWithDiscount(5, 100) + (shoppingVegeterianAppleRed.getFoodSummFromShoppingCartWithDiscount(10, 50) + (shoppingVegeterianAppleGreen.getFoodSummFromShoppingCartWithDiscount(8, 60)))));

		System.out.println("=========================================================================================");
		System.out.println("Получить общую сумму всех вегетарианских продуктов в корзине без скидки: " + (shoppingVegeterianAppleRed.getVeganFoodSummFromShoppingCartWithoutDiscount((true), 10, 50) + (shoppingVegeterianAppleGreen.getVeganFoodSummFromShoppingCartWithoutDiscount((true), 8, 60))));
		System.out.println("=========================================================================================");
	}
}
