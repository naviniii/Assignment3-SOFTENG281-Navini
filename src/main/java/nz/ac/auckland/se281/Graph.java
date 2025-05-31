package nz.ac.auckland.se281;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

public class Graph {
  private Map<String, List<String>> adjNodes;

  public Graph() {
    this.adjNodes = new HashMap<>();
  }

  /**
   * Adds the node to the graph.
   *
   * @param node adds the node to the graph.
   */
  public void addNode(String node) {
    adjNodes.putIfAbsent(node, new ArrayList<>());
  }

  /**
   * Adds the edge to the graph.
   *
   * @param node1 adds the first node.
   * @param node2 adds the second node.
   */
  public void addEdge(String node1, String node2) {
    adjNodes.get(node1).add(node2);
  }

  /**
   * Can be used to remove a node.
   *
   * @param node the node to be removed.
   */
  public void removeNode(String node) {
    adjNodes.remove(node);
    for (String key : adjNodes.keySet()) {
      adjNodes.get(key).remove(node);
    }
  }

  @Override
  public String toString() {
    // this method will return the country to a string.
    StringBuilder country = new StringBuilder();
    for (String n : adjNodes.keySet()) {
      country.append(n);
      country.append("->");
      country.append(adjNodes.get(n));
      country.append(System.lineSeparator());
    }
    return country.toString();
  }

  public void printGraph() {
    for (String country : adjNodes.keySet()) {
      System.out.println(country + " -> " + adjNodes.get(country));
    }
  }

  /**
   * This method will get the neighbours of the country that the user inputted.
   *
   * @param userInput is the input from the user.
   * @return returns a string of the neigbours around the node selected.
   */
  public String getNeighbour(String userInput) {

    for (String country : adjNodes.keySet()) {
      if (userInput.contains(country)) {
        return adjNodes.get(country).toString();
      }
    }
    return "";
  }

  /**
   * This method returns true or false based on if the country the user has inputted exists or not.
   *
   * @param userInput is the input from the user.
   * @return returns TRUE if country exists, FALSE if not.
   */
  public boolean countryExist(String userInput) {
    for (String country : adjNodes.keySet()) {
      if (userInput.equals(country)) {
        return true;
      }
    }
    return false;
  }

  /**
   * This method will find the shortest path from one country to another.
   *
   * @param start the country where the search will begin.
   * @param dest the country where the search will stop.
   * @return returns an arraylist of the countries, from start country to destination country.
   */
  public List<String> getPathBreadthFirstSearch(String start, String dest) {
    List<String> visited = new ArrayList<>();
    Queue<String> queue = new LinkedList<>();
    Map<String, String> parentMap = new HashMap<>();

    parentMap.put(start, null);
    queue.add(start);
    visited.add(start);
    // while the queue isn't empty, it will determine the path.
    while (!queue.isEmpty()) {
      String node = queue.poll();
      if (node.equals(dest)) {
        List<String> path = new ArrayList<>();
        for (String n = dest; n != null; n = parentMap.get(n)) {
          path.add(n);
        }
        Collections.reverse(path);
        return path;
      }
      // if the visited arraylist doesn't contain the node, it will add to it and put it in the
      // parent map.
      for (String n : adjNodes.get(node)) {
        if (!visited.contains(n)) {
          visited.add(n);
          queue.add(n);
          parentMap.put(n, node);
        }
      }
    }
    // returns the shortest path
    return new ArrayList<>();
  }
}
