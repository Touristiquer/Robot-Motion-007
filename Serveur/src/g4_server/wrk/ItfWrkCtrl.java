package g4_server.wrk;

import g4_server.exceptions.MyDBException;

/**
 *
 * @author Romain Benedetti
 */
public interface ItfWrkCtrl {

    public void demarrerServeur();

    public void arreterServeur();

    public void connectRobot();

    public void deconnectRobot();

    public void ajouterBadge();

    public void supprimerBadge();

    public void quitter();

    public void showBadge(String idBadge);

}
