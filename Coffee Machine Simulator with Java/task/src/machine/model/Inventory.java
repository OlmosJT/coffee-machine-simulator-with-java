package machine.model;

import machine.ui.UserInterface;

public class Inventory {
  private Resources resources;
  private int coffeesMadeSinceClean = 0;
  private final Money money;

  public Inventory(Resources initial, Money money) {
    this.resources = initial;
    this.money = money;
  }

  public boolean canMake(CoffeeType coffee) {
    return resources.hasEnough(coffee.requiredResources());
  }

  public String missingResource(CoffeeType coffee) {
    return resources.getMissingResources(coffee.requiredResources());
  }

  public void makeCoffee(CoffeeType coffee) {
    if (!canMake(coffee)) {
      throw new IllegalStateException("Not enough resources!");
    }
    resources = resources.subtract(coffee.requiredResources());
    money.add(coffee.price());
    coffeesMadeSinceClean++;
  }

  public void resetCoffeesMadeSinceClean() {
    coffeesMadeSinceClean = 0;
  }

  public void addResources(Resources extra) {
    resources = resources.add(extra);
  }

  public void takeMoney(UserInterface ui) {
    int cash = money.takeAll();
    ui.print("I gave you $" + cash);
  }

  public void print(UserInterface ui) {
    ui.print("\nThe coffee machine has:");
    ui.print(resources.water() + " ml of water");
    ui.print(resources.milk() + " ml of milk");
    ui.print(resources.beans() + " g of coffee beans");
    ui.print(resources.cups() + " disposable cups");
    ui.print("$" + money.getAmount() + " of money");
  }

  public int getCoffeesMadeSinceClean() {
    return coffeesMadeSinceClean;
  }
}
