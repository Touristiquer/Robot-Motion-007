package g4_server.wrk;

/**
 * @author Romain Benedetti
 * @version 1.0
 * @created 13-nov.-2023 10:50:19
 */
public interface ItfWrkRobot {

    void send(byte[] image);

    void compressImage(byte[] image);
}
