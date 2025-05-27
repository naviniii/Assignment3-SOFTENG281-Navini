package nz.ac.auckland.se281;

import java.util.ArrayList;
import java.util.List;

/** This class is the main entry point. */
public class MapEngine {
  private ArrayList<String> countryLists = new ArrayList<String>();
  private String userInput;
  private Graph graph = new Graph();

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
      graph.addNode(countryList[0].trim());
    }

    for (String adj : adjacencies) {
      String[] adjCountries = adj.split(",");
      for (int i = 0; i < adjCountries.length; i++) {
        for (int j = i + 1; j < adjCountries.length; j++) {
          String node1 = adjCountries[i];
          String node2 = adjCountries[j];
          graph.addEdge(node1, node2);
        }
      }
    }
  }

  /** this method is invoked when the user run the command info-country. */
  public void showInfoCountry() {
    MessageCli.INSERT_COUNTRY.printMessage();
    userInput = Utils.scanner.nextLine();
  }

  /** this method is invoked when the user run the command route. */
  public void showRoute() {}
}
