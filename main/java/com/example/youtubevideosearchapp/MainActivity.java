package com.example.youtubevideosearchapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.youtubevideosearchapp.model.Item;
import com.example.youtubevideosearchapp.model.SearchResponse;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    EditText etSearch;
    Button btnSearch;
    RecyclerView recyclerView;
    ProgressBar progressBar;

    // ضع مفتاح API هنا
    private static final String API_KEY = "AIzaSyAEk7F_bbhTFUWxwJXDn5fzxviwCJYk7EY";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etSearch = findViewById(R.id.etSearch);
        btnSearch = findViewById(R.id.btnSearch);
        recyclerView = findViewById(R.id.recyclerView);
        progressBar = findViewById(R.id.progressBar);

        recyclerView.setLayoutManager(
                new LinearLayoutManager(this));

        btnSearch.setOnClickListener(v -> searchVideos());
    }

    private void searchVideos() {

        String query =
                etSearch.getText().toString().trim();

        if(query.isEmpty()){

            etSearch.setError("Enter Search Word");
            return;
        }

        progressBar.setVisibility(View.VISIBLE);

        YouTubeService service =
                ApiClient.getClient()
                        .create(YouTubeService.class);

        service.searchVideos(
                "snippet",
                query,
                "video",
                20,
                API_KEY
        ).enqueue(new Callback<SearchResponse>() {

            @Override
            public void onResponse(
                    Call<SearchResponse> call,
                    Response<SearchResponse> response) {

                progressBar.setVisibility(View.GONE);

                if(response.isSuccessful()
                        && response.body()!=null){

                    List<Item> videos =
                            response.body().getItems();

                    if(videos == null ||
                            videos.isEmpty()){

                        Toast.makeText(
                                MainActivity.this,
                                "No Results Found",
                                Toast.LENGTH_SHORT
                        ).show();

                        return;
                    }

                    recyclerView.setAdapter(
                            new VideoAdapter(
                                    MainActivity.this,
                                    videos
                            ));
                }
                else{

                    Toast.makeText(
                            MainActivity.this,
                            "Invalid API Key",
                            Toast.LENGTH_SHORT
                    ).show();
                }
            }

            @Override
            public void onFailure(
                    Call<SearchResponse> call,
                    Throwable t) {

                progressBar.setVisibility(View.GONE);

                Toast.makeText(
                        MainActivity.this,
                        "Network Error",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });
    }
}