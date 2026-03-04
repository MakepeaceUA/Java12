package com.example.jk01;

import java.util.List;

public class Manufacturer
{
    private String name;
    private String country;
    private String logoUrl;
    private int employees;
    private String description;
    private String historyText;
    private String historyUrl;
    private List<String> historyPhotos;

    public Manufacturer(String name, String country, String logoUrl, int employees, String description,
                        String historyText, String historyUrl, List<String> historyPhotos)
    {
        this.name = name;
        this.country = country;
        this.logoUrl = logoUrl;
        this.employees = employees;
        this.description = description;
        this.historyText = historyText;
        this.historyUrl = historyUrl;
        this.historyPhotos = historyPhotos;
    }
    public String getName() { return name; }
    public String getCountry() { return country; }
    public String getLogoUrl() { return logoUrl; }
    public int getEmployees() { return employees; }
    public String getDescription() { return description; }
    public String getHistoryText() { return historyText; }
    public String getHistoryUrl() { return historyUrl; }
    public List<String> getHistoryPhotos() { return historyPhotos; }
}
