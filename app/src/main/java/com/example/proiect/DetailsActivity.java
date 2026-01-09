package com.example.proiect;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.bumptech.glide.Glide;

public class DetailsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details);

        ImageView poster = findViewById(R.id.detailPoster);
        TextView title = findViewById(R.id.detailTitle);
        TextView overview = findViewById(R.id.detailOverview);
        Button btnFavorite = findViewById(R.id.btnFavorite);

        Movie movie = (Movie) getIntent().getSerializableExtra("movie");
        FavoritesManager favoritesManager = new FavoritesManager(this);

        if (movie != null) {
            title.setText(movie.getTitle());
            overview.setText(movie.getOverview());
            Glide.with(this).load(movie.getFullPosterPath()).into(poster);
        }

        btnFavorite.setOnClickListener(v -> {
            if (movie != null) {
                favoritesManager.addFavorite(movie);
                Toast.makeText(this, movie.getTitle() + " adăugat la favorite!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
