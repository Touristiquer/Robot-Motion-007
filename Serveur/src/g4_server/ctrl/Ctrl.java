package g4_server.ctrl;

import g4_server.exceptions.MyDBException;
import g4_server.helper.JfxPopup;
import g4_server.ihm.Ihm;
import g4_server.ihm.InterfaceController;
import g4_server.ihm.ItfIhmCtrl;
import g4_server.wrk.ItfWrkCtrl;
import g4_server.wrk.Wrk;
import java.util.List;
import javafx.application.Platform;
import javafx.scene.image.Image;
import javafx.scene.image.WritableImage;

/**
 * @author Romain Benedetti, Kevin Martin
 * @version 1.0
 * @created 13-nov.-2023 10:50:19
 */
public class Ctrl implements ICtrlIhm, ItfCtrlWrk {

    public ItfIhmCtrl refIhm;
    public ItfWrkCtrl refWrk;

    /**
     *
     * @param refWrk
     */
    public Ctrl(Wrk refWrk, InterfaceController refIhm) {
        this.refWrk = refWrk;
        this.refIhm = refIhm;
        refWrk.setRefCtrl(this);
    }

    /**
     *
     * @param port
     */
    @Override
    public void demarrerServeur() {
        refWrk.demarrerServeur();
    }

    @Override
    public void arreterServeur() {
        refWrk.arreterServeur();
    }

    @Override
    public void connectToRobot() {
        refWrk.connectRobot();
    }

    @Override
    public void dbDeconnectee() {

    }

    @Override
    public void deconnectRobot() {
        refWrk.deconnectRobot();
    }

    public void quit() {

    }

    @Override
    public void getSuccessfulPopup(String header, String msg) {
        //JfxPopup.displayInformation("Succès", header, msg);
        System.out.println("success");
    }

    /**
     *
     * @param log
     */
    public void idConfirm(String log) {

    }

    public void setRefIhm(Ihm refIhm) {
        this.refIhm = (ItfIhmCtrl) refIhm;
    }

    public void setRefWrk(Wrk refWrk) {
        this.refWrk = refWrk;
    }

    @Override
    public void showImage(byte[] wr) {
        refIhm.showImage(wr);
    }

    @Override
    public void ajouterBadge() {
        refWrk.ajouterBadge();
    }

    @Override
    public void supprimerBadge() {
        refWrk.supprimerBadge();
    }

    @Override
    public void quitter() {
        refWrk.quitter();
    }

    @Override
    public void showBadge(String idBadge) {
        refIhm.setShowBadge(idBadge);
    }

    @Override
    public void listeIds(List<String> id) {
        refIhm.showIds(id);
    }

}
