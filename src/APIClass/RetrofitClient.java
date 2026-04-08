package APIClass;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Interceptor;
import okhttp3.Response;
import java.io.IOException;

public class RetrofitClient {
    private static Retrofit retrofit;

    public static Retrofit getClient() {
        if (retrofit == null) {
            // 1. Buat OkHttpClient untuk menangani Header (ngrok-skip-browser-warning)
            OkHttpClient client = new OkHttpClient.Builder()
                .addInterceptor(chain -> {
                    Request request = chain.request().newBuilder()
                        .addHeader("ngrok-skip-browser-warning", "true")
                        .build();
                    return chain.proceed(request);
                })
                .build();

            // 2. Masukkan client tadi ke dalam Retrofit
            retrofit = new Retrofit.Builder()
                    .baseUrl(new Config().API_URL) // Pastikan URL berakhiran "/"
                    .client(client) // <--- Hubungkan OkHttpClient di sini
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        return retrofit;
    }
}
