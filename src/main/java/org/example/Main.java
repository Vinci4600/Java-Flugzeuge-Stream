package org.example;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Flugzeug> flotte = ListeFlugzeug.getFleet();

        //  alle Modelle ausgeben
        flotte.stream()
                .map(f -> f.getmodel())
                .forEach(System.out::println);

        //Anzahl der Flugzeuge ab Jahr 1950
        long ab1950 = flotte.stream()
                .filter(f -> f.getentwicklungsjahr() >= 1950)
                .count();
        System.out.println("Flugzeuge ab 1950: " + ab1950);

        //Summe aller Gewichte
        double gesamtGewicht = flotte.stream()
                .mapToDouble(f -> f.getGewicht())
                .sum();
        System.out.println("Summe Gewicht: " + gesamtGewicht);

        //Leichtestes Flugzeug
        double leichtestes = flotte.stream()
                .mapToDouble(f -> f.getGewicht())
                .min()
                .orElse(0);
        System.out.println("Leichtestes Flugzeug: " + leichtestes);

        //Schwerstes Flugzeug
        double schwerstes = flotte.stream()
                .mapToDouble(f -> f.getGewicht())
                .max()
                .orElse(0);
        System.out.println("Schwerstes Flugzeug: " + schwerstes);

        //Anzahl Flugzeuge Lufthansa
        long lufthansaAnzahl = flotte.stream()
                .filter(f -> f.getgeselschaft().equalsIgnoreCase("LuftHansa"))
                .count();
        System.out.println("Anzahl Lufthansa: " + lufthansaAnzahl);

         //Flugzeuge zwischen 1930 und 1940
        long zwischen1930_40 = flotte.stream()
                .filter(f -> f.getentwicklungsjahr() >= 1930 &&
                        f.getentwicklungsjahr() <= 1940)
                .count();
        System.out.println("1930–1940: " + zwischen1930_40);

        //Neustes Flugzeug
        int neustesJahr = flotte.stream()
                .mapToInt(Flugzeug::getentwicklungsjahr)
                .max()
                .getAsInt();

        System.out.println("Neustes Flugzeugjahr: " + neustesJahr);

        //Summe aller Gewichte parallel
        double summe = flotte.parallelStream()
                .mapToDouble(f -> f.getGewicht())
                .sum();
        System.out.println("Summe Gewicht (parallel): " + summe);

        //Comparator Aufsteigend nach Entwicklungsjahr
        List<Flugzeug> nachJahrAufsteigend = flotte.stream()
                .sorted(Comparator.comparingInt(Flugzeug::getentwicklungsjahr))
                .collect(Collectors.toList());
        System.out.println("Flugzeuge aufsteigend nach Entwicklungsjahr:");
        nachJahrAufsteigend.forEach(f ->
                System.out.println(f.getmodel() + " -> " + f.getentwicklungsjahr()));

        //Kleinster Wert mit reduce vergleichen (Pairwise)
        Optional<Flugzeug> leichtestesFlugzeug = flotte.stream()
                .reduce((f1, f2) ->
                        f1.getGewicht() > f2.getGewicht() ? f1 : f2
                );

        leichtestesFlugzeug.ifPresent(f ->
                System.out.println("Leichtestes Flugzeug: " + f.getmodel() + " (" + f.getGewicht() + " kg)")
        );
        for (int i = 0; i < 3; i++) {
            flotte.stream()
                    .map(f -> f.getmodel())
                    .forEach(System.out::println);
        }








    }
}
