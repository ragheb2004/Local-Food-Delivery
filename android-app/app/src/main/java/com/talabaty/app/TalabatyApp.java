package com.talabaty.app;

import android.app.Application;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.util.DisplayMetrics;
import java.util.Locale;

public class TalabatyApp extends Application {
    @Override public void onCreate() {
        super.onCreate();
        forceArabic(getResources());
    }

    public static void forceArabic(Resources res) {
        Locale locale = new Locale("ar");
        Locale.setDefault(locale);
        Configuration cfg = res.getConfiguration();
        cfg.setLocale(locale);
        cfg.setLayoutDirection(locale);
        DisplayMetrics dm = res.getDisplayMetrics();
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN_MR1) {
            res.updateConfiguration(cfg, dm);
        }
    }
}
