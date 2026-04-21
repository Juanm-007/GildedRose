package com.gildedrose.refactored;

public class Backstage extends TypedItem{
    public Backstage(String name, int sellIn, int quality){
        super( name,  sellIn,  quality);
    }
    
    public void updateQuality(){
        if ( quality < 50) {
             quality++;
        }
        if ( sellIn < 11 &&  quality < 50) {
             quality =  quality + 1;
        }
        if ( sellIn < 6 &&  quality < 50) {
             quality =  quality + 1;
        }
         sellIn--;
        if ( sellIn < 0) {
             quality = 0;
        }
    }
}
