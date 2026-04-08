/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package APIClass;

import APIClass.ReqModel.*;
import retrofit2.Call;
import retrofit2.http.GET;
import java.util.List;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.HTTP;
import retrofit2.http.POST;
import retrofit2.http.PUT;

/**
 *
 * @author lenov
 */
public interface ApiService {

    @GET("GET_ALL_SISWA_KAS.php")
    Call<List<SiswaKasDataReq>> GetAllSiswaKas();

    @GET("GET_REAPORT_MOTHLY.php")
    Call<MothlyModel> GetMothly();

    @POST("POST_NEW_PEMASUKAN.php")
    Call<Responses> PostPemasukan(@Body PemasukanPost req);

    @GET("GET_ALL_SISWA.php")
    Call<SiswaReq> GetSiswa();

    @POST("POST_NEW_SISWA.php")
    Call<Responses> PostSiswa(@Body PostSiswa req);

    @PUT("PUT_SISWA.php")
    Call<Responses> PutSiswa(@Body PutSiswa req);

    @HTTP(method = "DELETE", path = "DELETE_SISWA.php", hasBody = true)
    Call<Responses> DeleteSiswa(@Body DelSiswa req);

}
