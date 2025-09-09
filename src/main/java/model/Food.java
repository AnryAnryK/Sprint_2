package model;


public abstract class Food implements Discountable {
	protected int amount;
	protected double price;
	protected boolean isVegetarian;

	public int getAmount() {
		return amount;
	}

	public void setAmount(int amount) {
		this.amount = amount;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public boolean isVegetarian() {
		return isVegetarian;
	}

	public void setVegetarian(boolean vegetarian) {
		isVegetarian = vegetarian;
	}

	public Food(int amount, double price, boolean isVegetarian) {
		this.amount = amount;
		this.price = price;
		this.isVegetarian = isVegetarian;
	}

	@Override
	public double getDiscount() {
		return 0;
	}
}

