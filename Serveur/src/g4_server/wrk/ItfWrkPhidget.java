package g4_server.wrk;

import com.phidget22.RFID;

/**
 * @author Romain Benedetti
 * @version 1.0
 * @created 13-nov.-2023 10:50:19
 */
public interface ItfWrkPhidget {
    
    public void receiveidBadge(String idBadge);

}
