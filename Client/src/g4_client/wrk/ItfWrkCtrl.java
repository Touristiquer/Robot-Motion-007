package g4_client.wrk;


import javafx.scene.image.WritableImage;


/**
 * @author Kevin Martin
 * @version 1.0
 * @created 13-nov.-2023 13:34:37
 */
public interface ItfWrkCtrl {
    public boolean connect(int port, String ip);
    public void deconnect();
    public void calibrerLeap();
    public void showBadge(String idBadge);
    public WritableImage demImg(Integer pkPhoto);
}