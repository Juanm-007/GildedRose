package com.gildedrose.refactored;

public class Regular extends TypedItem {

    public Regular(String name, int sellIn, int quality) {
        super(name, sellIn, quality);
    }

    @Override
    public void updateQuality() {
        if ( quality > 0) {
             quality--;
        }
        sellIn--;

        if (sellIn < 0) {
            if ( quality > 0) {
                 quality--;
            }
        }
    }
}