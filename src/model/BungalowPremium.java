package model;

import prog2.vista.model.Bungalow;

public class BungalowPremium extends Bungalow {
    private String midaBungalow;
    private int habitacions;
    private int placesPersones;
    private int placesParking;
    private boolean terrassa;
    private boolean televisio;
    private boolean aireFred;
    private boolean serveisExtra;
    private String codiWifi;


    //CONSTRUCTOR de BUNGALOW PREMIUM.
    public BungalowPremium(String nom_, String idAllotjament_, String mida_, int habitacions_, int placesPersones_,
                           int placesParquing_, boolean terrassa_, boolean tv_, boolean aireFred_,
                           boolean serveisExtra_, String codiWifi_) {
        super (nom_, idAllotjament_,mida_,habitacions_, placesPersones_, placesParquing_, terrassa_, tv_, aireFred_);
        this.serveisExtra = serveisExtra_;
        this.codiWifi = codiWifi_;
    }


    @Override
    public boolean correcteFuncionament() {
        /**
         * Comprova si l'allotjament funciona correctament.
         *
         * Si el la longitud del código wifi no está entre los 8 y 16 caracteres devuelve false
         * Si esta entre 8 y 16 devolverá true.
         *
         * @return true si codiWifi está entre 8 y 16 caracteres. Si no, devuelve false.
         */
        return codiWifi.length() >= 8 && codiWifi.length() <= 16;
    }


    //GET and SET codiWifi.
    public String getCodiWifi() {
        return codiWifi;
    }

    public void setCodiWifi(String codiWifi) {
        this.codiWifi = codiWifi;
    }


    //GET and SET de Mida
    public String getMida() {
        return midaBungalow;
    }

    public void setMida(String mida) {
        this.midaBungalow = mida;
    }


    //GET and SET de Serveis Extra.
    public boolean isServeisExtra() {
        return serveisExtra;
    }

    public void setServeisExtra(boolean serveisExtra) {
        this.serveisExtra = serveisExtra;
    }


    //GET and SET de Aire Fred.
    public boolean isAireFred() {
        return aireFred;
    }

    public void setAireFred(boolean aireFred) {
        this.aireFred = aireFred;
    }


    //GET and SET de Medida Bungalow.
    public String getMidaBungalow() {
        return midaBungalow;
    }

    public void setMidaBungalow(String midaBungalow) {
        this.midaBungalow = midaBungalow;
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
        return super.toString() + " BungalowPremium {serveisExtra=" + serveisExtra + ",codiWifi=" + codiWifi + "}";
    }
}