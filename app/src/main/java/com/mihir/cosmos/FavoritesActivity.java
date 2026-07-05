package com.mihir.cosmos;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class FavoritesActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favorites);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("My Favorites");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        FavoritesManager favoritesManager = new FavoritesManager(this);
        List<FavoriteItem> favorites = favoritesManager.getFavorites();

        RecyclerView recyclerView = findViewById(R.id.favoritesRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        if (favorites.isEmpty()) {
            Toast.makeText(this, "No favorites yet! Heart some events.", Toast.LENGTH_LONG).show();
        } else {
            FavoritesAdapter adapter = new FavoritesAdapter(favorites, item -> {
                if (item.isLegacy) {
                    Toast.makeText(this, "This one was saved before favorites stored full details — remove and re-favorite it to open it.", Toast.LENGTH_LONG).show();
                    return;
                }
                Intent intent = new Intent(this, DetailActivity.class);
                intent.putExtra("title", item.title);
                intent.putExtra("date", item.date);
                intent.putExtra("description", item.description);
                intent.putExtra("imageUrl", item.imageUrl);
                startActivity(intent);
            });
            recyclerView.setAdapter(adapter);
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}