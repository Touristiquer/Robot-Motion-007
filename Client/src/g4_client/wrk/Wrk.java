package g4_client.wrk;

import com.leapmotion.leap.Controller;
import com.phidget22.PhidgetException;
import g4_client.beans.Photo;
import g4_client.ctrl.Ctrl;
import g4_client.wrk.tcp.ClientTCP;
import g4_client.wrk.udp.ClientUDP;
import g4_client.ctrl.ItfCtrlWrk;
import g4_client.exceptions.DBException;
import g4_client.wrk.leapMotion.WrkLeapMotion;
import g4_client.wrk.phidget.WrkPhidget;
import g4_client.wrk.tcp.ITFWrkClientTCP;
import g4_client.wrk.phidget.ItfWrkPhidget;
import g4_client.wrk.leapMotion.ItfWrkLeapMotion;
import g4_client.wrk.udp.ITFWrkClientUDP;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.net.SocketException;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.scene.image.PixelWriter;
import javafx.scene.image.WritableImage;
import javax.imageio.ImageIO;

/**
 * @author Kevin Martin
 * @version 1.0
 * @created 13-nov.-2023 13:34:37
 */
public class Wrk implements ITFWrkClientTCP, ItfWrkPhidget, ItfWrkLeapMotion, ITFWrkClientUDP, ItfWrkCtrl {

    private ClientTCP refClientTCP;
    private ClientUDP refClientUDP;
    private ItfCtrlWrk refCtrl;
    private WrkDB refWrkDB;
    private WrkLeapMotion refWrkLeapMotion;
    private WrkPhidget refWrkPhidget;
    Controller controller;
    WrkLeapMotion listener;

    /**
     * Constructeur de la classe Wrk. Initialise les références vers les
     * différents composants de l'application et se connecte à la base de
     * données.
     *
     * @exception PhidgetException si une erreur Phidget se produit
     */
    public Wrk() throws PhidgetException {
        refClientTCP = new ClientTCP(this);
        this.refWrkPhidget = new WrkPhidget(this);
        controller = new Controller();
        listener = new WrkLeapMotion(this);
        this.refWrkLeapMotion = listener;
        controller.addListener(listener);
        try {
            refClientUDP = new ClientUDP(this);
        } catch (SocketException e) {
            e.printStackTrace();
        }
        refWrkDB = new WrkDB();
    }

    /**
     * Connecte à la base de données.
     *
     * @param pu nom de l'unité de persistance
     * @exception DBException si une erreur avec la base de données se produit
     */
    public void dbConnectee(String pu) throws DBException {
        refWrkDB.dbConnectee(pu);
    }

    /**
     * Déconnecte de la base de données.
     *
     * @exception DBException si une erreur avec la base de données se produit
     */
    public void dbDeconnectee() throws DBException {
        refWrkDB.dbDeconnectee();
    }

    /**
     * Méthode appelée lorsqu'un identifiant de badge est reçu. Envoie
     * l'identifiant au client TCP.
     *
     * @param idBadge identifiant du badge
     */
    @Override
    public void receiveidBadge(String idBadge) {
        if (idBadge == "nokBadge") {
            showBadge(idBadge);
        }
        refClientTCP.ecrireMessage(idBadge);
    }

    /**
     * Méthode appelée lorsqu'une position de main est reçue. Envoie la position
     * au client TCP.
     *
     * @param handPosition position de la main
     */
    @Override
    public void receiveLeap(String handPosition) {
        refClientTCP.ecrireMessage(handPosition);
    }

    /**
     * Méthode appelée lorsqu'une image est reçue. Transforme l'image en
     * WritableImage et l'envoie au contrôleur.
     *
     * @param image image reçue
     */
    @Override
    public void recevoirImage(BufferedImage image) {
        WritableImage wr;
        wr = new WritableImage(image.getWidth(), image.getHeight());
        PixelWriter pw = wr.getPixelWriter();
        for (int x = 0; x < image.getWidth(); x++) {
            for (int y = 0; y < image.getHeight(); y++) {
                pw.setArgb(x, y, image.getRGB(x, y));
            }
        }
        refCtrl.showImage(wr);
    }

    /**
     * Connecte au serveur TCP et UDP, connecte au Phidget et à la base de
     * données, et récupère la liste des photos stockées dans la base de
     * données.
     *
     * @param port numéro de port du serveur TCP
     * @param ip adresse IP du serveur TCP
     * @return true si la connexion s'est effectuée avec succès, false sinon
     */
    @Override
    public boolean connect(int port, String ip) {
        boolean ok = false;

        ok = refClientTCP.seConnecterAuServeur(ip, port);
        //ok = true;
        if (ok == true) {

            refClientUDP.start();
            refWrkPhidget.connecter();
            refClientTCP.start();
            try {
                dbConnectee("G4_ClientPU");
            } catch (DBException ex) {
                System.out.println("erreur de connection à la db " + ex);
            }
            if (refWrkDB.dbEstConnectee() == true) {
                try {
                    refCtrl.listePhotos(lireListPhotos());
                } catch (DBException ex) {
                    System.out.println(ex.getMessage());
                }
            }
        }

        return ok;
    }

    /**
     * Déconnecte du serveur TCP et UDP, du Phidget et de la base de données.
     */
    @Override
    public void deconnect() {
        refWrkPhidget.terminer();
        if (controller != null) {
            controller.removeListener(listener);
            controller = null;
        }
        try {
            refClientUDP.setRunning(false);
            refClientUDP.join();
            refClientUDP = null;
            refClientTCP.setRunning(false);
            refClientTCP.seDeconnecter();
            refClientTCP.join();
            refClientTCP = null;
            refWrkDB.dbDeconnectee();
            System.gc();
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        } catch (DBException ex) {
            System.out.println(ex.getMessage());
        }
    }

    /**
     * Lance la calibration du Leap Motion.
     */
    @Override
    public void calibrerLeap() {
        refWrkLeapMotion.calibrerLeap(0);
    }

    /**
     * Définit la référence vers le contrôleur.
     *
     * @param refCtrl référence vers le contrôleur
     */
    public void setRefCtrl(Ctrl refCtrl) {
        this.refCtrl = refCtrl;
    }

    /**
     * Affiche un message d'identification du badge.
     *
     * @param idBadge identifiant du badge
     */
    @Override
    public void showBadge(String idBadge) {
        refCtrl.showBadge(idBadge);
    }

    /**
     * Méthode appelée lorsqu'une action sur le touchPad est reçue. Si l'action
     * est "prendrePhoto", stocke une photo dans la base de données. Sinon,
     * envoie l'action au client TCP.
     *
     * @param action action reçue
     */
    @Override
    public void receiveKeypad(String action) {
        System.out.println(action);
        if (action == "prendrePhoto") {
            try {
                stockerPhoto();
            } catch (DBException ex) {
                System.out.println("erreur lors du stockage de la photo " + ex.getMessage());
            }
        } else {
            refClientTCP.ecrireMessage(action);
        }
    }

    /**
     * Stocke une photo dans la base de données et met à jour la liste des
     * photos affichée dans le contrôleur.
     *
     * @exception DBException si une erreur avec la base de données se produit
     */
    public void stockerPhoto() throws DBException {
        byte[] photo = refClientUDP.stockerPhoto();
        Date dateActuelle = new Date(Calendar.getInstance().getTime().getTime());
        Photo photoStock = new Photo(photo, dateActuelle, null);
        refWrkDB.ajouterPhoto(photoStock);
        refCtrl.listePhotos(lireListPhotos());
    }

    /**
     * Lit la liste des photos stockées dans la base de données et renvoie une
     * liste des identifiants des photos.
     *
     * @return liste des identifiants des photos stockées dans la base de
     * données
     * @exception DBException si une erreur avec la base de données se produit
     */
    public List<Integer> lireListPhotos() throws DBException {
        List<Integer> lstPhotos = new ArrayList<>();
        List<Photo> lst = refWrkDB.lireListePhotos();
        for (Photo photo : lst) {
            lstPhotos.add(photo.getPKPhoto());
        }
        return lstPhotos;
    }

    /**
     * Récupère l'image correspondant à l'identifiant de photo spécifié dans la
     * base de données et renvoie cette image sous forme de WritableImage.
     *
     * @param pkPhoto identifiant de la photo à récupérer
     * @return image correspondant à l'identifiant spécifié sous forme de
     * WritableImage
     * @exception DBException si une erreur avec la base de données se produit
     */
    @Override
    public WritableImage demImg(Integer pkPhoto) {
        Photo select = new Photo();
        WritableImage wr = null;
        try {
            select = refWrkDB.dbLirePhoto(pkPhoto);
            sendDatePhoto(select.getDateCreation());
            BufferedImage image = ImageIO.read(new ByteArrayInputStream(select.getPhoto()));
            wr = new WritableImage(image.getWidth(), image.getHeight());
            PixelWriter pw = wr.getPixelWriter();
            for (int x = 0; x < image.getWidth(); x++) {
                for (int y = 0; y < image.getHeight(); y++) {
                    pw.setArgb(x, y, image.getRGB(x, y));
                }
            }
        } catch (DBException ex) {
            System.out.println(ex.getMessage());
        } catch (IOException ex) {

        }
        return wr;
    }

    /**
     * Envoie une demande de la date d'une photos prises au contrôleur.
     *
     * @param date La date à laquelle les photos ont été prises.
     */
    public void sendDatePhoto(Date date) {
        refCtrl.sendDatePhoto(date);
    }

    /**
     * Envoie un message id du badge de connexion d'un utilisateur au
     * contrôleur.
     *
     * @param message Le message de notification.
     */
    @Override
    public void userCo(String message) {
        refCtrl.userCo(message);
    }

}//end Wrk
