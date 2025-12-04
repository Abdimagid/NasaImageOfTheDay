package com.abdi.nasaimageoftheday;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.CheckBox;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class SettingsActivity extends AppCompatActivity {

    private CheckBox checkRememberDate;
    private SharedPreferences prefs;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle(getString(R.string.title_activity_settings));
        setContentView(R.layout.activity_settings);

        checkRememberDate = findViewById(R.id.checkRememberDate);
        prefs = getSharedPreferences("nasa_prefs", MODE_PRIVATE);

        boolean remember = prefs.getBoolean("remember_date", false);
        checkRememberDate.setChecked(remember);

        checkRememberDate.setOnCheckedChangeListener((buttonView, isChecked) ->
                prefs.edit().putBoolean("remember_date", isChecked).apply());
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main, menu);
        return true;
    }

    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.action_help) {
            new AlertDialog.Builder(this)
                    .setTitle(R.string.menu_help)
                    .setMessage(R.string.help_settings)
                    .setPositiveButton(R.string.ok, null)
                    .show();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
