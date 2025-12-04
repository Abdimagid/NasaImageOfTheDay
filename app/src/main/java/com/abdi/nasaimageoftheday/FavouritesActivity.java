package com.abdi.nasaimageoftheday;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

public class FavouritesActivity extends AppCompatActivity {

    private ListView listView;
    private NasaImageDAO dao;
    private List<NasaImage> favourites;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle(getString(R.string.title_activity_favourites));
        setContentView(R.layout.activity_favourites);

        listView = findViewById(R.id.listFavourites);
        dao = new NasaImageDAO(this);
    }

    protected void onResume() {
        super.onResume();
        loadFavourites();
    }

    private void loadFavourites() {
        favourites = dao.getAll();
        ArrayAdapter<NasaImage> adapter = new ArrayAdapter<>(this, R.layout.item_favourite, R.id.textItemTitle, favourites);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) -> {
            NasaImage img = favourites.get(position);
            Intent intent = new Intent(this, NasaDetailActivity.class);
            intent.putExtra("date", img.getDate());
            intent.putExtra("title", img.getTitle());
            intent.putExtra("url", img.getUrl());
            intent.putExtra("hdurl", img.getHdUrl());
            intent.putExtra("explanation", img.getExplanation());
            startActivity(intent);
        });

        listView.setOnItemLongClickListener((parent, view, position, id) -> {
            dao.delete(favourites.get(position).getId());
            Toast.makeText(this, R.string.toast_deleted, Toast.LENGTH_SHORT).show();
            loadFavourites();
            return true;
        });
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main, menu);
        return true;
    }

    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.action_help) {
            new AlertDialog.Builder(this)
                    .setTitle(R.string.menu_help)
                    .setMessage(R.string.help_favourites)
                    .setPositiveButton(R.string.ok, null)
                    .show();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
