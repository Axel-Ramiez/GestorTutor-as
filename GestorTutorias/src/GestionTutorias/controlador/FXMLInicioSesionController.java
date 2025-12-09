/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GestionTutorias.controlador;

import GestionTutorias.dominio.AutenticacionImp;
import GestionTutorias.modelo.pojo.Usuario;
import GestionTutorias.utilidades.Utilidades;
import java.io.IOException;
import java.util.HashMap;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

/**
 *
 * @author raxel
 */
public class FXMLInicioSesionController {

    @FXML
    private ImageView IVLogo;
    @FXML
    private Label lbInicioSesion;
    @FXML
    private Label lbUsuario;
    @FXML
    private Label lbPassword;
    @FXML
    private TextField tfUsuario;
    @FXML
    private PasswordField pfPassword;
    @FXML
    private Button botonIniciar;
    @FXML
    private Label lbErrorUsuario;
    @FXML
    private Label lbErrorPassword;

    @FXML
    private void clicIniciar(ActionEvent event) {
        String matricula = tfUsuario.getText();
        String password = pfPassword.getText();
        
        if (matricula.isEmpty() || password.isEmpty()) {
            Utilidades.mostrarAlertaSimple("Campos Vacíos", "Por favor ingresa todos los datos", Alert.AlertType.WARNING);
        } else {
            validarCredenciales(matricula, password);
        }
    }
    
    private void validarCredenciales(String matricula, String password) {
        HashMap<String, Object> respuesta = AutenticacionImp.validarLogin(matricula, password);
        
        
        if (!(boolean) respuesta.get("error")) {
            
            
            Usuario usuario = (Usuario) respuesta.get("usuario");
            
          
            System.out.println("Usuario encontrado: " + usuario.getNombreCompleto());
            System.out.println("ID ROL detectado: " + usuario.getIdRol());
            
          
            
            irPantallaPrincipal(usuario);
            
        } else {
            Utilidades.mostrarAlertaSimple("Error", (String) respuesta.get("mensaje"), Alert.AlertType.ERROR);
        }
    }
    
private void irPantallaPrincipal(Usuario usuario) {
        String ruta = "";
        
        System.out.println("Intentando abrir ventana para Rol ID: " + usuario.getIdRol());

        switch (usuario.getIdRol()) {
            case 1: 
                Utilidades.mostrarAlertaSimple("Admin", "Pantalla de Admin pendiente", Alert.AlertType.INFORMATION);
                return; 
            case 2:
                ruta = "/GestionTutorias/vista/FXMLPrincipalCoordinador.fxml";
                break;
            case 3:
                ruta = "/GestionTutorias/vista/FXMLPrincipalTutor.fxml";
                break;
            default:
                System.out.println("ERROR: El ID de Rol " + usuario.getIdRol() + " no tiene ventana asignada.");
                Utilidades.mostrarAlertaSimple("Error", "Rol no reconocido", Alert.AlertType.ERROR);
                return;
        }

        try {
            System.out.println("Cargando archivo: " + ruta);
            
            FXMLLoader loader = new FXMLLoader(getClass().getResource(ruta));
            Parent root = loader.load();
            
            if (usuario.getIdRol() == 3) {
                FXMLPrincipalTutorController controller = loader.getController();
                controller.inicializar(usuario);
            } else if (usuario.getIdRol() == 2) {
                FXMLPrincipalCoordinadorController controller = loader.getController();
                controller.inicializar(usuario);
            }

            Scene scene = new Scene(root);
            Stage stage = new Stage();
            stage.setScene(scene);
            stage.show();
            
            Stage stageLogin = (Stage) tfUsuario.getScene().getWindow();
            stageLogin.close();
            
        } catch (IOException ex) {
            System.err.println("Error CRÍTICO al cargar la ventana:");
            ex.printStackTrace();
        }
    }
}
  
