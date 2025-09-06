package machine.action;

import machine.CoffeeMachine;
import machine.model.Resources;
import machine.ui.UserInterface;

public class FillHandler implements ActionHandler {
  @Override
  public boolean handle(CoffeeMachine machine, UserInterface ui) {
    int water = Integer.parseInt(ui.ask("Write how many ml of water you want to add:"));
    int milk = Integer.parseInt(ui.ask("Write how many ml of milk you want to add:"));
    int beans = Integer.parseInt(ui.ask("Write how many grams of coffee beans you want to add:"));
    int cups = Integer.parseInt(ui.ask("Write how many disposable cups you want to add:"));
    machine.getInventory().addResources(new Resources(water, milk, beans, cups));
    return true;
  }
}
