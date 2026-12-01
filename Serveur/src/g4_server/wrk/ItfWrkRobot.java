package g4_server.wrk;

/**
 * @author benedettir
 * @version 1.0
 * @created 13-nov.-2023 10:50:19
 */
public interface ItfWrkRobot {

    void send(byte[] image);

    void compressImage(byte[] image);
}
