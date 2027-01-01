package com.ishacker.tranflashcontrol;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import java.io.IOException;

import static com.ishacker.tranflashcontrol.Commons.ToggleOTG;
import static com.ishacker.tranflashcontrol.Commons.getSystemProperty;
import static com.ishacker.tranflashcontrol.Commons.hasRootAccess;
import static com.ishacker.tranflashcontrol.Commons.propName;

public class OtgReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        if (hasRootAccess()) {
            if (getSystemProperty(propName).equals("1")) {
                try {
                    ToggleOTG(1);
                    Log.d("TranFlashControl", "OTG enabled");
                    Log.d("TranFlashControlLog", getSystemProperty(propName));
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            } else {
                Log.d("TranFlashControl", "OTG disabled");
            }
        }
    }
    }

