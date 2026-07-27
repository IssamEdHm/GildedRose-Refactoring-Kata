package com.gildedrose;

class GildedRose {
    Item[] items;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void updateQuality() {
        for (int i = 0; i < items.length; i++) {

            boolean isAgedBrie = items[i].name.equals("Aged Brie");
            boolean isBackstagePasses = items[i].name.equals("Backstage passes to a TAFKAL80ETC concert");
            boolean isSulfuras = items[i].name.equals("Sulfuras, Hand of Ragnaros");

            if (!isAgedBrie && !isBackstagePasses) {
                if (!isSulfuras) {
                    decreaseQuality(items[i]);
                }
            } else {
                increaseQuality(items[i]);

                if (isBackstagePasses) {
                    if (items[i].sellIn < 11) {
                        increaseQuality(items[i]);
                    }

                    if (items[i].sellIn < 6) {
                        increaseQuality(items[i]);
                    }
                }
            }

            if (!isSulfuras) {
                items[i].sellIn = items[i].sellIn - 1;
            }

            if (items[i].sellIn < 0) {
                if (!isAgedBrie) {
                    if (!isBackstagePasses) {
                        if (!isSulfuras) {
                            decreaseQuality(items[i]);
                        }
                    } else {
                        items[i].quality = items[i].quality - items[i].quality;
                    }
                } else {
                    increaseQuality(items[i]);
                }
            }
        }
    }

    private void increaseQuality(Item item) {
        if (item.quality < 50) {
            item.quality = item.quality + 1;
        }
    }

    private void decreaseQuality(Item item) {
        if (item.quality > 0) {
            item.quality = item.quality - 1;
        }
    }
}