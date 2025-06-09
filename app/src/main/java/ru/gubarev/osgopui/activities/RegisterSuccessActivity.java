package ru.gubarev.osgopui.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

import ru.gubarev.osgopui.R;
import ru.gubarev.osgopui.databinding.RegisterSuccessActivityBinding;

public class RegisterSuccessActivity extends AppCompatActivity implements View.OnClickListener {

    private RegisterSuccessActivityBinding b;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.register_success_activity);
        b = RegisterSuccessActivityBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());
    }

    @Override
    protected void onResume() {
        super.onResume();
        b.buttonExcellent.setOnClickListener(this);
    }




    @Override
    public void onClick(View v) {
        startActivity(new Intent(this, MainMenuActivity.class));
    }

}
