package com.gildedrose.refactored;

public class Sulfuras extends TypedItem {

    public Sulfuras(String name, int sellIn, int quality) {
        super(name, sellIn, quality);
    }

    @Override
    public void updateQuality() {
        // Legendary item: does not change
    }
}