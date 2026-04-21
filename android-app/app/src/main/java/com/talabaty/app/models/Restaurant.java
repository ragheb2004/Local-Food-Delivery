package com.talabaty.app.models;

import java.util.List;

public class Restaurant {
    public final String name;
    public final String tagline;
    public final String emoji;
    public final double rating;
    public final int deliveryMinutes;
    public final double distanceKm;
    public final boolean freeDelivery;
    public final int bgRes;
    public final List<MenuItem> menu;

    public Restaurant(String name, String tagline, String emoji, double rating,
                      int deliveryMinutes, double distanceKm, boolean freeDelivery,
                      int bgRes, List<MenuItem> menu) {
        this.name = name; this.tagline = tagline; this.emoji = emoji;
        this.rating = rating; this.deliveryMinutes = deliveryMinutes;
        this.distanceKm = distanceKm; this.freeDelivery = freeDelivery;
        this.bgRes = bgRes; this.menu = menu;
    }
}
