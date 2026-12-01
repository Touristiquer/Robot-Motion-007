package g4_client.wrk.udp;

import g4_client.wrk.Wrk;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.SocketException;
import javax.imageio.ImageIO;

/**
 * @author Kevin Martin
 * @version 1.0
 * @created 13-nov.-2023 13:34:37
 */
public class ClientUDP extends Thread {

    private ITFWrkClientUDP refWrk;

    private DatagramSocket socket;
    private volatile boolean running;
    private byte[] buf = new byte[65000];
    private byte[] photo;
    //DatagramSocket ds;

    /**
     * Constructeur de la classe ClientUDP.
     *
     * @param refWrk une référence à l'interface ITFWrkClientUDP
     * @throws SocketException une exception est levée si une erreur se produit lors de la création du socket UDP
     */
    public ClientUDP(Wrk refWrk) throws SocketException {
        super("UDP Listener");
        socket = new DatagramSocket(3945);
        this.refWrk = refWrk;
    }
    
     /**
     * Exécute la boucle principale du thread.
     * 
     * Reçoit les paquets UDP contenant des images, les convertit en BufferedImage et les transmet à la méthode recevoirImage de l'interface ITFWrkClientUDP.
     */
    @Override
    public void run() {
        running = true;

        while (running) {
            try {

                DatagramPacket dp = new DatagramPacket(buf, buf.length);
                socket.receive(dp);
                photo = dp.getData();
                BufferedImage i = ImageIO.read(new ByteArrayInputStream(dp.getData()));

                refWrk.recevoirImage(i);

            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        socket.close();
    }
    
    /**
     * Définit l'état d'exécution du thread.
     *
     * @param run true pour démarrer le thread, false pour l'arrêter
     */
    public void setRunning(boolean run) {
        running = run;
    }
    
    /**
     * Récupère la dernière photo reçue.
     *
     * @return le tableau d'octets représentant la photo
     */
    public byte[] stockerPhoto(){
        return photo;
    }
}//end ClientUDP
