package g4_client.wrk.leapMotion;


/**
 * @author eggera
 * @version 1.0
 * @created 13-nov.-2023 13:34:37
 */
public interface ItfWrkLeapMotion {

	/**
	 * 
	 * @param handPosition    handPosition
	 */
	public void receiveLeap(String handPosition);

}