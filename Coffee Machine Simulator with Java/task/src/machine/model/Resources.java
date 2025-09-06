package machine.model;

import java.util.ArrayList;
import java.util.List;

public record Resources(
    int water,
    int milk,
    int beans,
    int cups
) {

  public boolean hasEnough(Resources needed) {
    return water >= needed.water &&
        milk >= needed.milk &&
        beans >= needed.beans &&
        cups >= needed.cups;
  }

  public String getMissingResources(Resources needed) {
    List<String> missingResources = new ArrayList<>();
    if (water < needed.water) missingResources.add("water");
    if (milk < needed.milk) missingResources.add("milk");
    if (beans < needed.beans) missingResources.add("coffee beans");
    if (cups < needed.cups) missingResources.add("cups");
    return String.join(", ", missingResources);
  }

  public Resources subtract(Resources used) {
    return new Resources(
        water - used.water,
        milk - used.milk,
        beans - used.beans,
        cups - used.cups
    );
  }

  public Resources add(Resources extra) {
    return new Resources(
        water + extra.water,
        milk + extra.milk,
        beans + extra.beans,
        cups + extra.cups
    );
  }

}
