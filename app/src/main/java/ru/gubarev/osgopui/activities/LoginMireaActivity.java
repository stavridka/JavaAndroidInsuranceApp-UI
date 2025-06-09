package ru.gubarev.osgopui.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import ru.gubarev.osgopui.R;
import ru.gubarev.osgopui.databinding.LoginMireaActivityBinding;
import ru.gubarev.osgopui.models.ResponseModels.LoginMireaResponse;
import ru.gubarev.osgopui.retrofit.MireaApi;
import ru.gubarev.osgopui.retrofit.RetrofitRequestManager;


public class LoginMireaActivity extends AppCompatActivity implements View.OnClickListener {

    private LoginMireaActivityBinding b;
    private final String baseUrl = "https://android-for-students.ru";
    private final String group = "RIBO-02-23";
    private MireaApi api;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.login_mirea_activity);
        Retrofit rt = new Retrofit.Builder()
                .baseUrl(baseUrl)
                .addConverterFactory(GsonConverterFactory.create())
                .build();
        this.api = rt.create(MireaApi.class);
    }



    @Override
    protected void onResume() {
        super.onResume();
        b = LoginMireaActivityBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());

        b.btnLogin.setOnClickListener(this);
        b.btnNext.setOnClickListener(this);


    }


    @Override
    public void onClick(View v) {

        if (v.getId() == R.id.btnLogin) {
            if ((!b.etLogin.getText().toString().trim().isEmpty())
                    && (!b.etPassword.getText().toString().trim().isEmpty())) {
                api.getCourseTask(b.etLogin.getText().toString(),
                        b.etPassword.getText().toString(),
                        group).enqueue(new Callback<LoginMireaResponse>() {
                    @Override
                    public void onResponse(Call<LoginMireaResponse> call, Response<LoginMireaResponse> response) {
                        if (response.isSuccessful() && response.body() != null){
                            if (response.body().getResultCode() == 1) {
                                b.Throw.setText(response.body().toString());
                                b.btnNext.setVisibility(View.VISIBLE);
                            } else{
                                Toast.makeText(LoginMireaActivity.this, "Неверный логин/пароль", Toast.LENGTH_SHORT).show();
                            }
                        }
                    }

                    @Override
                    public void onFailure(Call<LoginMireaResponse> call, Throwable t) {

                    }
                });


            } else{
                Toast.makeText(LoginMireaActivity.this, "Заполните все поля", Toast.LENGTH_SHORT).show();
            }
        } else if (v.getId() == R.id.btnNext) {
            Intent intent = new Intent(this, LoginAppActivity.class);
            startActivity(intent);
        }


    }
}
