/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author nogit
 */
public abstract class Person {
    // Atribut dilindungi (protected) agar dapat diakses langsung oleh kelas anak (Admin & Petugas)
    protected int idUser;
    protected String idCard;
    protected String nama;
    protected String noHp;

    public Person(int idUser, String idCard, String nama, String noHp) {
        this.idUser = idUser;
        this.idCard = idCard;
        this.nama = nama;
        this.noHp = noHp;
    }

    public int getIdUser() { 
        return idUser; 
    }
    
    public void setIdUser(int idUser) { 
        this.idUser = idUser; 
    }

    public String getIdCard() { 
        return idCard; 
    }
    
    public void setIdCard(String idCard) { 
        this.idCard = idCard; 
    }

    public String getNama() { 
        return nama; 
    }
    
    public void setNama(String nama) { 
        this.nama = nama; 
    }

    public String getNoHp() { 
        return noHp; 
    }
    
    public void setNoHp(String noHp) { 
        this.noHp = noHp; 
    }
}