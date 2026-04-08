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
public class SiswaReq {
    public String status;
    public List<Data> data;

    public static class Data { // 🔥 nested class
        private String nisn;
        private String nama_siswa;
        private String gender;
        private String tanggal_lahir;
        private String nominal_sisa;
        private String id_siswa;

        public String getNisn() { return nisn; }
        public String getNama() { return nama_siswa; }
        public String getGender() { return gender; }
        public String getTanggalLahir() { return tanggal_lahir; }
        public String getNominalSisa() { return nominal_sisa; }
        public String getIdSiswa() { return id_siswa ;}
    }
}
