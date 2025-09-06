package machine.action;

import machine.CoffeeMachine;
import machine.ui.UserInterface;

public class TakeHandler implements ActionHandler {
  @Override
  public boolean handle(CoffeeMachine machine, UserInterface ui) {
    machine.getInventory().takeMoney(ui);
    return true;
  }
}
