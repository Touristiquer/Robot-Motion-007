package g4_client.ctrl;

import java.util.Date;
import java.util.List;
import javafx.scene.image.WritableImage;


/**
 * @author Romain Benedetti, Kevin Martin
 * @version 1.0
 * @created 13-nov.-2023 13:34:37
 */
public interface ItfCtrlWrk {
    public void showImage(WritableImage wr);
    public void showBadge(String idBadge);
    public void listePhotos(List<Integer> photos);
    public void showImg(WritableImage img);

    public void sendDatePhoto(Date date);

    public void userCo(String message);
}