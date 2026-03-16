import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        ChampionshipManager manager = ChampionshipManager.getInstance();

        RallyCar gravelCar1 = new GravelCar("Toyota", "GR Yaris Rally1", 280, 25.0);
        RallyCar asphaltCar1 = new AsphaltCar("Hyundai", "i20 N Rally1", 290, 22.0);
        RallyCar gravelCar2 = new GravelCar("Ford", "Puma Rally1", 275, 24.0);
        RallyCar asphaltCar2 = new AsphaltCar("Toyota", "GR Yaris Asphalt", 285, 24.0);

        Driver driver1 = new Driver("Sebastien Ogier", "France", gravelCar1);
        Driver driver2 = new Driver("Kalle Rovanpera", "Finland", asphaltCar2);
        Driver driver3 = new Driver("Ott Tanak", "Estonia", gravelCar2);
        Driver driver4 = new Driver("Thierry Neuville", "Belgium", asphaltCar1);

        manager.addDriver(driver1);
        manager.addDriver(driver2);
        manager.addDriver(driver3);
        manager.addDriver(driver4);

        RallyRaceResult race1 = new RallyRaceResult("Rally Finland", "Jyvaskyla");
        race1.recordResult(driver1, 1, 25);
        race1.recordResult(driver3, 2, 18);
        race1.recordResult(driver2, 3, 15);
        race1.recordResult(driver4, 4, 12);
        manager.addRaceResult(race1);

        driver1.setCar(asphaltCar1);
        driver2.setCar(gravelCar1);

        RallyRaceResult race2 = new RallyRaceResult("Monte Carlo Rally", "Monaco");
        race2.recordResult(driver2, 1, 25);
        race2.recordResult(driver4, 2, 18);
        race2.recordResult(driver1, 3, 16);
        race2.recordResult(driver3, 4, 12);
        manager.addRaceResult(race2);

        System.out.println("===== CHAMPIONSHIP STANDINGS =====");
        List<Driver> standings = ChampionshipManager.getChampionshipStandings();
        for (int i = 0; i < standings.size(); i++) {
            Driver d = standings.get(i);
            System.out.println((i + 1) + ". " + d.getName() + " (" + d.getCountry() + "): " + d.getTotalPoints() + " points");
        }

        System.out.println();
        System.out.println("===== CHAMPIONSHIP LEADER =====");
        Driver leader = ChampionshipManager.getLeadingDriver();
        if (leader != null) {
            System.out.println(leader.getName() + " with " + leader.getTotalPoints() + " points");
        }

        System.out.println();
        System.out.println("===== CHAMPIONSHIP STATISTICS =====");
        System.out.println("Total Drivers: " + Driver.getDriverCount());
        System.out.println("Total Races: " + ChampionshipStatistics.getTotalRacesHeld());
        System.out.printf("Average Points Per Driver: %.2f%n", ChampionshipStatistics.calculateAveragePointsPerDriver(manager.getDrivers()));
        System.out.println("Most Successful Country: " + ChampionshipStatistics.findMostSuccessfulCountry(manager.getDrivers()));
        System.out.println("Total Championship Points: " + ChampionshipManager.getTotalChampionshipPoints());

        System.out.println();
        System.out.println("===== RACE RESULTS =====");
        for (RallyRaceResult race : manager.getRaces()) {
            System.out.println("Race: " + race.getRaceName() + " (" + race.getLocation() + ")");
            int position = 1;
            for (Map.Entry<Driver, Integer> entry : race.getResults().entrySet()) {
                System.out.println(" Position " + position + ": " + entry.getKey().getName() + " - " + entry.getValue() + " points");
                position++;
            }
        }

        System.out.println();
        System.out.println("===== CAR PERFORMANCE RATINGS =====");
        System.out.println("Gravel Car Performance: " + gravelCar1.calculatePerformance());
        System.out.println("Asphalt Car Performance: " + asphaltCar1.calculatePerformance());
    }
}