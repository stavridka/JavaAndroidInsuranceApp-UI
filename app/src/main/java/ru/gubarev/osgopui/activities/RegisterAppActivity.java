package ru.gubarev.osgopui.activities;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import ru.gubarev.osgopui.R;
import ru.gubarev.osgopui.databinding.RegisterAppActivityBinding;
import ru.gubarev.osgopui.listeners.RegisterAppActListener;
import ru.gubarev.osgopui.utils.ActivityStarter;

public class RegisterAppActivity extends AppCompatActivity implements ActivityStarter {

    private RegisterAppActivityBinding b;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.register_app_activity);
    }

    @Override
    protected void onResume(){
        super.onResume();
        b = RegisterAppActivityBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());
        SharedPreferences prefs = getSharedPreferences("my_preferences", Context.MODE_PRIVATE);
        RegisterAppActListener listener = new RegisterAppActListener(b, prefs, this);

        b.btnRegister.setOnClickListener(listener);


    }

    @Override
    public void startSecondActivity(Class<?> clazz) {
        startActivity(new Intent(this, clazz));
    }
    @Override
    public void showToast(String text) {
        Toast.makeText(RegisterAppActivity.this, text, Toast.LENGTH_SHORT).show();
    }
}
