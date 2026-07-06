/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication_laundry;

import view.LoginForm;

/**
 *
 * @author nogit
 */
public class JavaApplication_Laundry {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
      java.awt.EventQueue.invokeLater(() -> {
            LoginForm login = new LoginForm();
            login.setLocationRelativeTo(null); // Membuat jendela otomatis di tengah layar
            login.setVisible(true);
        });
    }
}