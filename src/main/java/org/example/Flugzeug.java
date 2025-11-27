package org.example;

import java.util.Optional;

public class Flugzeug {
    private final String model;
    private final  String type;
    private final  String flughafen;
    private final  String geselschaft;
    private final int  entwicklungsjahr;
    private final double gewicht;
private final Optional<Double> id;

    public String getmodel() { return model; }

    public String getype() {
        return type;
    }

    public String getflughafen() {
        return flughafen;
    }

    public String getgeselschaft() {
        return geselschaft;
    }

    public int getentwicklungsjahr() {
        return entwicklungsjahr;
    }
    public double getGewicht(){return gewicht;}

    public Optional<Double> getId() {
        return id;
    }

    public Flugzeug(Builder builder) {
        model = builder.Model;
        type = builder.Type;
        flughafen = builder.Flughafen;
        geselschaft = builder.Geselschaft;
        entwicklungsjahr = builder.Entwicklungsjahr;
        this.id = builder.id;
        gewicht = builder.Gewicht;
    }


}
