/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package APIClass.ReqModel;

import java.util.List;

/**
 *
 * @author lenov
 */
public class PutSiswa {
    
    private String id;
    private String nisn;
    private String nama;
    private String gender;
    private String tanggallahir;

    public PutSiswa(String id, String nisn, String nama, String gender, String tanggalLahir) {
        this.id = id;
        this.nisn = nisn;
        this.nama = nama;
        this.gender = gender;
        this.tanggallahir = tanggalLahir;
    }
}
