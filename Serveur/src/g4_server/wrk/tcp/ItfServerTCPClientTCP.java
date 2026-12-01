package g4_server.wrk.tcp;

/**
 * @author benedettir
 * @version 1.0
 * @created 13-nov.-2023 10:50:19
 */
public interface ItfServerTCPClientTCP {

    public void removeClient(ClientTCP aThis);

    public void recevoirMessage(String string);

    public void ecrireMessage(String msg);
}
