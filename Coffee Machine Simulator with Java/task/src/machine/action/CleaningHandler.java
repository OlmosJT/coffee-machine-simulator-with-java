package machine.action;

import machine.CoffeeMachine;
import machine.ui.UserInterface;

public class CleaningHandler implements ActionHandler {
  @Override
  public boolean handle(CoffeeMachine machine, UserInterface ui) {
    machine.clean();
    ui.print("I have been cleaned!");
    return true;
  }
}
