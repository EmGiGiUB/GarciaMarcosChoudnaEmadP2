package model;

import prog2.vista.model.Allotjament;

public abstract class Casa extends Allotjament {
    String midaC;
    int habitacions;
    int placesPersones;
    public Casa(String nom_, String id_, String mida_, int habitacions_, int placesPersones_, long minTempAlta_, long minTempBaja_) {
        super(nom_, id_, minTempAlta_, minTempBaja_);
        this.midaC = mida_;
        this.habitacions = habitacions_;
        this.placesPersones = placesPersones_;
    }

    public String getMidaC() {
        return midaC;
    }

    public void setMidaC(String midaC) {
        this.midaC = midaC;
    }

    public int getHabitacions() {
        return habitacions;
    }

    public void setHabitacions(int habitacions) {
        this.habitacions = habitacions;
    }

    public int getPlacesPersones() {
        return placesPersones;
    }

    public void setPlacesPersones(int placesPersones) {
        this.placesPersones = placesPersones;
    }
}
