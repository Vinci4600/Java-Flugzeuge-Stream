package org.example;

import java.util.Optional;

public class Builder {
    String Model;
    String Type;
    String Flughafen;
    String Geselschaft;
    int Entwicklungsjahr;
    double Gewicht;
    Optional<Double>id;

    public Builder(String model, String type, String flughafen, String geselschaft, int entwicklungsjahr, double gewicht) {
        Model = model;
        Type = type;
        Flughafen = flughafen;
        Geselschaft = geselschaft;
        Entwicklungsjahr = entwicklungsjahr ;
        Gewicht = gewicht;
        id = Optional.empty();
    }

    public String getModel() {
        return Model;
    }

    public String getType() {
        return Type;
    }

    public String getFlughafen() {
        return Flughafen;
    }

    public String getGeselschaft() {
        return Geselschaft;
    }

    public int getEntwicklungsjahr() {
        return Entwicklungsjahr;
    }
    public double getGewicht(){return Gewicht;}

    public Optional<Double> getId() {
        return id;
    }

    public Flugzeug build() {
        return new Flugzeug(this);
    }

    public void setModel(String model) {
        Model = model;
    }

    public void setType(String type) {
        Type = type;
    }

    public void setGeselschaft(String geselschaft) {
        Geselschaft = geselschaft;
    }

    public void setFlughafen(String flughafen) {
        Flughafen = flughafen;
    }

    public void setId(Optional<Double> id) {
        this.id = id;
    }





    public void setEntwicklungsjahr(int entwicklungsjahr) {
        Entwicklungsjahr = entwicklungsjahr;
    }

    public void setGewicht(double gewicht) {
        Gewicht = (double) gewicht;
    }
}

