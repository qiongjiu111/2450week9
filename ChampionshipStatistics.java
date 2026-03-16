import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ChampionshipStatistics {
    public static double calculateAveragePointsPerDriver(List<Driver> drivers) {
        if (drivers.size() == 0) {
            return 0;
        }

        int total = 0;
        for (Driver driver : drivers) {
            total += driver.getTotalPoints();
        }

        return (double) total / drivers.size();
    }

    public static String findMostSuccessfulCountry(List<Driver> drivers) {
        Map<String, Integer> countryPoints = new HashMap<>();

        for (Driver driver : drivers) {
            String country = driver.getCountry();
            int points = driver.getTotalPoints();

            if (countryPoints.containsKey(country)) {
                countryPoints.put(country, countryPoints.get(country) + points);
            } else {
                countryPoints.put(country, points);
            }
        }

        String bestCountry = "";
        int maxPoints = -1;

        for (Driver driver : drivers) {
            String country = driver.getCountry();
            int points = countryPoints.get(country);

            if (points > maxPoints) {
                maxPoints = points;
                bestCountry = country;
            }
        }

        return bestCountry;
    }

    public static int getTotalRacesHeld() {
        return ChampionshipManager.getRaceCount();
    }
}