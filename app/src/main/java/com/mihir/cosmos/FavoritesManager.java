package com.mihir.cosmos;

import android.content.Context;
import android.content.SharedPreferences;
import org.json.JSONException;
import org.json.JSONObject;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class FavoritesManager {

    private static final String PREFS_NAME = "cosmos_favorites";
    private static final String KEY_FAVORITES = "favorite_items";

    private SharedPreferences prefs;

    public FavoritesManager(Context context) {
        prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    public void addFavorite(String title, String date, String description, String imageUrl) {
        Set<String> raw = new LinkedHashSet<>(prefs.getStringSet(KEY_FAVORITES, new LinkedHashSet<>()));
        raw.removeIf(entry -> titleFromEntry(entry).equals(title)); // avoid duplicates

        try {
            JSONObject obj = new JSONObject();
            obj.put("title", title);
            obj.put("date", date);
            obj.put("description", description);
            obj.put("imageUrl", imageUrl);
            raw.add(obj.toString());
        } catch (JSONException e) {
            raw.add(title);
        }

        prefs.edit().putStringSet(KEY_FAVORITES, raw).apply();
    }

    public void removeFavorite(String title) {
        Set<String> raw = new LinkedHashSet<>(prefs.getStringSet(KEY_FAVORITES, new LinkedHashSet<>()));
        raw.removeIf(entry -> titleFromEntry(entry).equals(title));
        prefs.edit().putStringSet(KEY_FAVORITES, raw).apply();
    }

    public boolean isFavorite(String title) {
        for (String entry : prefs.getStringSet(KEY_FAVORITES, new LinkedHashSet<>())) {
            if (titleFromEntry(entry).equals(title)) return true;
        }
        return false;
    }

    public List<FavoriteItem> getFavorites() {
        List<FavoriteItem> result = new ArrayList<>();
        for (String entry : prefs.getStringSet(KEY_FAVORITES, new LinkedHashSet<>())) {
            result.add(parseEntry(entry));
        }
        return result;
    }

    private String titleFromEntry(String entry) {
        return parseEntry(entry).title;
    }

    private FavoriteItem parseEntry(String entry) {
        FavoriteItem item = new FavoriteItem();
        try {
            JSONObject obj = new JSONObject(entry);
            item.title = obj.optString("title", "");
            item.date = obj.optString("date", "");
            item.description = obj.optString("description", "");
            item.imageUrl = obj.optString("imageUrl", "");
        } catch (JSONException e) {
            item.title = entry;
            item.isLegacy = true;
        }
        return item;
    }
}
