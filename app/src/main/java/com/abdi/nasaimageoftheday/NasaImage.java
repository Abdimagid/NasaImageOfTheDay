package com.abdi.nasaimageoftheday;

import android.graphics.Bitmap;

/**
 * This class keeps all the details for one NASA image, with text and the picture itself.
 */
public class NasaImage {

    private long id;            // Database ID for this saved item
    private String date;        // Date of the NASA image
    private String title;       // Title from the API
    private String url;         // Regular image URL
    private String hdUrl;       // HD image URL
    private String explanation; // Description of the image
    private Bitmap bitmap;      // Downloaded picture shown on screen

    /**
     * Creates an empty NASA image object.
     */
    public NasaImage() {
    }

    /**
     * Creates a NASA image object filled with information from the API.
     */
    public NasaImage(String date, String title, String url, String hdUrl, String explanation) {
        this.date = date;
        this.title = title;
        this.url = url;
        this.hdUrl = hdUrl;
        this.explanation = explanation;
    }

    /**
     * Gets the database ID for this item.
     */
    public long getId() {
        return id;
    }

    /**
     * Sets the database ID.
     */
    public void setId(long id) {
        this.id = id;
    }

    /**
     * Returns the date of this NASA image.
     */
    public String getDate() {
        return date;
    }

    /**
     * Sets the date of the image.
     */
    public void setDate(String date) {
        this.date = date;
    }

    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }

    public String getUrl() {
        return url;
    }
    public void setUrl(String url) {
        this.url = url;
    }

    public String getHdUrl() {
        return hdUrl;
    }
    public void setHdUrl(String hdUrl) {
        this.hdUrl = hdUrl;
    }

    public String getExplanation() {
        return explanation;
    }
    public void setExplanation(String explanation) {
        this.explanation = explanation;
    }

    public Bitmap getBitmap() {
        return bitmap;
    }
    public void setBitmap(Bitmap bitmap) {
        this.bitmap = bitmap;
    }

    /**
     * A text display used when showing this item in a ListView.
     */
    public String toString() {
        return date + " - " + title;
    }
}
