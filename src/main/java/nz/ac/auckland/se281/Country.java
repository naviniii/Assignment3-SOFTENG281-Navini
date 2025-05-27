package nz.ac.auckland.se281;

public class Country {
  private String countryName;
  private String continent;
  private String fuel;
  private String neighbours;

  public Country(String countryName, String continent, String fuel, String neighbours) {
    this.countryName = countryName;
    this.continent = continent;
    this.fuel = fuel;
    this.neighbours = neighbours;
  }

  public String getName() {
    return countryName;
  }

  public String getContinent() {
    return continent;
  }

  public String getFuel() {
    return fuel;
  }

  @Override
  public String toString() {
    return MessageCli.COUNTRY_INFO.getMessage(countryName, continent, fuel, neighbours);
  }
}
