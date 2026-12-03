
interface RouteProvider {
    void calculateRoute(String source, String destination);
}

class GoogleMaps implements RouteProvider {
    public void calculateRoute(String source, String destination) {
        System.out.println("Google Maps: " + source + " to " + destination);
    }
}

class OpenStreetMaps implements RouteProvider {
    public void calculateRoute(String source, String destination) {
        System.out.println("OpenStreetMaps: " + source + " to " + destination);
    }
}

class NavigationSystem {
    private RouteProvider provider;

    NavigationSystem(RouteProvider provider) {
        this.provider = provider;
    }

    void navigate(String source, String destination) {
        provider.calculateRoute(source, destination);
    }
}

public class SmartNavigation {
    public static void main(String[] args) {
        NavigationSystem nav =
            new NavigationSystem(new GoogleMaps());
        nav.navigate("Hyderabad", "Bengaluru");

        nav = new NavigationSystem(new OpenStreetMaps());
        nav.navigate("Hyderabad", "Chennai");
    }
}
