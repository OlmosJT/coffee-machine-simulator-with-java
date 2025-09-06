package machine.action;

import machine.CoffeeMachine;
import machine.ui.UserInterface;

public class RemainingHandler implements ActionHandler {
  @Override
  public boolean handle(CoffeeMachine machine, UserInterface ui) {
    machine.getInventory().print(ui);
    return true;
  }
}
