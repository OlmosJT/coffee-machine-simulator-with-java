package machine.action;

import machine.model.CoffeeType;
import machine.CoffeeMachine;
import machine.ui.UserInterface;

public class BuyHandler implements ActionHandler {
  @Override
  public boolean handle(CoffeeMachine machine, UserInterface ui) {
    if(machine.needsCleaning()){
      ui.print("I need cleaning!");
      return true;
    }

    String choice = ui.ask("What do you want to buy? " +
        "1 - espresso, 2 - latte, 3 - cappuccino, back - to main menu:");

    if ("back".equals(choice)) return true;

    CoffeeType coffee = switch (choice) {
      case "1" -> CoffeeType.ESPRESSO;
      case "2" -> CoffeeType.LATTE;
      case "3" -> CoffeeType.CAPPUCCINO;
      default -> null;
    };

    if (coffee != null) {
      if (machine.getInventory().canMake(coffee)) {
        machine.getInventory().makeCoffee(coffee);
        ui.print("I have enough resources, making you a coffee!");
      } else {
        String missing = machine.getInventory().missingResource(coffee);
        ui.print("Sorry, not enough " + missing + "!");
      }
    }
    return true;
  }
}
