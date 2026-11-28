package com.mihir.cosmos;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;
import java.util.ArrayList;
import java.util.List;
import androidx.appcompat.widget.Toolbar;
import com.mihir.cosmos.DetailActivity;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private SpaceEventAdapter adapter;
    private List<SpaceEvent> events = new ArrayList<>();
    private static final String URL = "https://science.nasa.gov/wp-json/wp/v2/apod-basic?page=1&per_page=15";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        recyclerView = findViewById(R.id.recyclerView);
        adapter = new SpaceEventAdapter(events, event -> {
            Intent intent = new Intent(MainActivity.this, DetailActivity.class);
            intent.putExtra("title", event.getTitle());
            intent.putExtra("date", event.getDate());
            intent.putExtra("description", event.getDescription());
            intent.putExtra("imageUrl", event.getImageUrl());
            startActivity(intent);
        });
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        Log.d("COSMOS", "Calling API: " + URL);
        fetchSpaceEvents();

    }


    private void fetchSpaceEvents() {
        RequestQueue queue = Volley.newRequestQueue(this);

        JsonArrayRequest request = new JsonArrayRequest(Request.Method.GET, URL, null,
                response -> {
                    Log.d("COSMOS", "Got response, length: " + response.length());
                    try {
                        for (int i = 0; i < response.length() && events.size() < 5; i++) {
                            org.json.JSONObject item = response.getJSONObject(i);
                            if (!"image".equals(item.optString("media_type"))) continue;
                            String imageUrl = item.optString("hdurl");
                            if (imageUrl.isEmpty()) continue;
                            String title = android.text.Html.fromHtml(item.optString("title"), android.text.Html.FROM_HTML_MODE_LEGACY).toString().trim();
                            String description = android.text.Html.fromHtml(item.optString("explanation"), android.text.Html.FROM_HTML_MODE_LEGACY).toString().trim();
                            String date = item.optString("date");
                            Log.d("COSMOS", "Event: " + title);
                            events.add(new SpaceEvent(title, date, description, imageUrl));
                        }

                        adapter.notifyDataSetChanged();
                        Log.d("COSMOS", "Adapter updated with " + events.size() + " events");
                    } catch (org.json.JSONException e) {
                        Log.e("COSMOS", "Parsing error: " + e.getMessage());
                    }
                },
                error -> Log.e("COSMOS", "API error: " + error.toString())
        ) {
            @Override
            public com.android.volley.RetryPolicy getRetryPolicy() {
                return new com.android.volley.DefaultRetryPolicy(
                        10000,
                        1,
                        1.0f
                );
            }
        };

        queue.add(request);
    }
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        MenuItem item = menu.findItem(R.id.action_favorites);
        item.getIcon().setTint(getResources().getColor(R.color.space_gold, getTheme()));
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.action_favorites) {
            startActivity(new Intent(this, FavoritesActivity.class));
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}