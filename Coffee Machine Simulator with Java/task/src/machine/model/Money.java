package machine.model;

public class Money {
  private int amount;

  public Money(int amount) {
    this.amount = amount;
  }

  public void add(int delta) {
    amount += delta;
  }

  public int takeAll() {
    int cash = amount;
    amount = 0;
    return cash;
  }

  public int getAmount() {
    return amount;
  }
}
