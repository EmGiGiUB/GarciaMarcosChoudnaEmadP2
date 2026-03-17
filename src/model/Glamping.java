package model;

import prog2.vista.model.Casa;

public class Glamping extends Casa {

    private String material;
    private boolean casaMascota;

    public Glamping(String nom, String idAllotjament, String mida, int habitacions, int placesPersones,
                    String material, boolean casaMascota) {
        super(nom, idAllotjament, mida, habitacions, placesPersones, 3, 3);
        this.material = material;
        this.casaMascota = casaMascota;
    }

    @Override
    public boolean correcteFuncionament() {
        /**
         * Comprova si l'allotjament funciona correctament.
         * La implementació dependrà dels criteris específics de cada tipus d'allotjament.
         *
         * @return true si l'allotjament funciona correctament, false altrament.
         */
        return casaMascota;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public boolean isCasaMascota() {
        return casaMascota;
    }

    public void setCasaMascota(boolean casaMascota) {
        this.casaMascota = casaMascota;
    }

    public String toString() {
        return super.toString() + " Glamping {casaMascota=" + casaMascota + ", material=" + material + "}";
    }
}
