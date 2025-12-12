



import java.util.Comparator;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class Exercise5 {

    public static void main(String[] args) {
        CountryDao countryDao = InMemoryWorldDao.getInstance();
        CityDao cityDao = InMemoryWorldDao.getInstance();

        Map<String, Optional<City>> capitals = countryDao.findAllCountries()
                .stream().collect(Collectors.toMap(
                        Country::getName,
                        country -> Optional.ofNullable(cityDao.findCityById((country.getCapital())))
                ));

        String capital = String.valueOf(capitals.values().stream().filter(Optional::isPresent).map(Optional::get).max(Comparator.comparingInt(City::getPopulation)));
        System.out.println(capital);

    }

}