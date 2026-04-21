package com.gildedrose.refactored;

class GildedRose {
  Item[] items;

  public GildedRose(Item[] items) {
    this.items = items;
  }

  public void updateQuality() {
      for (Item item : items) {
          if (!isSulfuras(item)) {
              if (notAgedBrieOrBackstageOrSulfuras(item)) {
                  decreaseQualityIfMoreThanZero(item);
              } else {
                  updateQualityIfLessThanFifty(item);
                  if (isBackstagePass(item)) {
                      updateBackstageQuality(item);
                  }
              }
              item.sellIn--;
              updateQualityIfSellInLessThanZero(item);
          }
      }
  }

    private static void updateQualityIfSellInLessThanZero(Item item) {
        if (item.sellIn < 0) {
            if (notAgedBrieOrBackstageOrSulfuras(item)) {
                decreaseQualityIfMoreThanZero(item);
            } else if (isBackstagePass(item)) {
                item.quality = 0;
            } else {
                updateQualityIfLessThanFifty(item);
            }
        }
    }

    private static boolean notAgedBrieOrBackstageOrSulfuras(Item item) {
        return !isAgedBrie(item) && !isBackstagePass(item) && !isSulfuras(item);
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

    private static boolean isSulfuras(Item item) {
        return item.name.equals("Sulfuras, Hand of Ragnaros");
    }

    private static boolean isBackstagePass(Item item) {
        return item.name.equals("Backstage passes to a TAFKAL80ETC concert");
    }

    private static boolean isAgedBrie(Item item) {
        return item.name.equals("Aged Brie");
    }
}