package g4_client.ctrl;

import g4_client.beans.Photo;
import g4_client.wrk.ItfWrkCtrl;
import g4_client.wrk.Wrk;
import javafx.scene.image.WritableImage;
import g4_client.ihm.ItfItfviewCtrl;
import g4_client.ihm.ItfviewController;
import java.util.Date;
import java.util.List;

/**
 * @author Romain Benedetti, Kevin Martin
 * @version 1.0
 * @created 13-nov.-2023 13:34:37
 */
public class Ctrl implements ItfCtrlWrk, ItfItfviewCtrl {

    private ItfWrkCtrl refWrk;
    private ItfviewController refIhm;

    public Ctrl() {

    }

    /**
     *
     * @param refWrk refWrk
     */
    public Ctrl(Wrk refWrk, ItfviewController refIhm) {
        this.refWrk = refWrk;
        refWrk.setRefCtrl(this);
        this.refIhm = refIhm;
    }

    /**
     *
     * @param port
     * @param ip ip
     */
    @Override
    public boolean connect(int port, String ip) {
        return refWrk.connect(port, ip);
    }

    /**
     *
     * @param pu pu
     */
    public void dbConnect(String pu) {

    }

    public void dbDeconnectee() {

    }

    @Override
    public void deconnect() {
        refWrk.deconnect();
    }

    @Override
    public void calibrerLeap() {
        refWrk.calibrerLeap();
    }

    @Override
    public void showImage(WritableImage wr) {
        refIhm.setShowStream(wr);
    }

    @Override
    public void showBadge(String idBadge) {
        refIhm.setShowBadge(idBadge);
    }

    @Override
    public void listePhotos(List<Integer> photos) {
        refIhm.showPhotos(photos);
    }

    @Override
    public void showImg(WritableImage img) {
        refIhm.showImg(img);
    }

    @Override
    public WritableImage demImg(Integer pkPhoto) {
        return refWrk.demImg(pkPhoto);
    }

    @Override
    public void sendDatePhoto(Date date) {
        refIhm.createDatePhoto(date);
    }

    @Override
    public void userCo(String message) {
        refIhm.userCo(message);
    }
    
}//end Ctrl
