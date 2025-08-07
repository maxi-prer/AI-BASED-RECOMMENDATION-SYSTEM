package com.recommender.model;

public class Rating {
    private long userId;
    private long itemId;
    private float rating;

    public Rating(long userId, long itemId, float rating) {
        this.userId = userId;
        this.itemId = itemId;
        this.rating = rating;
    }

    public long getUserId() { return userId; }
    public long getItemId() { return itemId; }
    public float getRating() { return rating; }
}

