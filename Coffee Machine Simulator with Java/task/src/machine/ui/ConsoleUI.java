package machine.ui;

import java.util.Scanner;

public class ConsoleUI implements UserInterface {
  private final Scanner scanner = new Scanner(System.in);

  @Override
  public String ask(String message) {
    System.out.println(message);
    return scanner.nextLine().trim();
  }

  @Override
  public void print(String message) {
    System.out.println(message);
  }
}
