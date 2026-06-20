package com.example.youtubevideosearchapp;

public class Video {

    String title;
    String description;
    String channel;
    String publishDate;
    String imageUrl;

    public Video(String title,
                 String description,
                 String channel,
                 String publishDate,
                 String imageUrl) {

        this.title = title;
        this.description = description;
        this.channel = channel;
        this.publishDate = publishDate;
        this.imageUrl = imageUrl;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getChannel() {
        return channel;
    }

    public String getPublishDate() {
        return publishDate;
    }

    public String getImageUrl() {
        return imageUrl;
    }
}