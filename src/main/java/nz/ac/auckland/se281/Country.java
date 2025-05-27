package nz.ac.auckland.se281;

public class Country {
  String countryName;
  String continent;
  String fuel;

  public Country(String countryName, String continent, String fuel) {
    this.countryName = countryName;
    this.continent = continent;
    this.fuel = fuel;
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
    return MessageCli.COUNTRY_INFO.getMessage(countryName, continent, fuel);
  }
}
