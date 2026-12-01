package g4_server.ctrl;

import g4_server.exceptions.MyDBException;

/**
 *
 * @author Romain Benedetti
 */
public interface ICtrlIhm {

    public void demarrerServeur();

    public void arreterServeur();

    public void dbDeconnectee();

    public void connectToRobot();

    public void deconnectRobot();

    public void ajouterBadge();

    public void supprimerBadge();
    
    public void quitter();

}
