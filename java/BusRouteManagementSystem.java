import java.util.LinkedList;

public class BusRouteManagementSystem {
    private final LinkedList<String> stops = new LinkedList<>();

    void add(String name, int position) {
        if (name == null || name.trim().isEmpty()) {
            System.out.println("Enter a valid stop name.");
        } else if (position < 1 || position > stops.size() + 1) {
            System.out.println("Invalid position.");
        } else {
            stops.add(position - 1, name.trim());
            System.out.println("Added: " + name);
        }
    }

    void removeByName(String name) {
        if (stops.removeIf(stop -> stop.equalsIgnoreCase(name.trim())))
            System.out.println("Removed: " + name);
        else System.out.println("Stop not found: " + name);
    }

    void removeByPosition(int position) {
        if (position < 1 || position > stops.size())
            System.out.println("Invalid position.");
        else System.out.println("Removed: " + stops.remove(position - 1));
    }

    void search(String name) {
        int position = -1;
        for (int i = 0; i < stops.size(); i++)
            if (stops.get(i).equalsIgnoreCase(name.trim())) position = i + 1;
        System.out.println(position < 0 ? "Stop not found: " + name
                : name + " found at position " + position);
    }

    void display() {
        System.out.println("Route: " + stops);
    }

    public static void main(String[] args) {
        BusRouteManagementSystem route = new BusRouteManagementSystem();
        route.add("Central Station", 1); // beginning
        route.add("City Library", 2);    // end
        route.add("University", 2);      // specified position
        route.display();
        route.search("University");
        route.removeByName("City Library");
        route.removeByPosition(1);
        route.removeByName("Old Town");
        route.display();
    }
}

