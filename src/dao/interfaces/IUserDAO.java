/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package dao.interfaces;

/**
 *
 * @author nogit
 */
import java.util.ArrayList;
import model.Petugas;
public interface IUserDAO {
   String loginPusat(String username, String hashedPassword);
    boolean updateAdmin(String username, String password);
    boolean registerPetugas(Petugas petugas);
    boolean updatePetugas(String idUser, String nama, String noHp, String status);
    boolean delete(String idUser);
    ArrayList<Object[]> getAllPetugasData();
}
