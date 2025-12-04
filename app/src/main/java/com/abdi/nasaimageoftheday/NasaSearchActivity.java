package com.abdi.nasaimageoftheday;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.snackbar.Snackbar;

import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Calendar;

public class NasaSearchActivity extends AppCompatActivity {

    private EditText editDate;
    private Button buttonPickDate;
    private Button buttonFetch;
    private Button buttonSave;
    private ProgressBar progressBar;
    private TextView textDate;
    private TextView textTitle;
    private TextView textUrl;
    private TextView textHdUrl;
    private TextView textExplanation;
    private View layoutRoot;
    private ImageView imagePreview;

    private NasaImage currentImage;
    private NasaImageDAO dao;
    private SharedPreferences prefs;

    private static final String API_KEY = "DEMO_KEY";

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle(getString(R.string.title_activity_nasa_search));
        setContentView(R.layout.activity_nasa_search);

        editDate = findViewById(R.id.editDate);
        buttonPickDate = findViewById(R.id.buttonPickDate);
        buttonFetch = findViewById(R.id.buttonFetch);
        buttonSave = findViewById(R.id.buttonSave);
        progressBar = findViewById(R.id.progressBar);
        textDate = findViewById(R.id.textDate);
        textTitle = findViewById(R.id.textTitle);
        textUrl = findViewById(R.id.textUrl);
        textHdUrl = findViewById(R.id.textHdUrl);
        textExplanation = findViewById(R.id.textExplanation);
        layoutRoot = findViewById(R.id.layoutRoot);
        imagePreview = findViewById(R.id.imagePreview);

        dao = new NasaImageDAO(this);
        prefs = getSharedPreferences("nasa_prefs", MODE_PRIVATE);

        boolean remember = prefs.getBoolean("remember_date", false);
        if (remember) {
            editDate.setText(prefs.getString("last_date", ""));
        }

        buttonPickDate.setOnClickListener(v -> showDatePicker());
        editDate.setOnClickListener(v -> showDatePicker());

        buttonFetch.setOnClickListener(v -> {
            String date = editDate.getText().toString();
            if (date.isEmpty()) {
                Toast.makeText(this, "Please select a date", Toast.LENGTH_SHORT).show();
            } else {
                if (prefs.getBoolean("remember_date", false)) {
                    prefs.edit().putString("last_date", date).apply();
                }
                new FetchTask().execute(date);
            }
        });

        buttonSave.setOnClickListener(v -> {
            if (currentImage != null) {
                dao.insert(currentImage);
                Toast.makeText(this, R.string.toast_saved, Toast.LENGTH_SHORT).show();
            }
        });

        textHdUrl.setOnClickListener(v -> {
            if (currentImage != null && currentImage.getHdUrl() != null && !currentImage.getHdUrl().isEmpty()) {
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(currentImage.getHdUrl()));
                startActivity(intent);
            }
        });
    }

    private void showDatePicker() {
        Calendar c = Calendar.getInstance();
        int y = c.get(Calendar.YEAR);
        int m = c.get(Calendar.MONTH);
        int d = c.get(Calendar.DAY_OF_MONTH);
        DatePickerDialog dialog = new DatePickerDialog(this, (DatePicker view, int year, int month, int dayOfMonth) -> {
            String date = String.format("%04d-%02d-%02d", year, month + 1, dayOfMonth);
            editDate.setText(date);
        }, y, m, d);
        dialog.show();
    }

    private class FetchTask extends AsyncTask<String, Integer, NasaImage> {

        protected void onPreExecute() {
            progressBar.setVisibility(View.VISIBLE);
            Snackbar.make(layoutRoot, R.string.snackbar_loading, Snackbar.LENGTH_SHORT).show();
        }

        protected NasaImage doInBackground(String... params) {
            String date = params[0];
            try {
                String urlString = "https://api.nasa.gov/planetary/apod?api_key=" + API_KEY + "&date=" + date;
                URL url = new URL(urlString);
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("GET");
                BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                StringBuilder json = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    json.append(line);
                }
                reader.close();
                JSONObject obj = new JSONObject(json.toString());
                String title = obj.optString("title");
                String urlField = obj.optString("url");
                String hdurl = obj.optString("hdurl");
                String explanation = obj.optString("explanation");

                NasaImage result = new NasaImage(date, title, urlField, hdurl, explanation);

                if (urlField != null && !urlField.isEmpty()) {
                    URL imageUrl = new URL(urlField);
                    HttpURLConnection imgConn = (HttpURLConnection) imageUrl.openConnection();
                    imgConn.connect();
                    InputStream input2 = imgConn.getInputStream();
                    Bitmap bitmap = BitmapFactory.decodeStream(input2);
                    input2.close();
                    result.setBitmap(bitmap);
                }

                return result;
            } catch (Exception e) {
                return null;
            }
        }

        protected void onPostExecute(NasaImage result) {
            progressBar.setVisibility(View.GONE);
            if (result != null) {
                currentImage = result;
                textDate.setText(result.getDate());
                textTitle.setText(result.getTitle());
                textUrl.setText(result.getUrl());
                textHdUrl.setText(result.getHdUrl());
                textExplanation.setText(result.getExplanation());
                if (result.getBitmap() != null) {
                    imagePreview.setImageBitmap(result.getBitmap());
                } else {
                    imagePreview.setImageDrawable(null);
                }
            } else {
                Toast.makeText(NasaSearchActivity.this, R.string.toast_error, Toast.LENGTH_SHORT).show();
            }
        }
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main, menu);
        return true;
    }

    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.action_help) {
            new AlertDialog.Builder(this)
                    .setTitle(R.string.menu_help)
                    .setMessage(R.string.help_nasa_search)
                    .setPositiveButton(R.string.ok, null)
                    .show();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
