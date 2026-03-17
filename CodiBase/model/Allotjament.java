package prog2.vista.model;

public abstract class Allotjament implements InAllotjament{
    protected String nom;
    protected String id;
    protected long minTempBaja;
    protected long minTempAlta;
    //Constructor.
    public Allotjament (String nom_, String id_, long minTempAlta_, long minTempBaja_) {
        this.nom = nom_;
        this.id = id_;
        this.minTempBaja = minTempBaja_;
        this.minTempAlta = minTempAlta_;
    }

    /**
     * Obté el nom de l'allotjament.
     *
     * @return el nom de l'allotjament.
     */
    @Override
    public String getNom() {
        return nom;
    }

    /**
     * Estableix el nom de l'allotjament.
     *
     * @param nom el nom a assignar.
     */
    @Override
    public void setNom(String nom) {
        this.nom = nom;
    }

    /**
     * Obté l'identificador únic de l'allotjament.
     *
     * @return l'identificador únic de l'allotjament.
     */
    @Override
    public String getId() {
        return id;
    }

    /**
     * Estableix l'identificador únic de l'allotjament.
     *
     * @param id l'identificador a assignar.
     */
    @Override
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Obté l'estada mínima segons la temporada.
     *
     * @param temp la temporada (ALTA o BAIXA).
     * @return el valor de l'estada mínima per a la temporada indicada.
     */
    @Override
    public long getEstadaMinima(Temp temp) {
        switch (temp) {
            case BAIXA -> {
                return minTempBaja;
            }
            case ALTA -> {
                return minTempAlta;
            }
        }
        return -1; //Quizás cambiarlo por una estructura if/else.
    }

    /**
     * Estableix l'estada mínima per a cada temporada.
     *
     * @param estadaMinimaALTA_  l'estada mínima en temporada alta.
     * @param estadaMinimaBAIXA_ l'estada mínima en temporada baixa.
     */
    @Override
    public void setEstadaMinima(long estadaMinimaALTA_, long estadaMinimaBAIXA_) {
        this.minTempAlta = estadaMinimaALTA_;
        this.minTempBaja = estadaMinimaBAIXA_;
    }

    /**
     * Comprova si l'allotjament funciona correctament.
     * La implementació dependrà dels criteris específics de cada tipus d'allotjament.
     *
     * @return true si l'allotjament funciona correctament, false altrament.
     */
    @Override
    public boolean correcteFuncionament() {
        return false;
    }

    @Override
    public String toString() {
        return "Nom=" + nom + ", Id=" + id + ", estada mínima en temp ALTA: " + minTempAlta + ", estada mínima en temp BAIXA: " + minTempBaja + ".";
    }
}
