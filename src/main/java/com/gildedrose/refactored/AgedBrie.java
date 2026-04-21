package com.gildedrose.refactored;

public class AgedBrie extends TypedItem {

    public AgedBrie(String name, int sellIn, int quality) {
        super(name, sellIn, quality);
    }

    @Override
    public void updateQuality() {
        if ( quality < 50) {
            quality++;
        }
        sellIn--;

        if (sellIn < 0) {
            if ( quality < 50) {
                quality++;
            }
        }
    }
}