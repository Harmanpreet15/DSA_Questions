// ----------------LeetCode 1396 : Design Underground System-----------------

import java.util.*;


public class LeetCode1396 {

    static class UndergroundSystem {

        HashMap<Integer, CheckIn> checkInMap;
        HashMap<String, int[]> journeyMap;

        class CheckIn {
            String station;
            int time;

            CheckIn(String station, int time) {
                this.station = station;
                this.time = time;
            }
        }

        public UndergroundSystem() {
            checkInMap = new HashMap<>();
            journeyMap = new HashMap<>();
        }

        public void checkIn(int id, String stationName, int t) {
            checkInMap.put(id, new CheckIn(stationName, t));
        }

        public void checkOut(int id, String stationName, int t) {

            CheckIn data = checkInMap.get(id);

            String startStation = data.station;
            int travelTime = t - data.time;

            String route = startStation + "->" + stationName;

            if (!journeyMap.containsKey(route)) {
                journeyMap.put(route, new int[]{0, 0});
            }

            int[] stats = journeyMap.get(route);

            stats[0] += travelTime;
            stats[1]++;

            checkInMap.remove(id);
        }

        public double getAverageTime(String startStation, String endStation) {

            String route = startStation + "->" + endStation;

            int[] stats = journeyMap.get(route);

            return (double) stats[0] / stats[1];
        }
    }

    public static void main(String[] args) {

        UndergroundSystem system = new UndergroundSystem();

        system.checkIn(45, "Leyton", 3);
        system.checkIn(32, "Paradise", 8);

        system.checkOut(45, "Waterloo", 15);
        system.checkOut(32, "Cambridge", 22);

        System.out.println(
            system.getAverageTime("Leyton", "Waterloo")
        );

        System.out.println(
            system.getAverageTime("Paradise", "Cambridge")
        );

        system.checkIn(10, "Leyton", 24);
        system.checkOut(10, "Waterloo", 38);

        System.out.println(
            system.getAverageTime("Leyton", "Waterloo")
        );
    }
}
