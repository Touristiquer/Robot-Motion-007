package g4_client.wrk.leapMotion;

import com.leapmotion.leap.Controller;
import com.leapmotion.leap.Frame;
import com.leapmotion.leap.Hand;
import com.leapmotion.leap.Listener;
import com.leapmotion.leap.Vector;
import g4_client.wrk.Wrk;

/**
 * @author Kevin Martin
 * @version 1.0
 * @created 13-nov.-2023 13:34:37
 */
public class WrkLeapMotion extends Listener {

    private ItfWrkLeapMotion refWrk;

    public static int HAUTEUR_ECRAN = 0;
    public static int MILIEU_ECRAN = 0;
    private String mouvement;
    private String mouvementASend;

    /**
     * Constructeur de la classe WrkLeapMotion. Initialise une référence vers la classe Wrk.
     * @param refWrk La référence vers la classe Wrk.
     */
    public WrkLeapMotion(Wrk refWrk) {
        this.refWrk = refWrk;
    }

     /**
     * Écouteur de l'événement onFrame du Leap Motion. Qui nous permet de détécter une main devant la leap motion et envoie au wrk la direction à envoyer au serveur.
     * @param controller Le contrôleur Leap Motion.
     */
    public void onFrame(Controller controller) {
        Frame frame = controller.frame();
        for (Hand hand : frame.hands()) {
            Vector handPosition = hand.palmPosition();

            if (HAUTEUR_ECRAN < 250/* && (HAUTEUR_ECRAN > 1200)*/) {
                calibrerLeap((int) handPosition.getY());
                System.out.println(HAUTEUR_ECRAN);
            } else {
                if (((handPosition.getY() > MILIEU_ECRAN - 49) && (handPosition.getY() < MILIEU_ECRAN + 49)) && ((handPosition.getX() < 49) && (handPosition.getX() > -49))) {
                    mouvement = "stop";
                } else {
                    if (handPosition.getY() < MILIEU_ECRAN - 50) {
                        //System.out.println("Recule");
                        mouvement = "Recule";
                        //refWrk.receiveLeap("Recule");
                    } else if (handPosition.getY() > MILIEU_ECRAN + 50) {
                        //System.out.println("Avance");
                        mouvement = "Avance";
                        //refWrk.receiveLeap("Avance");
                    }
                    if (handPosition.getX() < -50) {
                        //System.out.println("Gauche");
                        mouvement = "Gauche";
                        //refWrk.receiveLeap("Gauche");
                    } else if (handPosition.getX() > 50) {
                        //System.out.println("Droite");
                        mouvement = "Droite";
                        //refWrk.receiveLeap("Droite");
                    }
                }
                if (!mouvement.equals(mouvementASend)) {
                    mouvementASend = mouvement;
                    refWrk.receiveLeap(mouvementASend);
                    System.out.println(mouvementASend);
                }
            }
        }
    }

    /**
     * Calibre la leap par rapport à la hauteur de l'écran.
     * @param handPos La position de la main.
     */
    public void calibrerLeap(int handPos) {
        HAUTEUR_ECRAN = handPos;
        MILIEU_ECRAN = HAUTEUR_ECRAN / 2;
    }

}//end WrkLeapMotion
