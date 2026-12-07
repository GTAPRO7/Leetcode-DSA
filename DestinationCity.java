import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class DestinationCity {
    public String destCity(List<List<String>> paths) {
        Set<String> sources = new HashSet<>();
        for (List<String> path : paths) {
            sources.add(path.get(0));
        }

        for (List<String> path : paths) {
            String destination = path.get(1);
            if (!sources.contains(destination)) {
                return destination;
            }
        }

        return "";
    }

    public static void main(String[] args) {
        DestinationCity solution = new DestinationCity();

        List<List<String>> paths1 = Arrays.asList(
            Arrays.asList("London", "New York"),
            Arrays.asList("New York", "Lima"),
            Arrays.asList("Lima", "Sao Paulo")
        );
        System.out.println("Test Case 1:");
        System.out.println("Input:    " + paths1);
        System.out.println("Output:   \"" + solution.destCity(paths1) + "\"");
        System.out.println("Expected: \"Sao Paulo\"\n");

        List<List<String>> paths2 = Arrays.asList(
            Arrays.asList("B", "C"),
            Arrays.asList("D", "B"),
            Arrays.asList("C", "A")
        );
        System.out.println("Test Case 2:");
        System.out.println("Input:    " + paths2);
        System.out.println("Output:   \"" + solution.destCity(paths2) + "\"");
        System.out.println("Expected: \"A\"\n");

        List<List<String>> paths3 = Arrays.asList(
            Arrays.asList("A", "Z")
        );
        System.out.println("Test Case 3:");
        System.out.println("Input:    " + paths3);
        System.out.println("Output:   \"" + solution.destCity(paths3) + "\"");
        System.out.println("Expected: \"Z\"");
    }
}