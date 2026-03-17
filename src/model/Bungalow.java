package model;

import prog2.vista.model.Casa;

public class Bungalow extends Casa {

    private int placesParking;
    private boolean terrassa;
    private boolean televisio;
    private boolean aireFred;

    //Faltan los métodos getters y setters, hay que añadirlos o al menos los que vayamos a usar.
    public Bungalow(String nom, String idAllotjament, String mida, int habitacions, int placesPersones,
                    int placesParking, boolean terrassa, boolean televisio, boolean aireFred) {
        super (nom, idAllotjament, mida, habitacions, placesPersones, 7, 4);
        this.placesParking = placesParking;
        this.terrassa = terrassa;
        this.televisio = televisio;
        this.aireFred = aireFred;
    }


    @Override
    public boolean correcteFuncionament() {
        /**
         * Comprova si l'allotjament funciona correctament.
         * La implementació dependrà dels criteris específics de cada tipus d'allotjament.
         *
         * @return true si l'allotjament funciona correctament, false altrament.
         */

        return aireFred;

    }


    //GET and SET de Aire Fred.
    public boolean isAireFred() {
        return aireFred;
    }

    public void setAireFred(boolean aireFred) {
        this.aireFred = aireFred;
    }


    //GET and SET de número de Habitacions.
    public int getHabitacions() {
        return habitacions;
    }

    public void setHabitacions(int habitacions) {
        this.habitacions = habitacions;
    }


    //GET and SET de Places Persones.
    public int getPlacesPersones() {
        return placesPersones;
    }

    public void setPlacesPersones(int placesPersones) {
        this.placesPersones = placesPersones;
    }


    //GET and SET de Places Parking.
    public int getPlacesParking() {
        return placesParking;
    }

    public void setPlacesParking(int placesParking) {
        this.placesParking = placesParking;
    }


    //GET and SET de Terrasa.
    public boolean isTerrassa() {
        return terrassa;
    }

    public void setTerrassa(boolean terrassa) {
        this.terrassa = terrassa;
    }



    //GET and SET de TV.
    public boolean isTelevisio() {
        return televisio;
    }

    public void setTelevisio(boolean televisio) {
        this.televisio = televisio;
    }

    public String toString() {
        return super.toString() + " Bungalow {placesParquing=" + placesParking + ", terrasa=" + terrassa + ", tv=" + televisio + ", aireFred=" + aireFred + "}";
    }


}
