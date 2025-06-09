package ru.gubarev.osgopui.listeners;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.Toast;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import ru.gubarev.osgopui.R;
import ru.gubarev.osgopui.activities.LoginAppActivity;
import ru.gubarev.osgopui.activities.MainMenuActivity;
import ru.gubarev.osgopui.activities.RegisterAppActivity;
import ru.gubarev.osgopui.databinding.LoginAppActivityBinding;
import ru.gubarev.osgopui.models.RequestModels.LoginData;
import ru.gubarev.osgopui.models.ResponseModels.JWTResponse;
import ru.gubarev.osgopui.retrofit.RetrofitRequestManager;

public class LoginAppActListener implements View.OnClickListener {

    private final LoginAppActivity starter;
    private final LoginAppActivityBinding b;
    private final SharedPreferences prefs;
    private final RetrofitRequestManager rrm = new RetrofitRequestManager();
    public LoginAppActListener(LoginAppActivityBinding b, SharedPreferences prefs, LoginAppActivity starter) {
        this.b = b;
        this.prefs = prefs;
        this.starter = starter;

    }

    @Override
    public void onClick(View v) {
        String login = b.etLogin.getText().toString();
        String password = b.etPassword.getText().toString();

        if (v.getId() == R.id.btnLogin) {
            if ((!login.trim().isEmpty())
                    && (!password.trim().isEmpty())) {
                LoginData data = new LoginData(login, password);
                Call<JWTResponse> call = rrm.getApi().login(data);
                call.enqueue(new Callback<>() {
                    @Override
                    public void onResponse(Call<JWTResponse> call, Response<JWTResponse> response) {
                        if (response.isSuccessful() && response.body() != null) {
                            if (response.code() == 200) {
                                String token = response.body().getToken();
                                SharedPreferences.Editor ed = prefs.edit();
                                ed.putString("token", token);
                                ed.apply();
                                starter.startSecondActivity(MainMenuActivity.class);


                            }
                        } else if (response.code() == 400){
                                starter.showToast("Неверный логин или пароль");
                        }
                    }

                    @Override
                    public void onFailure(Call<JWTResponse> call, Throwable t) {
                        System.out.println("FATAL");
                        t.printStackTrace();
                    }
                });

            } else{
                starter.showToast("Заполните все поля");
            }
        } else if (v.getId() == R.id.btnRegister) {
            starter.startSecondActivity(RegisterAppActivity.class);
        }

    }
}
