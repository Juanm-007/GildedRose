package com.gildedrose.refactored;

public abstract class TypedItem extends Item{
    public TypedItem(String name, int sellIn, int quality){
        super( name,  sellIn,  quality);
    }

    public abstract void updateQuality();
}
