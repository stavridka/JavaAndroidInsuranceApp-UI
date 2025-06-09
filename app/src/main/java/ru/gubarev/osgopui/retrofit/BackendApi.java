package ru.gubarev.osgopui.retrofit;

import java.util.Map;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import ru.gubarev.osgopui.models.RequestModels.LoginData;
import ru.gubarev.osgopui.models.RequestModels.RegistrationData;
import ru.gubarev.osgopui.models.ResponseModels.JWTResponse;

public interface BackendApi {


    @Headers({"Content-Type:application/json",
            "Accept:*/*"})
    @POST("/auth/login")
    Call<JWTResponse> login(@Body LoginData data);

    @Headers({"Content-Type:application/json",
            "Accept:*/*"})
    @POST("/auth/registration")
    Call<Map<String, String>> registration(@Body RegistrationData data);



}
