package com.gildedrose.refactored;

class GildedRose {
  TypedItem[] items;

  public GildedRose(TypedItem[] items) {
    this.items = items;
  }

  public void updateQuality() {
      for (TypedItem item : items) {
          item.updateQuality();
      }
  }
}