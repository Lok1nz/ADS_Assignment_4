public class Main {

    static String[] vertices = {"A", "B", "C", "D", "E", "F", "G"};

    static String[][] adjacencyLists = {
            {"C", "B", "D"},
            {"A", "C", "E", "G"},
            {"A", "B", "D"},
            {"C", "A"},
            {"G", "F", "B"},
            {"G", "E"},
            {"F", "B"}
    };

    static int findVertexIndex(String vertexName) {
        for (int index = 0; index < vertices.length; index++) {
            if (vertices[index].equals(vertexName)) {
                return index;
            }
        }
        return -1;
    }

    static void runDepthFirstSearch(int currentVertexIndex, boolean[] visitedVertices) {
        visitedVertices[currentVertexIndex] = true;
        System.out.print(vertices[currentVertexIndex] + " ");

        for (int index = 0; index < adjacencyLists[currentVertexIndex].length; index++) {
            int nextVertexIndex = findVertexIndex(adjacencyLists[currentVertexIndex][index]);

            if (!visitedVertices[nextVertexIndex]) {
                runDepthFirstSearch(nextVertexIndex, visitedVertices);
            }
        }
    }

    static void runBreadthFirstSearch(int startVertexIndex) {
        boolean[] visitedVertices = new boolean[vertices.length];
        int[] queue = new int[vertices.length];
        int front = 0;
        int rear = 0;

        visitedVertices[startVertexIndex] = true;
        queue[rear] = startVertexIndex;
        rear++;

        while (front < rear) {
            int currentVertexIndex = queue[front];
            front++;

            System.out.print(vertices[currentVertexIndex] + " ");

            for (int index = 0; index < adjacencyLists[currentVertexIndex].length; index++) {
                int nextVertexIndex = findVertexIndex(adjacencyLists[currentVertexIndex][index]);

                if (!visitedVertices[nextVertexIndex]) {
                    visitedVertices[nextVertexIndex] = true;
                    queue[rear] = nextVertexIndex;
                    rear++;
                }
            }
        }
    }

    public static void main(String[] args) {
        int startVertexIndex = findVertexIndex("A");

        boolean[] visitedVertices = new boolean[vertices.length];

        System.out.print("DFS order: ");
        runDepthFirstSearch(startVertexIndex, visitedVertices);

        System.out.println();

        System.out.print("BFS order: ");
        runBreadthFirstSearch(startVertexIndex);
    }
}
