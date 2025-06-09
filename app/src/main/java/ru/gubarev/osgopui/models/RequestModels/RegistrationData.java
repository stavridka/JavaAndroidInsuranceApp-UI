package ru.gubarev.osgopui.models.RequestModels;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class RegistrationData {

    @Expose
    @SerializedName("nickname")
    private String nickname;

    @Expose
    @SerializedName("email")
    private String email;

    @Expose
    @SerializedName("telephone")
    private String telephone;

    @Expose
    @SerializedName("password")
    private String password;

    public RegistrationData() {
    }

    public RegistrationData(String nickname, String email, String telephone, String password) {
        this.nickname = nickname;
        this.email = email;
        this.telephone = telephone;
        this.password = password;
    }


    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

}
