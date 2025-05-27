package nz.ac.auckland.se281;

import java.util.ArrayList;
import java.util.List;

/** This class is the main entry point. */
public class MapEngine {
  private ArrayList<Country> countryLists = new ArrayList<Country>();
  private String userInput;
  private Graph graph = new Graph();
  private String countryName;
  private String continent;
  private String fuel;
  private String neighbours;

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
      // Country countryAdd = new Country(countryList[0], countryList[1], countryList[2]);
      graph.addNode(countryList[0].trim());
      // countryLists.add(countryAdd);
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

    try {
      boolean countryDoesExist = graph.countryExist(userInputEdited);
      if (!countryDoesExist) {
        throw new CountryNotExistException("Country does not exist");
      }

      List<String> country = Utils.readCountries();
      List<String> adjacent = Utils.readAdjacencies();

      for (String count : country) {
        String countryList[] = count.split(",");
        if (countryList[0].contains(userInputEdited)) {
          countryName = countryList[0];
          continent = countryList[1];
          fuel = countryList[2];
        }
      }
      for (String adj : adjacent) {
        String[] adjCountries = adj.split(",");
        if (adjCountries[0].contains(userInputEdited)) {
          neighbours = graph.getNeighbour(userInputEdited);
        }
      }
      Country countryAdd = new Country(countryName, continent, fuel, neighbours);
      System.out.println(countryAdd.toString());
    } catch (CountryNotExistException e) {
      MessageCli.INVALID_COUNTRY.printMessage(userInputEdited);
      showInfoCountry();
    }
  }

  /** this method is invoked when the user run the command route. */
  public void showRoute() {}
}
