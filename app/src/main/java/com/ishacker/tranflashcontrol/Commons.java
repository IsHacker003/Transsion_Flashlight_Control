package com.ishacker.tranflashcontrol;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Commons {
    public static final String propName = "persist.sys.tran.otg.preference";
    public static final String rootNeededText = "Root needed";
    public static final String filePath = "/sys/devices/platform/tran_charger/OTG_CTL";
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

    public static void ToggleOTG(int mode) throws IOException {
        Runtime.getRuntime().exec("su -c setprop "+propName+" "+mode+" && su -c echo "+mode+" > "+filePath);
    }

    public static boolean ReadOTGMode() {

        String OtgMode;

        try {
            Process getPropProcess = Runtime.getRuntime().exec("su -c cat "+filePath);

            BufferedReader osRes =
                    new BufferedReader(new InputStreamReader(getPropProcess.getInputStream()));

            OtgMode = osRes.readLine();

            osRes.close();
            return OtgMode.equals("1");
        } catch (Exception e) {
            // Do nothing
        }

        return false;
    }

    public static boolean hasRootAccess() {
        try {
            java.util.Scanner s = new java.util.Scanner(Runtime.getRuntime().exec(new String[]{"su","-c","cd / && ls"}).getInputStream()).useDelimiter("\\A");
            return !(s.hasNext() ? s.next() : "").isEmpty();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return false;
    }

}
