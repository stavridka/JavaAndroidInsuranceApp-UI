package ru.gubarev.osgopui.retrofit;

import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;
import ru.gubarev.osgopui.models.ResponseModels.LoginMireaResponse;


public interface MireaApi {

    @POST("/coursework/login.php")
    @FormUrlEncoded
    Call<LoginMireaResponse> getCourseTask(@Field("lgn") String lgn, @Field("pwd") String pwd, @Field("g") String g);

}
