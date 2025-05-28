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

  public void addNode(String node) {
    adjNodes.putIfAbsent(node, new ArrayList<>());
  }

  // @Override
  public void addEdge(String node1, String node2) {
    adjNodes.get(node1).add(node2);
  }

  public void removeNode(String node) {
    adjNodes.remove(node);
    for (String key : adjNodes.keySet()) {
      adjNodes.get(key).remove(node);
    }
  }

  // public void removeEdge(String node1, String node2){
  //   adjNodes.getOrDefault(node1, new ArrayList<>().remove(node2));
  //   adjNodes.getOrDefault(node2, new ArrayList<>().remove(node1));
  // }
  @Override
  public String toString() {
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

  public String getNeighbour(String userInput) {

    for (String country : adjNodes.keySet()) {
      if (userInput.contains(country)) {
        return adjNodes.get(country).toString();
      }
    }
    return "";
  }

  public boolean countryExist(String userInput) {
    for (String country : adjNodes.keySet()) {
      if (userInput.equals(country)) {
        return true;
      }
    }
    return false;
  }

  public List<String> getPathBFS(String start, String dest) {
    List<String> visited = new ArrayList<>();
    Queue<String> queue = new LinkedList<>();
    Map<String, String> parentMap = new HashMap<>();

    parentMap.put(start, null);
    queue.add(start);
    visited.add(start);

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
      for (String n : adjNodes.get(node)) {
        if (!visited.contains(n)) {
          visited.add(n);
          queue.add(n);
          parentMap.put(n, node);
        }
      }
    }
    return new ArrayList<>();
  }
}
