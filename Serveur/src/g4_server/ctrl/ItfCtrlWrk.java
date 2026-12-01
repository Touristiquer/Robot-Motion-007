package g4_server.ctrl;

import java.util.List;

/**
 * @author Romain Benedetti
 * @version 1.0
 * @created 13-nov.-2023 10:50:19
 */
public interface ItfCtrlWrk {

    public void showImage(byte[] wr);

    public void getSuccessfulPopup(String header, String msg);

    public void showBadge(String idBadge);

    public void listeIds(List<String> id);

}
