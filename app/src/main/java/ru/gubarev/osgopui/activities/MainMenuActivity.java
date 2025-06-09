package ru.gubarev.osgopui.activities;


import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.Toolbar;


import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import android.widget.Button;

import com.google.android.material.navigation.NavigationView;

import ru.gubarev.osgopui.Activ2Fragment;
import ru.gubarev.osgopui.R;


public class MainMenuActivity extends AppCompatActivity implements View.OnClickListener {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main_menu_activity);
        DrawerLayout myDrawerLayout = findViewById(R.id.my_drawer);
        Toolbar myToolBar = findViewById(R.id.toolbar);
        setSupportActionBar(myToolBar);
        NavigationView myNavigationMenu = findViewById(R.id.navigation_menu_activ2);
        Button myButton = findViewById(R.id.button);
        myButton.setOnClickListener(this);
        ActionBarDrawerToggle myToggle = new ActionBarDrawerToggle(this, myDrawerLayout, myToolBar, R.string.drawer_open, R.string.drawer_close);
        myDrawerLayout.addDrawerListener(myToggle);
        myToggle.syncState();
    }

    @Override
    public void onClick(View v){
        if(v.getId()==R.id.button){


            Activ2Fragment fragment = new Activ2Fragment();
            
            FragmentManager fragmentManager = getSupportFragmentManager();
            FragmentTransaction transaction = fragmentManager.beginTransaction();


            transaction.replace(R.id.fragment_container, fragment);


            transaction.addToBackStack(null);

            transaction.commit();
        }
    }
}



