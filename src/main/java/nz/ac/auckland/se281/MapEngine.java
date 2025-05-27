package nz.ac.auckland.se281;

import java.util.ArrayList;
import java.util.List;

/** This class is the main entry point. */
public class MapEngine {
  private ArrayList<Country> countryLists = new ArrayList<Country>();
  private String userInput;
  private Graph<String> graph = new Graph<String>();

  public MapEngine() {
    // add other code here if you want
    loadMap(); // keep this method invocation
  }

  /** invoked one time only when constructing the MapEngine class. */
  private void loadMap() {

    List<String> countries = Utils.readCountries();
    List<String> adjacencies = Utils.readAdjacencies();

    for (String country : countries) {
      String countryList[] = country.split(",");
      Country countryAdd = new Country(countryList[0], countryList[1], countryList[2]);
      graph.addNode(countryList[0].trim());
      countryLists.add(countryAdd);
    }
    for (Country c : countryLists) {
      System.out.println(c);
    }

    for (String adj : adjacencies) {
      String[] adjCountries = adj.split(",");
      String node1 = adjCountries[0];
      for (int i = 1; i < adjCountries.length; i++) {
        String node2 = adjCountries[i];
        graph.addEdge(node1, node2);
      }
    }
    graph.printGraph();
  }

  /** this method is invoked when the user run the command info-country. */
  public void showInfoCountry() {
    MessageCli.INSERT_COUNTRY.printMessage();
    userInput = Utils.scanner.nextLine();
    String userInputEdited = Utils.capitalizeFirstLetterOfEachWord(userInput);
    boolean countryDoesExist = graph.countryExist(userInputEdited);

    if (countryDoesExist) {
      MessageCli.COUNTRY_INFO.printMessage(userInputEdited);
    } else {
      MessageCli.INVALID_COUNTRY.printMessage();
    }
  }

  /** this method is invoked when the user run the command route. */
  public void showRoute() {}
}
