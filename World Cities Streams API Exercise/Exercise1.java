

import java.util.Comparator;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.Map;




public class Exercise1 {

   public static void main(String[] args) {
      CountryDao countryDao= InMemoryWorldDao.getInstance();

      Map<String, Optional<City>> highestPopulatedCityForEachCountry = countryDao.findAllCountries()
              .stream().collect(Collectors.toMap(
                      Country::getName,
                      country -> country.getCities().stream().max(Comparator.comparingInt(City::getPopulation))
              ));

      highestPopulatedCityForEachCountry.forEach((countryName, cityOpt) -> {
         if (cityOpt.isPresent()) {
            City city = cityOpt.get();
            System.out.printf("%-25s -> %-20s (Population: %,9d)%n",
                    countryName,
                    city.getName(),
                    city.getPopulation());
         } else {
            System.out.printf("%-25s -> %s%n", countryName, "No cities found");
         }
      });

   }

}