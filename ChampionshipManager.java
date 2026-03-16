import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ChampionshipManager {
    private static ChampionshipManager instance;
    private List<Driver> drivers;
    private List<RallyRaceResult> races;
    private static int raceCount = 0;

    private ChampionshipManager() {
        drivers = new ArrayList<>();
        races = new ArrayList<>();
    }

    public static ChampionshipManager getInstance() {
        if (instance == null) {
            instance = new ChampionshipManager();
        }
        return instance;
    }

    public void addDriver(Driver driver) {
        drivers.add(driver);
    }

    public void addRaceResult(RallyRaceResult race) {
        races.add(race);
        raceCount++;
    }

    public List<Driver> getDrivers() {
        return drivers;
    }

    public List<RallyRaceResult> getRaces() {
        return races;
    }

    public static List<Driver> getChampionshipStandings() {
        ChampionshipManager manager = getInstance();
        List<Driver> standings = new ArrayList<>(manager.getDrivers());
        Collections.sort(standings, new Comparator<Driver>() {
            @Override
            public int compare(Driver d1, Driver d2) {
                return d2.getTotalPoints() - d1.getTotalPoints();
            }
        });
        return standings;
    }

    public static Driver getLeadingDriver() {
        List<Driver> standings = getChampionshipStandings();
        if (standings.size() > 0) {
            return standings.get(0);
        }
        return null;
    }

    public static int getTotalChampionshipPoints() {
        ChampionshipManager manager = getInstance();
        int total = 0;
        for (Driver driver : manager.getDrivers()) {
            total += driver.getTotalPoints();
        }
        return total;
    }

    public static int getRaceCount() {
        return raceCount;
    }
}