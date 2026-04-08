package org.iis.gildedrose.refactored;

class GildedRose {
    public static final String BACKSTAGE_PASSES = "Backstage passes to a TAFKAL80ETC concert";
    public static final String SULFURAS = "Sulfuras, Hand of Ragnaros";
    public static final String AGED_BRIE = "Aged Brie";
    public static final int MAX_QUALITY = 50;
    private static final int BACKSTAGE_PASS_MEDIUM_THRESHOLD = 11;
    private static final int BACKSTAGE_PASS_URGENT_THRESHOLD = 6;
    public static final int MIN_QUALITY = 0;
    public static final int EXPIRED_SELL_IN = 0;
    public static final String CONJURED = "Conjured";

    Item[] items;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void updateQuality() {
        for (Item item : items) {
            updateItem(item);
        }
    }

    private void updateItem(Item item) {
        switch (item.name) {
            case AGED_BRIE -> {
                increaseQuality(item);
                decreaseSellIn(item);
                if (item.sellIn < EXPIRED_SELL_IN) {
                    increaseQuality(item);
                }
            }
            case BACKSTAGE_PASSES -> {
                increaseQuality(item);
                if (item.sellIn < BACKSTAGE_PASS_MEDIUM_THRESHOLD) {
                    increaseQuality(item);
                }
                if (item.sellIn < BACKSTAGE_PASS_URGENT_THRESHOLD) {
                    increaseQuality(item);
                }
                decreaseSellIn(item);
                if (item.sellIn < EXPIRED_SELL_IN) {
                    item.quality = MIN_QUALITY;
                }
            }
            case SULFURAS -> {
                // No actions needed
            }
            case CONJURED -> {
                decreaseQuality(item);
                if (item.quality > MIN_QUALITY) {
                    if (!item.name.equals(SULFURAS)) {
                        item.quality = item.quality - 1;
                    }
                    decreaseSellIn(item);
                    if (item.sellIn < EXPIRED_SELL_IN) {
                        decreaseQuality(item);
                        decreaseQuality(item);
                    }
                }
            }
            default -> {
                decreaseQuality(item);
                decreaseSellIn(item);
                if (item.sellIn < EXPIRED_SELL_IN) {
                    decreaseQuality(item);
                }
            }
        }
    }

    private void decreaseQuality(Item item) {
        if (item.quality > MIN_QUALITY) {
            if (!item.name.equals(SULFURAS)) {
                item.quality = item.quality - 1;
            }
        }
    }

    private void decreaseSellIn(Item item) {
        item.sellIn = item.sellIn - 1;
    }

    private void increaseQuality(Item item) {
        if (item.quality < MAX_QUALITY) {
            item.quality = item.quality + 1;
        }
    }
}