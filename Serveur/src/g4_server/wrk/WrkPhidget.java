package g4_server.wrk;

import com.phidget22.PhidgetBase;
import com.phidget22.PhidgetException;
import com.phidget22.RFID;
import com.phidget22.RFIDTagEvent;
import com.phidget22.RFIDTagLostEvent;
import javax.xml.bind.Marshaller.Listener;

/**
 * La classe WrkPhidget gère la connexion avec les Phidgets RFID. Elle
 * implémente des listeners pour la détection et la perte de cartes RFID.
 *
 * @author Romain Benedetti
 * @version 1.0
 * @created 13-nov.-2023 10:50:19
 */
public class WrkPhidget extends Listener {

    public ItfWrkPhidget refWrk;
    private RFID rfid;
    private final static int VINT_RFID_SERIAL = 604444; // Numéro de série du Phidget RFID
    public final static int TEMPS_MAX_POUR_ESSAYER_DE_SE_CONNECTER = 5000;

    private String idBadge = ""; // Identifiant de la carte RFID détectées

    /**
     * Constructeur de la classe WrkPhidget.
     *
     * @param refWrk Une référence vers l'interface du travailleur Phidget.
     */
    public WrkPhidget(ItfWrkPhidget refWrk) {
        this.refWrk = refWrk;
        connecter();
    }

    /**
     * Méthode permettant de connecter les Phidgets.
     *
     * @return true si la connexion a réussi, false sinon.
     */
    public boolean connecter() {
        boolean resultat = false;

        try {
            demarrerRFID();
            resultat = true;
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return resultat;
    }

    /**
     * Méthode privée pour démarrer la connexion avec un RFID Phidget. Utilise
     * un objet RFID pour établir la connexion et définir les listeners pour la
     * détection de cartes RFID et la perte de cartes RFID. Envoie des ordres de
     * connexion et de déconnexion au serveur en fonction de la détection ou la
     * perte de cartes RFID.
     *
     * @throws PhidgetException Une exception est levée si la connexion avec
     * l'RFID Phidget ne peut pas être établie.
     */
    private void demarrerRFID() throws PhidgetException {
        if (rfid == null) {
            //RFID
            rfid = new RFID();
            //RFID
            rfid.setDeviceSerialNumber(VINT_RFID_SERIAL);
            rfid.addTagListener((RFIDTagEvent e) -> {
                System.out.println("RFID: " + e.getTag() + " carte détectée !");
                idBadge = e.getTag();
                refWrk.receiveidBadge(idBadge);
            });

            rfid.addTagLostListener((RFIDTagLostEvent e) -> {
                System.out.println("RFID: " + e.getTag() + " déconnecté");
                idBadge = "Badge déconnecté";
                refWrk.receiveidBadge(idBadge);
            });
            rfid.open(TEMPS_MAX_POUR_ESSAYER_DE_SE_CONNECTER);
        }
    }

    /**
     * Méthode privée pour fermer les connexions avec les Phidgets.
     *
     * @param obj Objet Phidget à fermer.
     */
    private void fermerPhidget(PhidgetBase obj) {
        if (obj != null) {
            try {
                obj.close();
            } catch (Exception e) {
                // Gestion de l'exception
            }
        }
    }

    /**
     * Méthode pour terminer les connexions avec les Phidgets.
     */
    public void terminer() {
        fermerPhidget(rfid);
        rfid = null;
    }

    /**
     * Obtient l'identifiant de la carte RFID détectée.
     *
     * @return L'identifiant de la carte RFID.
     */
    public String getIdBadge() {
        return idBadge;
    }
}
