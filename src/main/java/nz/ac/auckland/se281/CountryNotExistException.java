package nz.ac.auckland.se281;

public class CountryNotExistException extends Exception {
  private final String countryName;

  public CountryNotExistException(String countryName) {
    super("Country name does not exist: " + countryName);
    this.countryName = countryName;
  }

  public String getCountryName() {
    return countryName;
  }
}
