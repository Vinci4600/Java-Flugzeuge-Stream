package org.example;
import java.util.List;
public class ListeFlugzeug {
    public static List<Flugzeug> getFleet() {
        return List.of(
                new Builder("A320", "Boing", "Zürich", "LuftHansa", 1987, 40500.0).build(),
                new Builder("B-17", "Boing", "London", "Royal Air Force", 1935,16800.0).build(),
                new Builder("M-109", "Messerschmidt", "Berlin", "Luftwaffe", 1935,2650.0).build(),
                new Builder("F4F", "Wildcat", "Ranger", "US Army Air Forces ", 1937,2900.0).build(),
                new Builder("LuftSchraube", "Luftschraube", "Frankreich", "Leonardo da Vinci", 1485,320.1).build(),
                new Builder("Spitfire Mk I", "Supermarine", "England", "Royal Air Force", 1936,2350.0).build(),
                new Builder("P‑51 Mustang", "North American Aviation", "Yorktown", "US Army Air Forces", 1940,3200.0).build(),
                new Builder("Concorde", "Aérospatiale‑BAC", "Paris/London", "Air France / British Airways", 1969,80000.0).build(),
                new Builder("Cessna 172", "Cessna", "USA", "Civil", 1955,780.509).build(),
                new Builder("MiG‑21", "Mikoyan‑Gurevich", "USSR", "Soviet Air Force", 1955,5200.0).build()


        );

    }
}
