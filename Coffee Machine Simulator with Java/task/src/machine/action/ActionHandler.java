package machine.action;

import machine.CoffeeMachine;
import machine.ui.UserInterface;

/**
 * Handles a single action. Return true to continue the main loop or false to stop
 */
public interface ActionHandler {
  boolean handle(CoffeeMachine machine, UserInterface ui);
}
