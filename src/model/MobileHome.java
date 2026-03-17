package model;

import prog2.vista.model.Casa;

public class MobilHome extends Casa {

    private boolean terrassaBarbacoa;

    public MobilHome(String nom, String idAllotjament, String mida, int habitacions, int placesPersones,
                     boolean terrassaBarbacoa){
        super (nom, idAllotjament, mida, habitacions, placesPersones, 5, 3);
        this.terrassaBarbacoa = terrassaBarbacoa;
    }
    @Override
    public boolean correcteFuncionament() {
        /**
         * Comprova si l'allotjament funciona correctament.
         * La implementació dependrà dels criteris específics de cada tipus d'allotjament.
         *
         * @return true si l'allotjament funciona correctament, false altrament.
         */

        return terrassaBarbacoa;

    }

    public boolean isTerrassaBarbacoa() {
        return terrassaBarbacoa;
    }
    public void setTerrassaBarbacoa(boolean terrassaBarbacoa) {
        this.terrassaBarbacoa = terrassaBarbacoa;
    }

    public String toString() {
        return super.toString() + " Mobil-Home {terrassaBarbacoa=" + terrassaBarbacoa + "}";
    }
}
