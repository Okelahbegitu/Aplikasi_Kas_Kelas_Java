/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package APIClass.ReqModel;

import APIClass.MothlyData;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 *
 * @author lenov
 */
public class MothlyModel {
    public String bulan;
    public String tahun;
    public String saldo;
    public String total_pemasukan;
    public String total_pengeluaran;
    public String total_siswa;

    @SerializedName("data")
    public List<MothlyData> data;

    public String getBulan() { return bulan;}
    public String getTahun() { return tahun;}
    public String getSaldo() { return saldo;}
    public String getTotalPemasukan() { return total_pemasukan;}
    public String getTotalPengeluaran() { return total_pengeluaran;}
    public String getTotalSiswa() { return total_siswa; }
    public List<MothlyData> getData() { return data;}
}

