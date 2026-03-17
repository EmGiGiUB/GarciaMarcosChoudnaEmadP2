package model;

import prog2.vista.ExcepcioDadaInvalida;
import prog2.vista.ExcepcioElementRepetit;
import prog2.vista.ExcepcioReserva;
import prog2.vista.model.Bungalow;
import prog2.vista.model.Glamping;

import java.time.LocalDate;
import java.util.ArrayList;

public class Camping implements InCamping {

    private String nom;
    private ArrayList <Client> clientsCamping = new ArrayList<>(); //Lista dinámica que almacena todos los alojamientos disponibles.
    private ArrayList <Allotjament> allotjamentsCamping = new ArrayList<>(); //Lista dinámica que guarda todos los clientes del cámping.
    private ArrayList <Reserva> reservasCamping = new ArrayList<>(); // Lista dinámica que guarda las reservas del camping.
    //Constructor.
    public Camping (String nom_) {
        this.nom = nom_;
    }
    /**
     * Retorna el nom del càmping.
     * @return el nom del càmping.
     */
    @Override
    public String getNom() {
        return nom;
    }

    /**
     * Retorna la llista de reserves del camping.
     *
     * @return la llista de reserves del camping
     */
    @Override
    public ArrayList<Reserva> getLlistaReserves() {
        return reservasCamping;
    }

    /**
     * Retorna la llista d'allotjaments del camping.
     */
    @Override
    public ArrayList<Allotjament> getLlistaAllotjaments() {
        return allotjamentsCamping;
    }

    /**
     * Retorna la llista de clients del camping.
     * @return la lista de clientes del camping.
     */
    @Override
    public ArrayList<Client> getLlistaClients(){
        return clientsCamping;
    }

    /**
     * Retorna el número total d'allotjaments del càmping.
     * @return el número total d'allotjaments.
     */
    @Override
    public int getNumAllotjaments() {
        return allotjamentsCamping.size();
    }

    /**
     * Retorna el número total de reserves del càmping.
     * @return el número total de reserves.
     */
    @Override
    public int getNumReserves(){
        return reservasCamping.size();
    }

    /**
     * Retorna el número total de clients del càmping.
     * @return el número total de clients.
     */
    @Override
    public int getNumClients(){
        return clientsCamping.size();
    }


    /**
     * Crea un nou objecte de tipus Client i l'afegeix a la llista de clients.
     * @param nom_ el nom del nou client.
     * @param dni_ el DNI del nou client.
     */
    @Override
    public void afegirClient(String nom_, String dni_) throws ExcepcioElementRepetit, ExcepcioDadaInvalida {
        if (dni_.length() != 9) {
            throw new ExcepcioDadaInvalida("El DNI introduït (\" + dni_ + \") no és vàlid. Ha de tenir 9 caràcters.");
        }
        if (buscarClient(dni_) == null) {
            Client nouClient = new Client(nom_, dni_);
            clientsCamping.add(nouClient);
        } else {
            throw new ExcepcioElementRepetit("El cliente con el DNI: " + dni_ + " ya existe.");
        }

    }
    /**
     * Afegeix una nova parcel·la a la llista d'allotjaments.
     * @param nom_ el nom de la parcela.
     * @param idAllotjament_ l'identificador únic de l'allotjament.
     * @param metres la mida de la parcela.
     * @param connexioElectrica true si disposa de connexió elèctrica, false altrament.
     */
    @Override
    public void afegirParcela(String nom_, String idAllotjament_, float metres, boolean connexioElectrica) throws ExcepcioElementRepetit {

        if (buscarAllotjament(idAllotjament_) == null) {
            Parcela nouParcela = new Parcela(nom_,idAllotjament_, metres, connexioElectrica);
            allotjamentsCamping.add(nouParcela);
        } else {
            throw new ExcepcioElementRepetit("El alojamiento con el id: " + idAllotjament_ + " ya existe.");
        }
    }


    /**
     * Afegeix un nou bungalow a la llista d'allotjaments.
     * @param nom_ el nom del bungalow.
     * @param idAllotjament_ l'identificador únic de l'allotjament.
     * @param mida la mida del bungalow.
     * @param habitacions el nombre d'habitacions del bungalow.
     * @param placesPersones el nombre màxim de places per a persones.
     * @param placesParquing el nombre de places de pàrquing disponibles.
     * @param terrassa true si disposa de terrassa, false altrament.
     * @param tv true si disposa de televisió, false altrament.
     * @param aireFred true si disposa d'aire condicionat, false altrament.
     */
    @Override
    public void afegirBungalow(String nom_, String idAllotjament_, String mida, int habitacions, int placesPersones,
                               int placesParquing, boolean terrassa, boolean tv, boolean aireFred) throws ExcepcioElementRepetit {
        if (buscarAllotjament(idAllotjament_) == null) {
            prog2.vista.model.Bungalow nouBungalow = new Bungalow(nom_, idAllotjament_, mida, habitacions, placesPersones, placesParquing, terrassa, tv, aireFred);
            allotjamentsCamping.add(nouBungalow);
        } else {
            throw new ExcepcioElementRepetit("El alojamiento con el id: " + idAllotjament_ + " ya existe.");
        }
    }



    /**
     * Afegeix un bungalow premium a la llista d'allotjaments.
     * @param serveisExtra true si ofereix serveis extra.
     * @param codiWifi el codi de la xarxa Wi-Fi.
     * (Altres paràmetres igual que `afegirBungalow`)
     */
    @Override
    public void afegirBungalowPremium(String nom_, String idAllotjament_, String mida, int habitacions, int placesPersones,
                                      int placesParquing, boolean terrassa, boolean tv, boolean aireFred,
                                      boolean serveisExtra, String codiWifi) throws ExcepcioElementRepetit {
        if (buscarAllotjament(idAllotjament_) == null) {
            BungalowPremium nouBungalowPremium = new BungalowPremium(nom_, idAllotjament_, mida, habitacions, placesPersones, placesParquing, terrassa, tv, aireFred, serveisExtra, codiWifi);
            allotjamentsCamping.add(nouBungalowPremium);
        } else {
            throw new ExcepcioElementRepetit("El alojamiento con el id: " + idAllotjament_ + " ya existe.");
        }
    }


    /**
     * Afegeix una casa glamping a la llista d'allotjaments.
     * @param material el material del que està fet.
     * @param casaMascota true si accepta mascotes.
     * (Altres paràmetres igual que `afegirBungalow`)
     */
    @Override
    public void afegirGlamping(String nom_, String idAllotjament_, String mida, int habitacions, int placesPersones,
                               String material, boolean casaMascota) throws ExcepcioElementRepetit {

        if (buscarAllotjament(idAllotjament_) == null) {
            prog2.vista.model.Glamping nouGlamping = new Glamping(nom_,idAllotjament_, mida, habitacions,placesPersones, material, casaMascota);
            allotjamentsCamping.add(nouGlamping);
        } else {
            throw new ExcepcioElementRepetit("El alojamiento con el id: " + idAllotjament_ + " ya existe.");
        }
    }


    /**
     *  Afegeix una mobil-home a la llista d'allotjaments.
     * @param terrassaBarbacoa true si disposa de terrassa amb barbacoa.
     * (Altres paràmetres igual que `afegirBungalow`)
     */
    @Override
    public void afegirMobilHome(String nom_, String idAllotjament_, String mida, int habitacions, int placesPersones,
                                boolean terrassaBarbacoa) throws ExcepcioElementRepetit {
        if (buscarAllotjament(idAllotjament_) == null) {
            MobilHome nouMobilHome = new MobilHome(nom_, idAllotjament_, mida, habitacions, placesPersones,terrassaBarbacoa);
            allotjamentsCamping.add(nouMobilHome);
        } else {
            throw new ExcepcioElementRepetit("El alojamiento con el id: " + idAllotjament_ + " ya existe.");
        }
    }

    /* Método de soporte "buscarAllojament" que devolverá el alojamiento correspondiente
    a un identificador pasado por parámetro.
    */
    public Allotjament buscarAllotjament (String id_) {
        for (Allotjament miAllotjament : allotjamentsCamping) {
            if (miAllotjament.getId().equals(id_)) {
                return miAllotjament;
            }
        }
        return null;
    }

    /* Método de soporte "buscarClient" que devolverá el cliente correspondiente a un
    DNI pasado como parámetro.
    */
    public Client buscarClient (String dni_) {
        for (Client miClient : clientsCamping) {
            if (miClient.getDni().equals(dni_)) {
                return miClient;
            }
        }
        return null;
    }
    /**
     * Afegeix una nova reserva al càmping. Per fer-ho fa el següent: cerca el soci que vol fer la reserva i el servei que es vol reservar amb la informació necessària rebuda com a paràmetres i invoca al mètode afegirReserva de la classe LlistaReserves que crearà la reserva, si es pot, i la afegirà a la llista de reserves.
     * @param id_ l'identificador de l'allotjament.
     * @param dni_ el DNI del client que fa la reserva.
     * @param dataEntrada la data d'entrada.
     * @param dataSortida la data de sortida.
     * @throws ExcepcioReserva si no es pot realitzar la reserva.
     */
    @Override
    public void afegirReserva(String id_, String dni_, LocalDate dataEntrada, LocalDate dataSortida)  throws ExcepcioReserva{
        Allotjament nouAllojament = buscarAllotjament(id_);
        Client nouClient = buscarClient(dni_);
        if (nouClient == null) {
            throw new ExcepcioReserva("El client amb DNI " + dni_ + " no existeix");
        }
        if (nouAllojament == null) {
            throw new ExcepcioReserva("L'allotjament amb id " + id_ + " no existeix");
        }
        if (dataSortida.isBefore(dataEntrada)) {
            throw new ExcepcioDadaInvalida("La data de sortida no pot ser abans de la data d'entrada");
        }
        if (!nouAllojament.correcteFuncionament()) {
            throw new ExcepcioReserva("L'allotjament no està operatiu.");
        }
        Reserva nouReserva = new Reserva(nouAllojament, nouClient, dataEntrada, dataSortida);
        reservasCamping.add(nouReserva);
    }

    /**
     * Recorre la llista de serveis comprovant el correcte funcionament de cadascun d'ells per contar el número de serveis que estan operatius.
     * @return el nombre de serveis operatius.
     */
    @Override
    public int calculAllotjamentsOperatius() {
        int contadorOperativos = 0;
        for (int i = 0; i < allotjamentsCamping.size(); i++) {
            Allotjament miAllotjament = allotjamentsCamping.get(i);
            if (miAllotjament.correcteFuncionament()) contadorOperativos += 1;

        }
        return contadorOperativos;
    }

    /**
     * Cerca i retorna l'allotjament amb estada mínima de la temporada alta més curta.
     * @return l'allotjament amb estada mínima de la temporada baixa més curta.
     */
    @Override
    public Allotjament getAllotjamentEstadaMesCurta(InAllotjament.Temp temp) {
        if (allotjamentsCamping.isEmpty()) {
            return null;
        }
        Allotjament mesCurt = allotjamentsCamping.getFirst();
        for (Allotjament miAllotjament : allotjamentsCamping) {
            if (miAllotjament.getEstadaMinima(temp) < mesCurt.getEstadaMinima(temp)) {
                mesCurt = miAllotjament;
            }
        }
        return mesCurt;
    }

    public static InAllotjament.Temp getTemporada(LocalDate data) {
        // 21/03 al 20/09 TEMP ALTA
        // 21/09 al 20/03 TEMP BAJA
        if ((data.getMonthValue() < 3 || data.getMonthValue() > 9) || (data.getMonthValue() == 3 && data.getDayOfMonth() < 21) || (data.getMonthValue() == 9 && data.getDayOfMonth() > 20)) {
            return InAllotjament.Temp.BAIXA;
        } else {
            return InAllotjament.Temp.ALTA;
        }

    }

}
