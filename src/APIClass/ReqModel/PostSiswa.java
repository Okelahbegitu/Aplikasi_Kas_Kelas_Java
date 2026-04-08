/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package APIClass.ReqModel;

/**
 *
 * @author lenov
 */
public class PostSiswa {
    public String nisn;
    public String nama;
    public String gender;
    public String tanggallahir;
    

    public PostSiswa(String nisn, String nama, String gender, String tanggal_lahir) {
        this.nisn = nisn;
        this.nama = nama;
        this.gender = gender;
        this.tanggallahir = tanggal_lahir;
    }

    public String getNisn() {
        return nisn;
    }

    public void setNisn(String nisn) {
        this.nisn = nisn;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getTanggal_lahir() {
        return tanggallahir;
    }

    public void setTanggal_lahir(String tanggal_lahir) {
        this.tanggallahir = tanggal_lahir;
    }
    
    
    
}
