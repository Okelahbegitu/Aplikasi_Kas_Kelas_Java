/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package APIClass;

import com.google.gson.annotations.SerializedName;

/**
 *
 * @author lenov
 */
public class MothlyData {
    public int minggu_bulan;

    @SerializedName("total_pemasukan")
    public String totalPemasukan;

    @SerializedName("total_pengeluaran")
    public String totalPengeluaran;

    public int getMinggu() { return minggu_bulan; }

    public int getPemasukan() {
        return Integer.parseInt(totalPemasukan);
    }

    public int getPengeluaran() {
        return Integer.parseInt(totalPengeluaran);
    }
}
