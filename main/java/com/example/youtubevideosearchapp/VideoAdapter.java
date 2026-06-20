package com.example.youtubevideosearchapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.youtubevideosearchapp.model.Item;

import java.util.List;

public class VideoAdapter extends RecyclerView.Adapter<VideoAdapter.VideoViewHolder> {

    Context context;
    List<Item> videoList;

    public VideoAdapter(Context context, List<Item> videoList) {
        this.context = context;
        this.videoList = videoList;
    }

    @NonNull
    @Override
    public VideoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_video, parent, false);

        return new VideoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull VideoViewHolder holder, int position) {

        Item item = videoList.get(position);

        holder.txtTitle.setText(
                item.getSnippet().getTitle());

        holder.txtDescription.setText(
                item.getSnippet().getDescription());

        if(item.getSnippet() != null &&
                item.getSnippet().getThumbnails() != null &&
                item.getSnippet().getThumbnails().getMedium() != null){

            Glide.with(context)
                    .load(item.getSnippet()
                            .getThumbnails()
                            .getMedium()
                            .getUrl())
                    .into(holder.imgThumbnail);
        }
    }

    @Override
    public int getItemCount() {
        return videoList.size();
    }

    static class VideoViewHolder extends RecyclerView.ViewHolder {

        ImageView imgThumbnail;
        TextView txtTitle, txtDescription;

        public VideoViewHolder(@NonNull View itemView) {
            super(itemView);

            imgThumbnail =
                    itemView.findViewById(R.id.imgThumbnail);

            txtTitle =
                    itemView.findViewById(R.id.txtTitle);

            txtDescription =
                    itemView.findViewById(R.id.txtDescription);
        }
    }
}