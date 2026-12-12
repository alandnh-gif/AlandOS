package com.alandos.launcher;

import android.app.Activity;
import android.os.Bundle;
import android.os.Build;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.provider.Settings;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import java.util.List;

public class MainActivity extends Activity {

    LinearLayout root;

    @Override
    public void onCreate(Bundle state) {
        super.onCreate(state);
        showHome();
    }

    private void createScreen() {
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(24, 24, 24, 24);
        root.setBackgroundColor(Color.rgb(17, 24, 39));
        setContentView(root);
    }

    private void title(String value, int size) {
        TextView text = new TextView(this);
        text.setText(value);
        text.setTextSize(size);
        text.setTextColor(Color.WHITE);
        text.setPadding(0, 10, 0, 10);
        root.addView(text);
    }

    private void button(String name, View.OnClickListener action) {
        Button b = new Button(this);
        b.setText(name);
        b.setTextColor(Color.WHITE);
        b.setTextSize(17);
        b.setAllCaps(false);

        GradientDrawable bg = new GradientDrawable();
        bg.setColor(Color.rgb(35, 49, 71));
        bg.setCornerRadius(15);
        b.setBackground(bg);

        LinearLayout.LayoutParams p =
            new LinearLayout.LayoutParams(-1, -2);
        p.setMargins(0, 8, 0, 8);

        root.addView(b, p);
        b.setOnClickListener(action);
    }

    private void showHome() {
        createScreen();

        title("ALAND OS 1.0", 18);

        TextClock clock = new TextClock(this);
        clock.setFormat24Hour("HH:mm");
        clock.setFormat12Hour("HH:mm");
        clock.setTextSize(48);
        clock.setTextColor(Color.WHITE);
        clock.setGravity(Gravity.CENTER);
        root.addView(clock);

        title("Willkommen bei AlandOS", 22);

        button("Alle Apps", v -> showApps());

        button("Einstellungen", v ->
            startActivity(new Intent(Settings.ACTION_SETTINGS)));

        button("WLAN", v ->
            startActivity(new Intent(Settings.ACTION_WIFI_SETTINGS)));

        button("Systeminformationen", v -> showSystem());

        title("Samsung Galaxy Tab 3", 16);
    }

    private void showApps() {
        createScreen();

        title("Meine Apps", 28);
        button("Zurueck", v -> showHome());

        ScrollView scroll = new ScrollView(this);
        LinearLayout list = new LinearLayout(this);
        list.setOrientation(LinearLayout.VERTICAL);

        Intent intent = new Intent(Intent.ACTION_MAIN);
        intent.addCategory(Intent.CATEGORY_LAUNCHER);

        List<ResolveInfo> apps = getPackageManager()
            .queryIntentActivities(intent, 0);

        for (ResolveInfo app : apps) {
            Button b = new Button(this);
            b.setText(app.loadLabel(getPackageManager()));
            b.setAllCaps(false);

            b.setOnClickListener(v -> {
                Intent launch = new Intent(Intent.ACTION_MAIN);
                launch.setClassName(
                    app.activityInfo.packageName,
                    app.activityInfo.name
                );
                try {
                    startActivity(launch);
                } catch (Exception e) {
                    Toast.makeText(this,
                        "App konnte nicht starten",
                        Toast.LENGTH_SHORT).show();
                }
            });

            list.addView(b);
        }

        scroll.addView(list);
        root.addView(scroll);
    }

    private void showSystem() {
        createScreen();

        title("Systeminformationen", 28);
        title("AlandOS Version: 1.0", 18);
        title("Hersteller: " + Build.MANUFACTURER, 18);
        title("Modell: " + Build.MODEL, 18);
        title("Android: " + Build.VERSION.RELEASE, 18);
        title("API: " + Build.VERSION.SDK_INT, 18);

        button("Zurueck", v -> showHome());
    }

    @Override
    public void onBackPressed() {
        showHome();
    }
}
