/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package g4_client.ihm;

import javafx.scene.image.WritableImage;



/**
 *
 * @author Kevin Martin
 */
public interface ItfItfviewCtrl {
    public boolean connect(int port, String ip);
    public void deconnect();
    public void calibrerLeap();
    public WritableImage demImg(Integer pkPhoto);
}
