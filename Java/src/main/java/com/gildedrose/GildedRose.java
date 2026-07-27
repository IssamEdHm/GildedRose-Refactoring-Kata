package com.gildedrose;

class GildedRose {
    Item[] items;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void updateQuality() {
        for (Item item : items) {
            updateQualityForItem(item, false);
            updateSellIn(item);
            if (item.sellIn < 0) {
                updateQualityForItem(item, true);
            }
        }
    }

    private void updateQualityForItem(Item item, boolean expired) {
        boolean isAgedBrie = item.name.equals("Aged Brie");
        boolean isBackstagePasses = item.name.equals("Backstage passes to a TAFKAL80ETC concert");
        boolean isSulfuras = item.name.equals("Sulfuras, Hand of Ragnaros");
        boolean isConjured = item.name.contains("Conjured");

        if (isSulfuras) {
            return;
        }

        if (!expired) {
            if (isAgedBrie || isBackstagePasses) {
                increaseQuality(item);

                if (isBackstagePasses) {
                    if (item.sellIn < 11) {
                        increaseQuality(item);
                    }
                    if (item.sellIn < 6) {
                        increaseQuality(item);
                    }
                }
            } else {
                decreaseQuality(item);
                if (isConjured) {
                    decreaseQuality(item);
                }
            }
        } else {
            if (isAgedBrie) {
                increaseQuality(item);
            } else if (isBackstagePasses) {
                item.quality = 0;
            } else {
                decreaseQuality(item);
                if (isConjured) {
                    decreaseQuality(item);
                }
            }
        }
    }

    private void updateSellIn(Item item) {
        if (!item.name.equals("Sulfuras, Hand of Ragnaros")) {
            item.sellIn = item.sellIn - 1;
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