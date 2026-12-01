package g4_client.wrk.phidget;

import com.phidget22.CapacitiveTouch;
import com.phidget22.CapacitiveTouchTouchEndEvent;
import com.phidget22.CapacitiveTouchTouchEndListener;
import com.phidget22.CapacitiveTouchTouchEvent;
import com.phidget22.CapacitiveTouchTouchListener;
import com.phidget22.PhidgetBase;
import com.phidget22.PhidgetException;
import com.phidget22.RFID;
import com.phidget22.RFIDTagEvent;
import com.phidget22.RFIDTagListener;
import com.phidget22.RFIDTagLostEvent;
import g4_client.wrk.Wrk;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author Kevin Martin
 * @version 1.0
 * @created 13-nov.-2023 13:34:37
 */
public class WrkPhidget /*extends Listener*/ {

    private ItfWrkPhidget refWrk;
    private RFID rfid;
    private final static int VINT_RFID_SERIAL = 452117;
    public final static int TEMPS_MAX_POUR_ESSAYER_DE_SE_CONNECTER = 5000;
    public final static int VINT_HUB_SERIAL = 683242;

    private CapacitiveTouch capacitiveTouch0;
    private CapacitiveTouch capacitiveTouch1;
    private CapacitiveTouch capacitiveTouch2;
    private CapacitiveTouch capacitiveTouch3;
    private CapacitiveTouch capacitiveTouch4;
    private CapacitiveTouch capacitiveTouch5;
    private CapacitiveTouch capacitiveTouch6;

     /**
     * Constructeur de la classe WrkPhidget.
     *
     * @param refWrk une référence à l'interface ItfWrkPhidget
     * @throws PhidgetException une exception est levée si la connexion avec l'RFID Phidget ne peut pas être établie.
     */
    public WrkPhidget(ItfWrkPhidget refWrk) throws PhidgetException {
        this.refWrk = refWrk;
        initializePhidget();

    }
    

    /**
     * Initialise les objets CapacitiveTouch. Pour le phidget TouchKeyPad
     *
     * @throws PhidgetException une exception est levée si la connexion avec les objets CapacitiveTouch ne peut pas être établie.
     */
    public void initializePhidget() throws PhidgetException {
        capacitiveTouch0 = new CapacitiveTouch();
            capacitiveTouch1 = new CapacitiveTouch();
            capacitiveTouch2 = new CapacitiveTouch();
            capacitiveTouch3 = new CapacitiveTouch();
            capacitiveTouch4 = new CapacitiveTouch();
            capacitiveTouch5 = new CapacitiveTouch();
            capacitiveTouch6 = new CapacitiveTouch();

            capacitiveTouch0.setChannel(0);
            capacitiveTouch1.setChannel(1);
            capacitiveTouch2.setChannel(2);
            capacitiveTouch3.setChannel(3);
            capacitiveTouch4.setChannel(4);
            capacitiveTouch5.setChannel(5);
            capacitiveTouch6.setChannel(6);
    }

    /**
     *
     * Méthode permettant de connecter les Phidgets.
     *
     * @return boolean : true si la connexion a réussi, false sinon.
     */
    public boolean connecter() {
        boolean resultat = false;

        try {
            demarrerRFID();
            touchKeypad();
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
     * @throws PhidgetException une exception est levée si la connexion avec
     * l'RFID Phidget ne peut pas être établie.
     *
     */
    private void demarrerRFID() throws PhidgetException {
        if (rfid == null) {

            //RFID
            rfid = new RFID();
            //RFID
            rfid.setDeviceSerialNumber(VINT_RFID_SERIAL);
            rfid.addTagListener((RFIDTagEvent e) -> {
                System.out.println("RFID: " + e.getTag() + " carte détectée !");
                refWrk.receiveidBadge(e.getTag());
            });

            rfid.addTagLostListener((RFIDTagLostEvent e) -> {
                System.out.println("RFID: " + e.getTag() + "déconnecté");
                refWrk.receiveidBadge("nokBadge");

            });
            rfid.open(TEMPS_MAX_POUR_ESSAYER_DE_SE_CONNECTER);
        }
    }

    /**
     *
     * Méthode pour fermer les connexions avec les Phidgets.
     *
     * @param obj Objet Phidget à fermer
     */
    private void fermerPhidget(PhidgetBase obj) {
        if (obj != null) {
            try {
                obj.close();
            } catch (Exception e) {
            }
        }
    }

    /**
     *
     * Méthode pour terminer les connexions avec les Phidgets.
     */
    public void terminer() {
        fermerPhidget(rfid);
        rfid = null;
        closeTouchKeypad();
    }

    /**
     * Configure les objets CapacitiveTouch pour détecter les touches appuie et relachée sur le touchKeyPad.
     *
     * @throws PhidgetException une exception est levée si la connexion avec les objets CapacitiveTouch ne peut pas être établie.
     */
    public void touchKeypad() {
        try {
            

            //////////////////// touche 0 ////////////////////////////////////////////
            capacitiveTouch0.addTouchListener(new CapacitiveTouchTouchListener() {
                public void onTouch(CapacitiveTouchTouchEvent e) {
                    if (e.getTouchValue() == 1.00) {
                        //System.out.println("rentrer");
                        refWrk.receiveKeypad("0");
                        
                    }
                }
            });
            capacitiveTouch0.addTouchEndListener(new CapacitiveTouchTouchEndListener() {
                public void onTouchEnd(CapacitiveTouchTouchEndEvent e) {
                    //System.out.println("stop");
                }
            });
            
            //////////////////// touche 1 ////////////////////////////////////////////
            capacitiveTouch1.addTouchListener(new CapacitiveTouchTouchListener() {
                public void onTouch(CapacitiveTouchTouchEvent e) {
                    if (e.getTouchValue() == 1) {
                        //System.out.println("sortir");
                        refWrk.receiveKeypad("1");
                    }
                }
            });
            capacitiveTouch1.addTouchEndListener(new CapacitiveTouchTouchEndListener() {
                public void onTouchEnd(CapacitiveTouchTouchEndEvent e) {
                    //System.out.println("stop");
                }
            });

            //////////////////// touche 2 ////////////////////////////////////////////
            capacitiveTouch2.addTouchListener(new CapacitiveTouchTouchListener() {
                public void onTouch(CapacitiveTouchTouchEvent e) {
                    if (e.getTouchValue() == 1) {
                        //System.out.println("stream");
                        refWrk.receiveKeypad("2");
                    }
                }
            });
            capacitiveTouch2.addTouchEndListener(new CapacitiveTouchTouchEndListener() {
                public void onTouchEnd(CapacitiveTouchTouchEndEvent e) {
                    //System.out.println("stop");
                }
            });

            //////////////////// touche 3 ////////////////////////////////////////////
            capacitiveTouch3.addTouchListener(new CapacitiveTouchTouchListener() {
                public void onTouch(CapacitiveTouchTouchEvent e) {
                    if (e.getTouchValue() == 1) {
                        //System.out.println("camUp");
                        refWrk.receiveKeypad("3");
                    }
                }
            });
            capacitiveTouch3.addTouchEndListener(new CapacitiveTouchTouchEndListener() {
                public void onTouchEnd(CapacitiveTouchTouchEndEvent e) {
                    //System.out.println("stop");
                    refWrk.receiveKeypad("camStop");
                }
            });

            //////////////////// touche 4 ////////////////////////////////////////////
            capacitiveTouch4.addTouchListener(new CapacitiveTouchTouchListener() {
                public void onTouch(CapacitiveTouchTouchEvent e) {
                    if (e.getTouchValue() == 1) {
                        //System.out.println("camDown");
                        refWrk.receiveKeypad("4");
                    }
                }
            });
            capacitiveTouch4.addTouchEndListener(new CapacitiveTouchTouchEndListener() {
                public void onTouchEnd(CapacitiveTouchTouchEndEvent e) {
                    //System.out.println("stop");
                    refWrk.receiveKeypad("camStop");
                }
            });

            //////////////////// touche 5 ////////////////////////////////////////////
            capacitiveTouch5.addTouchListener(new CapacitiveTouchTouchListener() {
                public void onTouch(CapacitiveTouchTouchEvent e) {
                    if (e.getTouchValue() == 1) {
                        //System.out.println("unTour");
                        refWrk.receiveKeypad("5");
                    }
                }
            });
            capacitiveTouch5.addTouchEndListener(new CapacitiveTouchTouchEndListener() {
                public void onTouchEnd(CapacitiveTouchTouchEndEvent e) {
                    refWrk.receiveKeypad("stop");
                }
            });

            //////////////////// touche 6 ////////////////////////////////////////////
            capacitiveTouch6.addTouchListener(new CapacitiveTouchTouchListener() {
                public void onTouch(CapacitiveTouchTouchEvent e) {
                    if (e.getTouchValue() == 1) {
                        //System.out.println("prendrePhoto");
                        refWrk.receiveKeypad("prendrePhoto");
                    }
                }
            });
            capacitiveTouch6.addTouchEndListener(new CapacitiveTouchTouchEndListener() {
                public void onTouchEnd(CapacitiveTouchTouchEndEvent e) {
                    //System.out.println("stop");
                }
            });

            capacitiveTouch0.open(5000);
            capacitiveTouch1.open(5000);
            capacitiveTouch2.open(5000);
            capacitiveTouch3.open(5000);
            capacitiveTouch4.open(5000);
            capacitiveTouch5.open(5000);
            capacitiveTouch6.open(5000);

        } catch (PhidgetException ex) {
            System.out.println(ex);
        }
    }

     /**
     * Ferme les connexions avec les objets CapacitiveTouch.
     * 
     * @throws PhidgetException une exception est levée si la connexion avec l'un des objets CapacitiveTouch ne peut pas être fermée.
     */
    public void closeTouchKeypad() {
        try {
            capacitiveTouch0.close();
            capacitiveTouch1.close();
            capacitiveTouch2.close();
            capacitiveTouch3.close();
            capacitiveTouch4.close();
            capacitiveTouch5.close();
            capacitiveTouch6.close();
        } catch (PhidgetException ex) {
            System.out.println(ex);
        }
    }

}//end WrkPhidget
