package g4_server.ihm;

import java.util.List;
import javafx.scene.image.Image;
import javafx.scene.image.WritableImage;

/**
 * @author Romain Benedetti, Kevin Martin
 * @version 1.0
 * @created 13-nov.-2023 10:50:19
 */
public interface ItfIhmCtrl {

    public void showImage(byte[] wr);

    public void setShowBadge(String idBadge);

    public void showIds(List<String> id);

}
