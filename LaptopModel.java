package com.example.jk01;
import java.util.List;

public class LaptopModel
{
    private int id;
    private String name;
    private String shortDesc;
    private String fullSpecs;
    private String mainPhotoUrl;
    private List<String> galleryPhotos;

    public LaptopModel(int id, String name, String shortDesc, String fullSpecs, String mainPhotoUrl, List<String> galleryPhotos)
    {
        this.id = id;
        this.name = name;
        this.shortDesc = shortDesc;
        this.fullSpecs = fullSpecs;
        this.mainPhotoUrl = mainPhotoUrl;
        this.galleryPhotos = galleryPhotos;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getShortDesc() { return shortDesc; }
    public String getFullSpecs() { return fullSpecs; }
    public String getMainPhotoUrl() { return mainPhotoUrl; }
    public List<String> getGalleryPhotos() { return galleryPhotos; }
}