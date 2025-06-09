package ru.gubarev.osgopui.listeners;

import android.content.SharedPreferences;
import android.view.View;

import java.io.IOException;
import java.util.Map;
import java.util.Objects;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import ru.gubarev.osgopui.activities.RegisterAppActivity;
import ru.gubarev.osgopui.activities.RegisterSuccessActivity;

import ru.gubarev.osgopui.databinding.RegisterAppActivityBinding;
import ru.gubarev.osgopui.models.RequestModels.RegistrationData;

import ru.gubarev.osgopui.retrofit.RetrofitRequestManager;

public class RegisterAppActListener implements View.OnClickListener{

    private final RegisterAppActivity starter;
    private final RegisterAppActivityBinding b;
    private final SharedPreferences prefs;
    private final RetrofitRequestManager rrm = new RetrofitRequestManager();
    public RegisterAppActListener(RegisterAppActivityBinding b, SharedPreferences prefs, RegisterAppActivity starter) {
        this.b = b;
        this.prefs = prefs;
        this.starter = starter;

    }

    @Override
    public void onClick(View v) {
        String email = b.etEmail.getText().toString();
        String username = b.etFullName.getText().toString();
        String phone = b.etPhone.getText().toString();
        String password = b.etPassword.getText().toString();
        String confirm = b.etConfirmPassword.getText().toString();


        if ((!email.trim().isEmpty())
                && (!username.trim().isEmpty())
                && (!phone.trim().isEmpty())
                && (!password.trim().isEmpty())
                && (!confirm.trim().isEmpty())) {
            if (confirm.equals(password)){
                RegistrationData data = new RegistrationData(username, email, phone, password);
                Call<Map<String, String>> call = rrm.getApi().registration(data);
                call.enqueue(new Callback<>() {
                    @Override
                    public void onResponse(Call<Map<String, String>> call, Response<Map<String, String>> response) {
                        if (Objects.equals(response.body().get("status"), "200") & response.body() != null){
                            String token = response.body().get("token");
                            SharedPreferences.Editor ed = prefs.edit();
                            ed.putString("token", token);
                            ed.apply();
                            starter.startSecondActivity(RegisterSuccessActivity.class);

                        }else if (Objects.equals(response.body().get("status"), "400")){

                            Map<String, String> errors = response.body();
                            for( String el : errors.keySet()){
                                switch (el){
                                    case "nickname":
                                        b.tilFullName.setHint( errors.get(el));
                                        break;
                                    case "email":
                                        b.tilEmail.setHint(errors.get(el));
                                        break;
                                    case "telephone":
                                        b.tilPhone.setHint(errors.get(el));
                                        break;
                                    case "password":
                                        b.tilPassword.setHint(errors.get(el));
                                        break;
                                }
                            }
                        }
                    }


                    @Override
                    public void onFailure(Call<Map<String, String>> call, Throwable t) {

                    }
                });
            }else{
                starter.showToast("Пароли не совпадают");

            }


        }

    }
}
