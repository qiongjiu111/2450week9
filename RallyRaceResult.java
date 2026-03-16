import java.util.LinkedHashMap;
import java.util.Map;

public class RallyRaceResult implements RaceResult {
    private String raceName;
    private String location;
    private Map<Driver, Integer> results;

    public RallyRaceResult(String raceName, String location) {
        this.raceName = raceName;
        this.location = location;
        this.results = new LinkedHashMap<>();
    }

    public String getRaceName() {
        return raceName;
    }

    public String getLocation() {
        return location;
    }

    @Override
    public void recordResult(Driver driver, int position, int points) {
        results.put(driver, points);
        driver.addPoints(points);
    }

    @Override
    public int getPointsForDriver(Driver driver) {
        if (results.containsKey(driver)) {
            return results.get(driver);
        }
        return 0;
    }

    @Override
    public Map<Driver, Integer> getResults() {
        return results;
    }
}