package nz.ac.auckland.se281;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/** This class is the main entry point. */
public class MapEngine {
  private ArrayList<String> continentsOrder = new ArrayList<String>();
  private String userInput;
  private Graph graph = new Graph();
  private String countryName;
  private String continent;
  private String fuel;
  private String checkerEdited;
  private String sourceCountryEdited;
  private String destinationCountryEdited;
  private String neighbours;
  private boolean sourceExist = false;
  private boolean destinationExist = false;
  private List<String> routeList;
  private Integer fuelCost = 0;
  private String maxFuel;
  private String maxContinent = "";

  public MapEngine() {
    // add other code here if you want
    loadMap(); // keep this method invocation
  }

  /** invoked one time only when constructing the MapEngine class. */
  private void loadMap() {
    // this method will load the map, and assign all the nodes and edges.

    List<String> countries = Utils.readCountries();
    List<String> adjacencies = Utils.readAdjacencies();

    for (String country : countries) {
      String[] countryList = country.split(",");
      graph.addNode(countryList[0].trim());
    }

    for (String adj : adjacencies) {
      String[] adjCountries = adj.split(",");
      String node1 = adjCountries[0];
      for (int i = 1; i < adjCountries.length; i++) {
        String node2 = adjCountries[i];
        graph.addEdge(node1, node2);
      }
    }
  }

  /** this method is invoked when the user run the command info-country. */
  public void showInfoCountry() {
    MessageCli.INSERT_COUNTRY.printMessage();
    userInput = Utils.scanner.nextLine();
    String userInputEdited = Utils.capitalizeFirstLetterOfEachWord(userInput);

    try {
      boolean countryDoesExist = graph.countryExist(userInputEdited);
      if (!countryDoesExist) {
        // if the country doesn't exist, throw a new exception.
        throw new CountryNotExistException("Country does not exist");
      }

      List<String> country = Utils.readCountries();
      List<String> adjacent = Utils.readAdjacencies();

      for (String count : country) {
        // getting the information on the country, like fuel and continent.
        String[] countryList = count.split(",");
        if (countryList[0].contains(userInputEdited)) {
          countryName = countryList[0];
          continent = countryList[1];
          fuel = countryList[2];
        }
      }
      for (String adj : adjacent) {
        // getting the neighbours of the country
        String[] adjCountries = adj.split(",");
        if (adjCountries[0].contains(userInputEdited)) {
          neighbours = graph.getNeighbour(userInputEdited);
        }
      }
      // adding into the country class to make it easier to print the message
      Country countryAdd = new Country(countryName, continent, fuel, neighbours);
      System.out.println(countryAdd.toString());
    } catch (CountryNotExistException e) {
      MessageCli.INVALID_COUNTRY.printMessage(userInputEdited);
      showInfoCountry();
    }
  }

  /** this method is invoked when the user run the command route. */
  public void showRoute() {
    // checks whether the source country exists.
    sourceExist = true;
    checkExist();
    sourceExist = false;
    sourceCountryEdited = checkerEdited;
    // checks whether the destination country exists
    destinationExist = true;
    checkExist();
    destinationExist = false;
    destinationCountryEdited = checkerEdited;

    // if the source country and the destination country are the same
    if (sourceCountryEdited.equals(destinationCountryEdited)) {
      MessageCli.NO_CROSSBORDER_TRAVEL.printMessage();
    } else {
      // gets the shortest path using the breadth first search
      routeList = graph.getPathBreadthFirstSearch(sourceCountryEdited, destinationCountryEdited);
      MessageCli.ROUTE_INFO.printMessage(routeList.toString());

      // gets the fuel and continent information
      findFuelAndContinentInfo();
      MessageCli.FUEL_CONTINENT_INFO.printMessage(maxFuel);
      MessageCli.CONTINENT_INFO.printMessage(continentsOrder.toString());
      MessageCli.FUEL_INFO.printMessage(Integer.toString(fuelCost));
    }
  }

  /**
   * this method is invoked when we are trying to find whether the start and/or destination
   * countries exist.
   */
  public void checkExist() {
    if (sourceExist) {
      MessageCli.INSERT_SOURCE.printMessage();
    }
    if (destinationExist) {
      MessageCli.INSERT_DESTINATION.printMessage();
    }
    String checker = Utils.scanner.nextLine();
    checkerEdited = Utils.capitalizeFirstLetterOfEachWord(checker);
    // checking if the country exists or not
    try {
      if (!graph.countryExist(checkerEdited)) {
        throw new CountryNotExistException(checkerEdited);
      }
    } catch (CountryNotExistException e) {
      MessageCli.INVALID_COUNTRY.printMessage(checkerEdited);
      checkExist();
    }
  }

  /**
   * this method is invoked when we are trying to compute the fuel and continent info, and find the
   * continent where most fuel is spent.
   */
  public void findFuelAndContinentInfo() {
    Set<String> continentCountry = new LinkedHashSet<>();
    List<String> countries = Utils.readCountries();
    Map<String, Integer> fuelPerContinent = new HashMap<>();
    Map<String, String> continentMap = new HashMap<>();
    Map<String, Integer> fuelMap = new HashMap<>();

    for (String continent : routeList) {
      for (String count : countries) {
        String[] countryList = count.split(",");
        // making sure the first and last countries aren't included in the fuel calculation.
        if (countryList[0].equals(routeList.get(0))
            || countryList[0].equals(routeList.get(routeList.size() - 1))) {
          continentMap.put(countryList[0], countryList[1]);
          fuelMap.put(countryList[0], 0);
        } else if (continent.equals(countryList[0])) {
          // calculating the total fuel and putting the country and fuel on their respective maps
          fuelCost = fuelCost + Integer.valueOf(countryList[2]);
          continentMap.put(countryList[0], countryList[1]);
          fuelMap.put(countryList[0], Integer.valueOf(countryList[2]));
        }
      }
    }
    for (String continent : routeList) {
      String cont = continentMap.get(continent);
      // adding the fuel to the fuelPerContinent map, to calculate the fuel PER continent, instead
      // of the total fuel
      int fuel = fuelMap.get(continent);
      fuelPerContinent.put(cont, fuelPerContinent.getOrDefault(cont, 0) + fuel);
      continentCountry.add(cont);
    }
    for (String continent : continentCountry) {
      // putting it into a string builder, to make it into one string.
      StringBuilder sb = new StringBuilder(continent);
      sb.append(" (");
      sb.append(fuelPerContinent.get(continent));
      sb.append(")");

      continentsOrder.add(sb.toString());
    }
    // finding the continent with the most fuel usage.
    int max = -1;
    for (String continent : continentCountry) {
      if (fuelPerContinent.get(continent) > max) {
        max = fuelPerContinent.get(continent);
        maxContinent = continent;
      }
    }
    // putting it into a string builder
    StringBuilder sb = new StringBuilder(maxContinent);
    sb.append(" (");
    sb.append(max);
    sb.append(")");
    maxFuel = sb.toString();
  }
}
