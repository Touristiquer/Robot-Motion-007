package g4_client.wrk.phidget;


/**
 * @author Romain Benedetti, Kevin Martin
 * @version 1.0
 * @created 13-nov.-2023 13:34:37
 */
public interface ItfWrkPhidget {

	/**
	 * 
	 * @param idBadge    idBadge
	 */
	public void receiveidBadge(String idBadge);
        public void receiveKeypad(String action);

}