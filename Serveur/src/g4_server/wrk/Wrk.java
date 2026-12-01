package g4_server.wrk;

import g4_server.beans.Identification;
import g4_server.ctrl.Ctrl;
import g4_server.wrk.robot.WrkRobot;
import g4_server.wrk.tcp.ServerTCP;
import g4_server.wrk.udp.WrkUdp;
import g4_server.ctrl.ItfCtrlWrk;
import g4_server.database.exceptions.DBException;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.application.Platform;
import javax.imageio.ImageIO;

/**
 * La classe Wrk est responsable de la gestion des différents composants du
 * serveur. Elle implémente plusieurs interfaces pour assurer la communication
 * et la coordination entre le serveur TCP, le robot, la base de données, le
 * module Phidget, et d'autres fonctionnalités.
 *
 * @author Romain Benedetti
 * @version 1.0
 * @created 13-nov.-2023 10:50:19
 */
public class Wrk implements ItfWrkCtrl, ITFWrkServerTCP, ItfWrkRobot, ItfWrkPhidget {

    private WrkRobot robot;
    private ServerTCP serverTCP;
    private WrkDB wrkDB;
    private WrkPhidget wrkPhidget;
    private WrkUdp wrkUdp;
    private ItfCtrlWrk refCtrl;
    private boolean camOnOff;

    public final static String PU = "g4_serverPU";

    /**
     * Constructeur de la classe Wrk. Initialise les composants du serveur tels
     * que le serveur TCP, le robot, la base de données, etc.
     *
     * @throws SocketException En cas d'erreur lors de la création du socket.
     */
    public Wrk() throws SocketException {
        serverTCP = new ServerTCP(this);
        wrkUdp = new WrkUdp();
        wrkDB = new WrkDB();
        robot = new WrkRobot(this);
        camOnOff = true;
    }

    /**
     * La méthode demarrerServeur() est utilisée pour démarrer le serveur sur le
     * numéro de port spécifié. Si le serveur est démarré avec succès, un
     * message "Serveur démarré !" sera imprimé dans la console, sinon un
     * message "Serveur n'a pas pu être démarré !" sera imprimé.
     */
    @Override
    public void demarrerServeur() {
        if (serverTCP == null) {
            serverTCP = new ServerTCP(this);
        }
        serverTCP.demarrerServeur();
        serverTCP.start();
        try {
            wrkDB.dbConnecter(PU);
            wrkPhidget = new WrkPhidget(this);
        } catch (DBException ex) {
            System.out.println("Problème de connection");
        }
        try {
            refCtrl.listeIds(lireListIds());
        } catch (DBException ex) {
            System.out.println(ex.getMessage());
        }

    }

    /**
     * La méthode arreterServeur() est utilisée pour arrêter le serveur.
     */
    @Override
    public void arreterServeur() {
        serverTCP.setRunning(false);
        serverTCP.arreterServeur();
        try {
            wrkDB.dbDeconnectee();
            serverTCP.join();
            serverTCP = null;
        } catch (InterruptedException ex) {
            System.out.println(ex.getMessage());
        } catch (DBException ex) {
            System.out.println("Impossible de déconnecter la DB");
        }

        System.gc();
    }

    /**
     * Appelle la méthode qui va permettre la connection au robot.
     */
    public void connectRobot() {
        try {
            if (robot == null || !robot.isAlive()) {
                robot = new WrkRobot(this);
                robot.start();
            } else {
                System.out.println("Le robot est déjà connecté.");
            }
        } catch (Exception e) {
            System.out.println("Déjà connecté");
        }

    }

    /**
     * Méthode pour déconnecter le robot.
     */
    public void deconnectRobot() {
        if (robot != null) {
            robot.interrupt();
            try {
                robot.join();
                System.out.println("Déconnexion du robot");
                robot = null;
            } catch (InterruptedException ex) {
                System.out.println("Impossible de déconnecter le robot car : " + ex.getMessage());
            }
        }
    }

    /**
     * Méthode appelée lorsqu'il est nécessaire de quitter l'application. Arrête
     * le traitement du serveur, du robot et termine l'application.
     */
    @Override
    public void quitter() {
        // Arrêter le traitement du serveur
        if (serverTCP != null) {
            serverTCP.arreterServeur();
        }

        // Arrêter le traitement du robot
        if (robot != null) {
            robot.stopRobot();
        }

        // Terminer l'application
        Platform.exit();
        System.exit(0); // Assure que tous les threads sont correctement terminés.
    }

    /**
     * Méthode appelée lorsqu'une requête est reçue du client. La méthode traite
     * différentes commandes telles que le mouvement du robot, le contrôle de la
     * caméra, etc.
     *
     * @param requette La requête reçue du client.
     */
    @Override
    public void recevoirRequette(String requette) {
        switch (requette) {
            case "Avance":
                System.out.println("Le robot avance");
                robot.forward();
                break;
            case "Recule":
                System.out.println("Le robot Recule");
                robot.backward();
                break;
            case "Droite":
                System.out.println("Le robot Droite");
                robot.right();
                break;
            case "Gauche":
                System.out.println("Le robot Gauche");
                robot.left();
                break;
            case "stop":
                System.out.println("Le robot ne bouge plus");
                robot.stopRobot();
                break;
            case "0":
                System.out.println("Le robot rentre");
                robot.dock();
                break;
            case "1":
                System.out.println("Le robot sort");
                robot.undock();
                break;
            case "2":
                System.out.println("Le robot active/désactive la cam");
                if (camOnOff == true) {
                    camOnOff = false;
                } else {
                    camOnOff = true;
                }
                break;
            case "3":
                System.out.println("Le robot monte la cam");
                 {
                    try {
                        robot.cameraUp();

                    } catch (InterruptedException ex) {
                        Logger.getLogger(Wrk.class
                                .getName()).log(Level.SEVERE, null, ex);
                    }
                }
                break;
            case "4":
                System.out.println("Le robot decend la cam");
                 {
                    try {
                        robot.cameraDown();

                    } catch (InterruptedException ex) {
                        Logger.getLogger(Wrk.class
                                .getName()).log(Level.SEVERE, null, ex);
                    }
                }
                break;
            case "5":
                System.out.println("Le robot fait un 360 no scope");
                robot.tourne();

                break;
            case "camStop":
                System.out.println("La camera arrête de bouger");
                robot.cameraStop();
            default:
                System.out.println("Recoit un id");
                getidVerif(requette);
                break;
        }
    }

    /**
     * Méthode pour vérifier et récupérer un identifiant à partir de la base de
     * données.
     *
     * @param retour L'identifiant reçu.
     */
    public void getidVerif(String retour) {
        try {
            serverTCP.ecrireMessage(wrkDB.dbLireId(retour));

        } catch (DBException ex) {
            Logger.getLogger(Wrk.class
                    .getName()).log(Level.SEVERE, null, ex);
        }
    }

    /**
     * Méthode pour ajouter un badge à la base de données.
     */
    @Override
    public void ajouterBadge() {
        String badge = wrkPhidget.getIdBadge();
        if (badge != null) {
            try {
                wrkDB.dbCreerId(badge);
                refCtrl.listeIds(lireListIds());
            } catch (DBException ex) {
                System.out.println("Erreur lors de la création du badge :" + ex.getMessage());
            }
        } else {
            System.out.println("Pas de badge sur le lecteur !");
        }
    }

    /**
     * Méthode pour afficher les détails d'un badge.
     *
     * @param idBadge L'identifiant du badge.
     */
    @Override
    public void supprimerBadge() {
        String badge = wrkPhidget.getIdBadge();
        if (badge != null) {

            try {
                wrkDB.dbSupprimerId(badge);
                refCtrl.listeIds(lireListIds());
            } catch (DBException ex) {
                System.out.println("Erreur lors de la supression du badge :" + ex.getMessage());
            }
        } else {
            System.out.println("Pas de badge sur le lecteur !");
        }
    }

    /**
     * Méthode pour afficher les détails d'un badge.
     *
     * @param idBadge L'identifiant du badge.
     */
    @Override
    public void showBadge(String idBadge) {
        String badge = wrkPhidget.getIdBadge();
        refCtrl.showBadge(badge);
    }

    /**
     * Méthode appelée lors de la réception d'un identifiant de badge.
     *
     * @param idBadge L'identifiant du badge reçu.
     */
    @Override
    public void receiveidBadge(String idBadge) {
        showBadge(idBadge);
    }

    /**
     * Méthode pour lire la liste des identifiants à partir de la base de
     * données.
     *
     * @return Liste des identifiants disponibles.
     * @throws DBException En cas d'erreur lors de la lecture de la base de
     * données.
     */
    public List<String> lireListIds() throws DBException {
        List<String> lstIds = new ArrayList<>();
        List<Identification> lst = new ArrayList<>();
        lst = wrkDB.dbLireCompte();
        for (Identification id : lst) {
            lstIds.add(id.getId());
        }
        return lstIds;
    }

    /**
     * Méthode pour envoyer une image via UDP après compression.
     *
     * @param image Tableau d'octets représentant l'image.
     */
    public void send(byte[] image) {
        wrkUdp.send(image);
    }

    /**
     * Méthode interne pour convertir une image en tableau d'octets.
     *
     * @param image L'image à convertir.
     * @return Tableau d'octets représentant l'image.
     * @throws IOException En cas d'erreur lors de la conversion.
     */
    private static byte[] convertImageToBytes(BufferedImage image) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ImageIO.write(image, "jpg", byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    /**
     * Méthode pour compresser une image avant de l'envoyer.
     *
     * @param image Tableau d'octets représentant l'image à compresser.
     */
    @Override
    public void compressImage(byte[] image) {
        try {
            BufferedImage i = ImageIO.read(new ByteArrayInputStream(image));
            if (i != null) {
                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                ImageIO.write(i, "jpeg", baos);
                byte[] bytes = baos.toByteArray();
                if (bytes.length < 92000) {
                    send(bytes);
                    showImage(bytes);
                }
            }
        } catch (IOException e) {
        }

    }

    /**
     * Méthode pour afficher une image dans l'interface utilisateur.
     *
     * @param lastImage Tableau d'octets représentant la dernière image reçue.
     */
    public void showImage(byte[] lastImage) {
        refCtrl.showImage(lastImage);
    }

    public void setRefCtrl(Ctrl ctrl) {
        this.refCtrl = ctrl;
    }
}
