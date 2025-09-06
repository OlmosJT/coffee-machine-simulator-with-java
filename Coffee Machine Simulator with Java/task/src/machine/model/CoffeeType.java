package machine.model;

public enum CoffeeType {
  ESPRESSO(new Resources(250, 0, 16, 1), 4),
  LATTE(new Resources(350, 75, 20, 1), 7),
  CAPPUCCINO(new Resources(200, 100, 12, 1), 6);

  private final Resources required;
  private final int price;

  CoffeeType(Resources required, int price) {
    this.required = required;
    this.price = price;
  }

  public Resources requiredResources() {
    return required;
  }

  public int price() {
    return price;
  }
}
