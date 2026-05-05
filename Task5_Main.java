public class Main {

    static final int INF = 1000000;

    static String[] cities = {
            "Edinburgh",
            "Glasgow",
            "Stirling",
            "Perth",
            "Dundee"
    };

    static int findSmallestUnvisitedCity(int[] distances, boolean[] visitedCities) {
        int smallestDistance = INF;
        int smallestCityIndex = -1;

        for (int index = 0; index < distances.length; index++) {
            if (!visitedCities[index] && distances[index] < smallestDistance) {
                smallestDistance = distances[index];
                smallestCityIndex = index;
            }
        }

        return smallestCityIndex;
    }

    static void printShortestPath(int[] previousCities, int destinationIndex) {
        int[] path = new int[cities.length];
        int pathSize = 0;
        int currentCityIndex = destinationIndex;

        while (currentCityIndex != -1) {
            path[pathSize] = currentCityIndex;
            pathSize++;
            currentCityIndex = previousCities[currentCityIndex];
        }

        for (int index = pathSize - 1; index >= 0; index--) {
            System.out.print(cities[path[index]]);

            if (index > 0) {
                System.out.print(" -> ");
            }
        }
    }

    static void runDijkstra(int[][] roads, int startIndex, int destinationIndex) {
        int[] distances = new int[cities.length];
        boolean[] visitedCities = new boolean[cities.length];
        int[] previousCities = new int[cities.length];

        for (int index = 0; index < cities.length; index++) {
            distances[index] = INF;
            previousCities[index] = -1;
        }

        distances[startIndex] = 0;

        for (int count = 0; count < cities.length; count++) {
            int currentCityIndex = findSmallestUnvisitedCity(distances, visitedCities);

            if (currentCityIndex == -1) {
                break;
            }

            visitedCities[currentCityIndex] = true;

            for (int nextCityIndex = 0; nextCityIndex < cities.length; nextCityIndex++) {
                if (roads[currentCityIndex][nextCityIndex] != INF && !visitedCities[nextCityIndex]) {
                    int newDistance = distances[currentCityIndex] + roads[currentCityIndex][nextCityIndex];

                    if (newDistance < distances[nextCityIndex]) {
                        distances[nextCityIndex] = newDistance;
                        previousCities[nextCityIndex] = currentCityIndex;
                    }
                }
            }
        }

        System.out.print("Shortest path: ");
        printShortestPath(previousCities, destinationIndex);
        System.out.println();
        System.out.println("Total distance: " + distances[destinationIndex]);
    }

    public static void main(String[] args) {
        int cityCount = cities.length;
        int[][] roads = new int[cityCount][cityCount];

        for (int row = 0; row < cityCount; row++) {
            for (int column = 0; column < cityCount; column++) {
                roads[row][column] = INF;
            }
        }

        roads[0][1] = 70;
        roads[1][0] = 70;

        roads[0][2] = 50;
        roads[2][0] = 50;

        roads[0][3] = 100;
        roads[3][0] = 100;

        roads[1][2] = 50;
        roads[2][1] = 50;

        roads[2][3] = 40;
        roads[3][2] = 40;

        roads[3][4] = 60;
        roads[4][3] = 60;

        int startIndex = 0;
        int destinationIndex = 4;

        runDijkstra(roads, startIndex, destinationIndex);
    }
}
