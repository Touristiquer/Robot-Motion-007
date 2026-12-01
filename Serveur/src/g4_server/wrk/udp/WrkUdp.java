package g4_server.wrk.udp;

import java.io.IOException;
import java.net.*;

/**
 * La classe WrkUdp permet d'envoyer des données via le protocole UDP. Elle
 * fournit des méthodes pour envoyer des tableaux d'octets via UDP à l'adresse
 * IP du client avec son port spécifiés.
 *
 * @author Romain Benedetti
 * @version 1.0
 * @created 13-nov.-2023 10:50:19
 */
public class WrkUdp {

    private DatagramSocket ds; // DatagramSocket pour gérer la communication UDP
    private final String IP = "10.19.2.68"; // Adresse IP par défaut pour envoyer les paquets UDP
    private final int PORT = 3945; // Numéro de port pour envoyer en UDP

    /**
     * Construit une nouvelle classe WrkUdp et initialise le DatagramSocket.
     *
     * @throws SocketException si une erreur survient lors de la création du
     * DatagramSocket.
     */
    public WrkUdp() throws SocketException {
        ds = new DatagramSocket();
    }

    /**
     * Envoie un paquet UDP contenant le tableau d'octets spécifié à l'adresse
     * IP et au port prédéfinis.
     *
     * @param image Le tableau d'octets à envoyer en tant que paquet UDP.
     */
    public void send(byte[] image) {
        try {
            // Crée un DatagramPacket avec le tableau d'octets fourni, l'adresse IP de destination et le port
            DatagramPacket dp = new DatagramPacket(image, image.length, new InetSocketAddress(InetAddress.getByName(IP), PORT));

            // Envoie le DatagramPacket en utilisant le DatagramSocket
            ds.send(dp);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
