/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author nogit
 */
public class Admin extends Person {
    private String username;
    private String password;
    
    /** Identitas peran permanen untuk enkapsulasi otentikasi sistem */
    public final String ROLE = "Admin"; 

    public Admin(int idUser, String idCard, String nama, String noHp, String username, String password) {
        super(idUser, idCard, nama, noHp); 
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
    
    @Override
    public String toString() {
        // Mengembalikan nama untuk kebutuhan polimorfisme rendering otomatis pada UI JComboBox
        return this.nama; 
    }
}