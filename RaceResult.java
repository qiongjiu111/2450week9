import java.util.Map;

public interface RaceResult {
    void recordResult(Driver driver, int position, int points);
    int getPointsForDriver(Driver driver);
    Map<Driver, Integer> getResults();
}