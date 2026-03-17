package model;

import prog2.vista.model.Allotjament;

public class Parcela extends Allotjament {
    private float medidaParcela;
    private boolean conexionElectrica;
    public Parcela(String nom_, String id_, float medidaParcela_, boolean conexionElectrica_) {
        super(nom_, id_, 4, 2);
        this.medidaParcela = medidaParcela_;
        this.conexionElectrica = conexionElectrica_;
    }

    /**
     * Comprova si l'allotjament funciona correctament.
     * La implementació dependrà dels criteris específics de cada tipus d'allotjament.
     *
     * @return true si l'allotjament funciona correctament, false altrament.
     */
    @Override
    public boolean correcteFuncionament() {
        return conexionElectrica;
    }
    /**
     * Método getter que devuelve la medida de la Parcela.
     *
     *
     * @return medida de la Parcela.
     */
    public float getMedidaParcela() {
        return medidaParcela;
    }

    /**
     * Método getter del estado de la conexion electrica de la parcela
     *
     *
     * @return true si hay conexión, false en caso contrario.
     */
    public boolean isConexionElectrica() {
        return conexionElectrica;
    }

    /**
     * Método setter de la medida de la parcela.
     *
     *
     * @param medidaParcela la medida en metros cuadrados de la parcela.
     */
    public void setMedidaParcela(float medidaParcela) {
        this.medidaParcela = medidaParcela;
    }

    /**
     * Método setter de la conexion eléctrica.
     *
     *
     * @param conexionElectrica estado de la conexión eléctrica de la parcela.
     */
    public void setConexionElectrica(boolean conexionElectrica) {
        this.conexionElectrica = conexionElectrica;
    }
}
