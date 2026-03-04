package com.example.jk01;

import java.util.List;

public class NewsItem
{
    private int id;
    private String title;
    private String shortDesc;
    private String fullText;
    private String mainPhotoUrl;
    private List<String> galleryPhotos;

    public NewsItem(int id, String title, String shortDesc, String fullText, String mainPhotoUrl, List<String> galleryPhotos)
    {
        this.id = id;
        this.title = title;
        this.shortDesc = shortDesc;
        this.fullText = fullText;
        this.mainPhotoUrl = mainPhotoUrl;
        this.galleryPhotos = galleryPhotos;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getShortDesc() { return shortDesc; }
    public String getFullText() { return fullText; }
    public String getMainPhotoUrl() { return mainPhotoUrl; }
    public List<String> getGalleryPhotos() { return galleryPhotos; }
}
