package com.example.modoavion;

import android.os.Bundle;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private ModoAvionReceiver modoAvion;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        modoAvion =new ModoAvionReceiver();
    }

    @Override
    protected void onResume() {
        super.onResume();
        registerReceiver(modoAvion, new IntentFilter(Intent.ACTION_AIRPLANE_MODE_CHANGED));
    }

    @Override
    protected void onStop() {
        super.onStop();
        unregisterReceiver(modoAvion);
    }
}