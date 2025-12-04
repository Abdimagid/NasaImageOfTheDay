package com.abdi.nasaimageoftheday;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

/**
 * This screen shows the full details for a selected NASA image.
 * It loads a fragment that displays the date, title, and other information.
 */
public class NasaDetailActivity extends AppCompatActivity {

    /**
     * Sets up the detail screen and places the fragment into the layout.
     */
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle(getString(R.string.title_activity_detail));
        setContentView(R.layout.activity_nasa_detail);

        if (savedInstanceState == null) {
            NasaDetailFragment fragment = NasaDetailFragment.newInstance(getIntent().getExtras());
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.detailFragmentContainer, fragment)
                    .commit();
        }
    }

    /**
     * Creates the Help menu in the toolbar.
     */
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main, menu);
        return true;
    }

    /**
     * Shows a help dialog when the user taps the Help item.
     */
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.action_help) {
            new AlertDialog.Builder(this)
                    .setTitle(R.string.menu_help)
                    .setMessage(R.string.help_detail)
                    .setPositiveButton(R.string.ok, null)
                    .show();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
