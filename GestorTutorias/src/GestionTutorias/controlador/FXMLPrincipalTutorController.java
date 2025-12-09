/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package GestionTutorias.controlador;

import GestionTutorias.modelo.pojo.Usuario;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class FXMLPrincipalTutorController implements Initializable {

    @FXML
    private Label lbNombre;
    
    private Usuario usuarioSesion;

    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    public void inicializar(Usuario usuarioSesion){
        this.usuarioSesion = usuarioSesion;
        if (lbNombre != null && usuarioSesion != null) {
        lbNombre.setText("Tutor: " + usuarioSesion.getNombreCompleto());
        }
    }
    
    @FXML
    private void clicProblematicas(ActionEvent event) {
    }

    @FXML
    private void clicSalir(ActionEvent event) {
        try {
         
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/GestionTutorias/vista/FXMLInicioSesion.fxml"));
            Parent root = loader.load();
            Scene scene = new Scene(root);
            Stage stage = (Stage) lbNombre.getScene().getWindow();
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    @FXML
    private void clicRegistrarTutoria(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/GestionTutorias/vista/FXMLHorarios.fxml"));
            Parent root = loader.load();
            
            
            FXMLHorariosController controlador = loader.getController();
            controlador.inicializar(usuarioSesion.getIdUsuario());

            Scene scene = new Scene(root);
            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setScene(scene);
            stage.showAndWait();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    @FXML
    private void clicReporteTutoria(ActionEvent event) {
    }

    @FXML
    private void clicAsistenciaTutorado(ActionEvent event) {
    }
    
}
