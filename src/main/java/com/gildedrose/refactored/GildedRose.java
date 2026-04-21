package com.gildedrose.refactored;

class GildedRose {
  Item[] items;

  public GildedRose(Item[] items) {
    this.items = items;
  }

  public void updateQuality() {
      for (Item item : items) {
          switch (item.name){
              case "Sulfuras, Hand of Ragnaros":
                  break;

              case "Backstage passes to a TAFKAL80ETC concert":
                  updateQualityIfLessThanFifty(item);
                  updateBackstageQuality(item);
                  item.sellIn--;

                  if (item.sellIn < 0) {
                      item.quality = 0;
                  }
                  break;

              case "Aged Brie":
                  updateQualityIfLessThanFifty(item);
                  item.sellIn--;
                  if (item.sellIn < 0) {
                      updateQualityIfLessThanFifty(item);
                  }
                  break;

              default:
                  decreaseQualityIfMoreThanZero(item);
                  item.sellIn--;
                  if (item.sellIn < 0) {
                      decreaseQualityIfMoreThanZero(item);
                  }
          }
      }
  }


    private static void decreaseQualityIfMoreThanZero(Item item) {
        if (item.quality > 0) {
          item.quality--;
        }
    }

    private static void updateQualityIfLessThanFifty(Item item) {
        if (item.quality < 50) {
            item.quality++;
        }
    }

    private static void updateBackstageQuality(Item item) {
        if (item.sellIn < 11 && item.quality < 50) {
          item.quality = item.quality + 1;
        }
        if (item.sellIn < 6 && item.quality < 50) {
          item.quality = item.quality + 1;
        }
    }
}