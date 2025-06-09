package ru.gubarev.osgopui.activities;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import ru.gubarev.osgopui.R;
import ru.gubarev.osgopui.databinding.LoginAppActivityBinding;
import ru.gubarev.osgopui.listeners.LoginAppActListener;

import ru.gubarev.osgopui.utils.ActivityStarter;


public class LoginAppActivity extends AppCompatActivity implements ActivityStarter {

    private LoginAppActivityBinding b;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.login_app_activity);
    }


    @Override
    protected void onResume(){
        super.onResume();
        b = LoginAppActivityBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());
        SharedPreferences prefs = getSharedPreferences("my_preferences", Context.MODE_PRIVATE);
        LoginAppActListener listener = new LoginAppActListener(b, prefs, this);

        b.btnLogin.setOnClickListener(listener);
        b.btnRegister.setOnClickListener(listener);


    }


    @Override
    public void startSecondActivity(Class<?> clazz) {
        startActivity(new Intent(this, clazz));
    }

    @Override
    public void showToast(String text) {
        Toast.makeText(LoginAppActivity.this, text, Toast.LENGTH_SHORT).show();
    }


}
