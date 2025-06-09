package ru.gubarev.osgopui.retrofit;



import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;



public class RetrofitRequestManager {

    private BackendApi api;
    private final String baseUrl = "http://10.0.2.2:8081/";



    public RetrofitRequestManager() {
        Retrofit rt = new Retrofit.Builder()
                .baseUrl(baseUrl)
                .addConverterFactory(GsonConverterFactory.create())
                .build();
        this.api = rt.create(BackendApi.class);

    }

    public BackendApi getApi() {
        return api;
    }

    public void setApi(BackendApi api) {
        this.api = api;
    }

    public String getBaseUrl() {
        return baseUrl;
    }
}
