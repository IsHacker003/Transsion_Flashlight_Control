package com.ishacker.tranflashcontrol;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Commons {
    public static String getSystemProperty(String propertyName) {
        String propertyValue = "";

        try {
            Process getPropProcess = Runtime.getRuntime().exec("getprop " + propertyName);

            BufferedReader osRes =
                    new BufferedReader(new InputStreamReader(getPropProcess.getInputStream()));

            propertyValue = osRes.readLine();

            osRes.close();
        } catch (Exception e) {
            // Do nothing - can't get property value
        }

        return propertyValue;
    }

    public static boolean ReadOTGMode() {

        String OtgMode;

        try {
            Process getPropProcess = Runtime.getRuntime().exec("cat /sys/devices/platform/tran_charger/OTG_CTL");

            BufferedReader osRes =
                    new BufferedReader(new InputStreamReader(getPropProcess.getInputStream()));

            OtgMode = osRes.readLine();

            osRes.close();
            return OtgMode.equals("1");
        } catch (Exception e) {
            // Do nothing - can't get property value
        }

        return false;
    }

    public static void ToggleOTG(int mode) throws IOException {
        Runtime.getRuntime().exec("su -c setprop persist.sys.tran.otg.preference "+mode+" && su -c echo "+mode+" > /sys/devices/platform/tran_charger/OTG_CTL");
    }
}
