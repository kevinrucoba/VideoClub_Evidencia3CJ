/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package videoclub;

/**
 *
 * @author vin_r
 */

import vista.JFLogin;
import controlador.ControladorLogin;

public class VideoClub {
    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {
            JFLogin login = new JFLogin();
            new ControladorLogin(login);
            login.setVisible(true);
        });
    }
}
