package com.cytra.codm;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private final int bg = Color.rgb(9, 11, 16);
    private final int panel = Color.rgb(23, 27, 36);
    private final int red = Color.rgb(220, 35, 65);
    private LinearLayout root;
    private EditText loadout, sensitivity;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(bg);
        getWindow().setNavigationBarColor(bg);

        ScrollView scroll = new ScrollView(this);
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(20), dp(28), dp(20), dp(24));
        root.setBackgroundColor(bg);
        scroll.addView(root);
        setContentView(scroll);

        root.addView(text("CYTRA CODM", 30, Color.WHITE, true));
        root.addView(text("MOBILE GAMING COMPANION  •  OFFLINE", 11, red, true));
        space(24);
        root.addView(text("READY FOR BATTLE", 20, Color.WHITE, true));
        root.addView(text("A lightweight companion with no account, license key, subscription or expiry.", 14, 0xFFB8C0CC, false));

        Button launch = button("LAUNCH CALL OF DUTY: MOBILE");
        launch.setOnClickListener(v -> launchCodm());
        root.addView(launch);

        section("MY LOADOUT NOTES");
        loadout = edit("Example: Locus • 1v1 setup • preferred attachments");
        root.addView(loadout);

        section("SENSITIVITY NOTES");
        sensitivity = edit("Write your preferred sensitivity settings");
        root.addView(sensitivity);

        Button save = button("SAVE NOTES ON THIS DEVICE");
        save.setOnClickListener(v -> {
            getPreferences(0).edit()
                .putString("loadout", loadout.getText().toString())
                .putString("sensitivity", sensitivity.getText().toString())
                .apply();
            Toast.makeText(this, "Saved on this device", Toast.LENGTH_SHORT).show();
        });
        root.addView(save);

        loadout.setText(getPreferences(0).getString("loadout", ""));
        sensitivity.setText(getPreferences(0).getString("sensitivity", ""));
        space(28);
        TextView footer = text("MADE WITH ♥ BY CYTRA\nDoes not modify CODM game files or gameplay.", 11, 0xFF8993A3, false);
        footer.setGravity(Gravity.CENTER);
        root.addView(footer);
    }

    private void launchCodm() {
        String[] packages = {
            "com.activision.callofduty.shooter",
            "com.garena.game.codm"
        };
        for (String packageName : packages) {
            Intent intent = getPackageManager().getLaunchIntentForPackage(packageName);
            if (intent != null) {
                startActivity(intent);
                return;
            }
        }
        new AlertDialog.Builder(this)
            .setTitle("CODM not found")
            .setMessage("Install Call of Duty: Mobile first. The launcher checks the Global and Garena package names.")
            .setPositiveButton("OK", null)
            .show();
    }

    private void section(String title) {
        space(22);
        root.addView(text(title, 15, Color.WHITE, true));
        space(8);
    }

    private EditText edit(String hint) {
        EditText e = new EditText(this);
        e.setTextColor(Color.WHITE);
        e.setHintTextColor(0xFF8993A3);
        e.setHint(hint);
        e.setTextSize(14);
        e.setPadding(dp(14), dp(12), dp(14), dp(12));
        e.setBackgroundColor(panel);
        e.setMinLines(2);
        e.setGravity(Gravity.TOP);
        return e;
    }

    private Button button(String label) {
        Button b = new Button(this);
        b.setText(label);
        b.setTextColor(Color.WHITE);
        b.setTextSize(13);
        b.setAllCaps(false);
        b.setTypeface(null, Typeface.BOLD);
        b.setBackgroundTintList(ColorStateList.valueOf(red));
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(-1, dp(54));
        params.topMargin = dp(14);
        b.setLayoutParams(params);
        return b;
    }

    private TextView text(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        if (bold) t.setTypeface(null, Typeface.BOLD);
        return t;
    }

    private void space(int height) {
        root.addView(new View(this), new LinearLayout.LayoutParams(1, dp(height)));
    }

    private int dp(int value) {
        return (int) (value * getResources().getDisplayMetrics().density + 0.5f);
    }
}
