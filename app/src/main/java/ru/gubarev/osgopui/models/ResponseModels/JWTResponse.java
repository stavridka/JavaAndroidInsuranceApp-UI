package ru.gubarev.osgopui.models.ResponseModels;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class JWTResponse {

    @Expose
    @SerializedName("success")
    private Boolean success;
    @Expose
    @SerializedName("token")
    private String token;

    public JWTResponse() {
    }

    public JWTResponse(boolean success, String token) {
        this.success = success;
        this.token = token;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
}
