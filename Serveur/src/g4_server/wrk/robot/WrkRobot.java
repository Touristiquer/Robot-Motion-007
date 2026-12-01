package g4_server.wrk.robot;

import ch.emf.info.robot.links.Robot;
import ch.emf.info.robot.links.bean.RobotState;
import ch.emf.info.robot.links.exception.UnreachableRobotException;
import g4_server.wrk.ItfWrkRobot;
import g4_server.wrk.Wrk;

/**
 * La classe WrkRobot représente l la communication avec le robot. Elle étend la
 * classe Thread pour permettre l'exécution asynchrone des opérations du robot.
 *
 * @author Romain Benedetti
 * @version 1.0
 * @created 13-nov.-2023 10:50:19
 */
public class WrkRobot extends Thread {

    private ItfWrkRobot refWrkRobot;
    private Robot robot;

    private final int ID = 43267; // Identifiant du robot
    private final int PWD = 100165675; // Mot de passe du robot
    private String ip = "10.19.2.67"; // Adresse IP du robot

    private boolean running; // Indicateur d'état du travailleur robot
    private boolean isConnected; // Indicateur d'état de la connexion avec le robot

    /**
     * Constructeur de la classe WrkRobot.
     *
     * @param refWrkRobot Une référence vers l'interface du travailleur robot.
     */
    public WrkRobot(Wrk refWrkRobot) {
        robot = new Robot();
        this.refWrkRobot = refWrkRobot;
    }

    /**
     * Modifie l'état d'exécution du travailleur robot.
     *
     * @param running Le nouvel état d'exécution du travailleur robot.
     */
    public void setRunning(boolean running) {
        this.running = running;
    }

    /**
     * Méthode exécutée lors du démarrage du thread. Elle gère la communication
     * avec le robot et indique en cas de succès ou d'erreur.
     */
    @Override
    public void run() {
        running = true;
        while (running && !isInterrupted()) {
            if (isConnected) {
                if (robot.isConnected()) {
                    byte[] img = robot.getLastImage();
                    refWrkRobot.compressImage(img);
                } else {
                    isConnected = false;
                }
            } else {
                try {
                    robot.connect(ip, ID, PWD);
                    isConnected = true;
                } catch (UnreachableRobotException e) {
                    System.out.println("La connexion au robot a échoué.");
                }
            }
        }
    }

    // Méthodes pour contrôler les mouvements du robot
    public void left() {
        robot.setRightSpeed((short) 800);
        robot.setLeftSpeed((short) 200);
    }

    public void right() {
        robot.setRightSpeed((short) 200);
        robot.setLeftSpeed((short) 800);
    }

    public void forward() {
        robot.setRightSpeed((short) 999);
        robot.setLeftSpeed((short) 999);
    }

    public void backward() {
        robot.setRightSpeed((short) -999);
        robot.setLeftSpeed((short) -999);
    }

    public void stopRobot() {
        robot.setRightSpeed((short) 0);
        robot.setLeftSpeed((short) 0);
    }

    public void dock() {
        robot.dock();
    }

    public void undock() {
        robot.undock();
    }

    // Méthodes pour contrôler la caméra du robot
    public void cameraUp() throws InterruptedException {
        robot.setHeadDirection(RobotState.HeadDirection.UP);
    }

    public void cameraDown() throws InterruptedException {
        robot.setHeadDirection(RobotState.HeadDirection.DOWN);
    }

    public void cameraStop() {
        robot.setHeadDirection(RobotState.HeadDirection.NONE);
    }

    // Méthodes pour d'autres commandes du robot
    public void standUp() {
        robot.standUp();
    }

    public void setWrk(ItfWrkRobot refWrk) {
        this.refWrkRobot = refWrk;
    }

    public void tourne() {
        robot.setRightSpeed((short) -900);
        robot.setLeftSpeed((short) 900);
    }
}
