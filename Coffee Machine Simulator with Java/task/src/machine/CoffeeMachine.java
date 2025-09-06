package machine;

import machine.action.*;
import machine.model.Inventory;
import machine.model.Money;
import machine.model.Resources;
import machine.ui.ConsoleUI;
import machine.ui.UserInterface;

import java.util.Map;

public class CoffeeMachine {
  private final Inventory inventory;
  private final Map<String, ActionHandler> handlers;
  private static final int CLEAN_THRESHOLD = 10;

  public CoffeeMachine(Inventory inventory) {
    this.inventory = inventory;
    this.handlers = Map.of(
        "buy", new BuyHandler(),
        "fill", new FillHandler(),
        "take", new TakeHandler(),
        "remaining", new RemainingHandler(),
        "clean", new CleaningHandler(),
        "exit", new ExitHandler()
    );
  }

  public void start(UserInterface ui) {
    boolean running = true;
    while (running) {
      if (needsCleaning()) {
        ui.print("I need cleaning!");
      }

      String action = ui.ask("\nWrite action (buy, fill, take, clean, remaining, exit):");
      ActionHandler handler = handlers.get(action);
      if (handler != null) {
        running = handler.handle(this, ui);
      } else {
        ui.print("Unknown command!");
      }
    }
  }

  public void runOnce(UserInterface ui) {
    inventory.print(ui);
    String action = ui.ask("\nWrite action (buy, fill, take):");
    ActionHandler handler = handlers.get(action);
    if (handler != null) {
      boolean running = handler.handle(this, ui);
      inventory.print(ui);
    } else {
      ui.print("Unknown command!");
    }
  }

  public Inventory getInventory() {
    return inventory;
  }

  public static void main(String[] args) {
    Resources startResources = new Resources(400, 540, 120, 9);
    Money startMoney = new Money(550);
    Inventory inventory = new Inventory(startResources, startMoney);

    CoffeeMachine machine = new CoffeeMachine(inventory);
    machine.start(new ConsoleUI());
  }

  public boolean needsCleaning() {
    return this.inventory.getCoffeesMadeSinceClean() >= CLEAN_THRESHOLD;
  }

  public void clean() {
    inventory.resetCoffeesMadeSinceClean();
  }
}

