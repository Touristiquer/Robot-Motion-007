/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package g4_client.ihm;

import g4_client.ctrl.Ctrl;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.ResourceBundle;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.Tab;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.image.WritableImage;

/**
 * FXML Controller class
 *
 * @author Kevin Martin
 */
public class ItfviewController implements Initializable {

    private ItfItfviewCtrl refCtrl;
    private boolean isConnected = false;

    @FXML
    private TextField srvIP;
    @FXML
    private Button btnConnect;
    @FXML
    private Button btnDeconnect;
    @FXML
    private Tab tabSrvConnect;
    @FXML
    private Tab tabRFID;
    @FXML
    private Label idBadge;
    @FXML
    private Tab tabItfUser;
    @FXML
    private ImageView showStream;
    @FXML
    private ListView<Integer> lstPhotos;
    @FXML
    private ImageView showImg;
    @FXML
    private Button btnHelp;
    @FXML
    private Button btnLeap;
    @FXML
    private Label datePhoto;
    @FXML
    private Label lblPatienter;

    public ItfviewController() {

    }

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
    }

    public void initItf() {
        tabItfUser.setDisable(true);
        tabRFID.setDisable(true);
        btnDeconnect.setDisable(true);
        btnConnect.setDisable(false);
        lblPatienter.setVisible(false);
    }

    @FXML
    private void onBtnConnectClicked(ActionEvent event) {
        int port = 8000;
        String ip = srvIP.getText();
        btnConnect.setDisable(true);
        lblPatienter.setVisible(true);

        new Thread(() -> {
            isConnected = refCtrl.connect(port, ip);

            Platform.runLater(() -> {
                if (isConnected) {
                    tabRFID.setDisable(false);
                    btnDeconnect.setDisable(false);
                    lblPatienter.setVisible(false);
                    System.out.println("co");
                } else {
                    System.out.println("pas co");
                    btnConnect.setDisable(false);
                    lblPatienter.setVisible(false);
                }
            });
        }).start();

    }

    @FXML
    private void onBtnDeconnectClicked(ActionEvent event) {
        if (isConnected == true) {
            refCtrl.deconnect();
            tabItfUser.setDisable(true);
            tabRFID.setDisable(true);
            btnConnect.setDisable(false);
            btnDeconnect.setDisable(true);
        } else {
            System.out.println("Srv pas connecté");
        }
    }

    public void setRefCtrl(Ctrl ctrl) {
        this.refCtrl = ctrl;
    }

    @FXML
    private void onBtnHelpClicked(ActionEvent event) {

    }

    @FXML
    private void onBtnLeapClicked(ActionEvent event) {
        refCtrl.calibrerLeap();
    }

    public void setShowStream(WritableImage wr) {
        showStream.setImage(wr);
    }

    public void setShowBadge(String idBadge) {
        if (idBadge == "nokBadge") {
            Platform.runLater(() -> {
                this.idBadge.setText("idBadge : ");
                tabItfUser.setDisable(true);
            });
        } else if (idBadge == "Badge non autorisé") {
            Platform.runLater(() -> {
                this.idBadge.setText("idBadge : " + idBadge);
                tabItfUser.setDisable(true);
            });
        } else {
            Platform.runLater(() -> {
                this.idBadge.setText("idBadge : Badge autorisé");
                tabItfUser.setDisable(false);
            });
        }

    }

    public void showPhotos(List<Integer> photos) {
        lstPhotos.getItems().setAll(photos);
        lstPhotos.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                showImg(refCtrl.demImg(newValue));
            }
        });
    }

    public void showImg(WritableImage img) {
        showImg.setImage(img);
    }

    public void createDatePhoto(Date date) {
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
        String formattedDate = sdf.format(date);
        if (date != null) {
            datePhoto.setText("Photo prise le : " + formattedDate);
        }
    }

    public void userCo(String message) {
        System.out.println(message + "Message depuis ihmController");
        if ("okBadge".equals(message)) {
            tabItfUser.setDisable(false);
            
        } else {
            tabItfUser.setDisable(true);
            setShowBadge("Badge non autorisé");
        }
    }

}
