package com.example.proiect;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class FavoritesManager {
    private static final String PREF_NAME = "movie_favorites";
    private static final String KEY_FAVORITES = "favorites_list";
    private SharedPreferences sharedPreferences;
    private Gson gson;

    public FavoritesManager(Context context) {
        sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        gson = new Gson();
    }

    public void addFavorite(Movie movie) {
        List<Movie> favorites = getFavorites();
        // Evitam duplicatele bazandu-ne pe titlu (sau rank daca exista)
        for (Movie m : favorites) {
            if (m.getTitle().equals(movie.getTitle())) return;
        }
        favorites.add(movie);
        saveFavorites(favorites);
    }

    public List<Movie> getFavorites() {
        String json = sharedPreferences.getString(KEY_FAVORITES, null);
        if (json == null) return new ArrayList<>();
        Type type = new TypeToken<List<Movie>>() {}.getType();
        return gson.fromJson(json, type);
    }

    private void saveFavorites(List<Movie> favorites) {
        String json = gson.toJson(favorites);
        sharedPreferences.edit().putString(KEY_FAVORITES, json).apply();
    }
}
