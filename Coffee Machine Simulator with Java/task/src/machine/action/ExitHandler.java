package machine.action;

import machine.CoffeeMachine;
import machine.ui.UserInterface;

public class ExitHandler implements ActionHandler {
  @Override
  public boolean handle(CoffeeMachine machine, UserInterface ui) {
    return false;
  }
}
