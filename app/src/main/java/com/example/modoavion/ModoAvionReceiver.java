package com.example.modoavion;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;


public class ModoAvionReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        boolean modoAvion = intent.getBooleanExtra("state", false);
        if (modoAvion){
            Toast.makeText(context, "Entraste a modo avion", Toast.LENGTH_LONG).show();

            Intent intentLlamar = new Intent(Intent.ACTION_DIAL);
            intentLlamar.setData(Uri.parse("tel:2664553747"));
            intentLlamar.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            context.startActivity(intentLlamar);

        }else{
            Toast.makeText(context, "Saliste de modo avion", Toast.LENGTH_LONG).show();
        }
    }
}
