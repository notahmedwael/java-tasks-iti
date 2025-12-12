

import java.util.*;
import java.util.function.BiConsumer;
import java.util.stream.Collector;
import java.util.stream.Collectors;



public class Exercise2 {

    public static void main(String[] args) {
        WorldDao worldDao = InMemoryWorldDao.getInstance();

        Map<String, List<Country>> countriesByContinent = worldDao.findAllCountries().stream().collect(Collectors.groupingBy(Country::getContinent));

        Map<String, List<City>> citiesByContinent = countriesByContinent.entrySet().stream().collect(Collectors.toMap(
                Map.Entry::getKey,
                entry -> entry.getValue().stream()
                        .flatMap(c->c.getCities().stream()).toList()
        ));

        Map<String, Optional<City>> mostPopulatedCityPerContinent = citiesByContinent.entrySet().stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        entry -> entry.getValue().stream().max(Comparator.comparing(City::getPopulation))
                ));

        mostPopulatedCityPerContinent.forEach((continent, cityOptional) ->
                System.out.println(continent + " -> " + cityOptional.map(City::getName).orElse("No city"))
        );

    }

}
