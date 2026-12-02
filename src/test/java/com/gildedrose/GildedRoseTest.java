package com.gildedrose;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class GildedRoseTest {

    private static final String NORMAL_ITEM = "+5 Dexterity Vest";
    private static final String AGED_BRIE = "Aged Brie";
    private static final String SULFURAS = "Sulfuras, Hand of Ragnaros";
    private static final String BACKSTAGE_PASS = "Backstage passes to a TAFKAL80ETC concert";

    @Nested
    class NormalItems {

        @Test
        void loseOneQualityPointBeforeTheSellByDate() {
            Item item = afterOneDay(NORMAL_ITEM, 10, 20);

            assertItem(item, 9, 19);
        }

        @Test
        void loseOneQualityPointOnTheLastDayToSell() {
            Item item = afterOneDay(NORMAL_ITEM, 1, 20);

            assertItem(item, 0, 19);
        }

        @Test
        void loseTwoQualityPointsOnceTheSellByDateHasPassed() {
            Item item = afterOneDay(NORMAL_ITEM, 0, 20);

            assertItem(item, -1, 18);
        }

        @Test
        void keepLosingTwoQualityPointsLongAfterTheSellByDate() {
            Item item = afterOneDay(NORMAL_ITEM, -5, 20);

            assertItem(item, -6, 18);
        }

        @Test
        void neverHaveNegativeQuality() {
            Item item = afterOneDay(NORMAL_ITEM, 5, 0);

            assertItem(item, 4, 0);
        }

        @Test
        void neverHaveNegativeQualityAfterTheSellByDate() {
            Item item = afterOneDay(NORMAL_ITEM, 0, 1);

            assertItem(item, -1, 0);
        }

        @Test
        void stayAtZeroQualityAfterTheSellByDate() {
            Item item = afterOneDay(NORMAL_ITEM, -1, 0);

            assertItem(item, -2, 0);
        }
    }

    @Nested
    class AgedBrie {

        @Test
        void gainsOneQualityPointBeforeTheSellByDate() {
            Item item = afterOneDay(AGED_BRIE, 10, 20);

            assertItem(item, 9, 21);
        }

        @Test
        void gainsOneQualityPointOnTheLastDayToSell() {
            Item item = afterOneDay(AGED_BRIE, 1, 20);

            assertItem(item, 0, 21);
        }

        @Test
        void gainsTwoQualityPointsOnceTheSellByDateHasPassed() {
            Item item = afterOneDay(AGED_BRIE, 0, 20);

            assertItem(item, -1, 22);
        }

        @Test
        void neverGoesAboveFiftyQuality() {
            Item item = afterOneDay(AGED_BRIE, 10, 50);

            assertItem(item, 9, 50);
        }

        @Test
        void stopsAtFiftyQualityAfterTheSellByDate() {
            Item item = afterOneDay(AGED_BRIE, 0, 49);

            assertItem(item, -1, 50);
        }

        @Test
        void staysAtFiftyQualityAfterTheSellByDate() {
            Item item = afterOneDay(AGED_BRIE, -3, 50);

            assertItem(item, -4, 50);
        }
    }

    @Nested
    class Sulfuras {

        @Test
        void neverChangesBeforeTheSellByDate() {
            Item item = afterOneDay(SULFURAS, 10, 80);

            assertItem(item, 10, 80);
        }

        @Test
        void neverChangesOnTheSellByDate() {
            Item item = afterOneDay(SULFURAS, 0, 80);

            assertItem(item, 0, 80);
        }

        @Test
        void neverChangesAfterTheSellByDate() {
            Item item = afterOneDay(SULFURAS, -1, 80);

            assertItem(item, -1, 80);
        }
    }

    @Nested
    class BackstagePasses {

        @Test
        void gainOneQualityPointWhenTheConcertIsMoreThanTenDaysAway() {
            Item item = afterOneDay(BACKSTAGE_PASS, 15, 20);

            assertItem(item, 14, 21);
        }

        @Test
        void gainOneQualityPointWhenTheConcertIsElevenDaysAway() {
            Item item = afterOneDay(BACKSTAGE_PASS, 11, 20);

            assertItem(item, 10, 21);
        }

        @Test
        void gainTwoQualityPointsWhenTheConcertIsTenDaysAway() {
            Item item = afterOneDay(BACKSTAGE_PASS, 10, 20);

            assertItem(item, 9, 22);
        }

        @Test
        void gainTwoQualityPointsWhenTheConcertIsSixDaysAway() {
            Item item = afterOneDay(BACKSTAGE_PASS, 6, 20);

            assertItem(item, 5, 22);
        }

        @Test
        void gainThreeQualityPointsWhenTheConcertIsFiveDaysAway() {
            Item item = afterOneDay(BACKSTAGE_PASS, 5, 20);

            assertItem(item, 4, 23);
        }

        @Test
        void gainThreeQualityPointsOnTheDayBeforeTheConcert() {
            Item item = afterOneDay(BACKSTAGE_PASS, 1, 20);

            assertItem(item, 0, 23);
        }

        @Test
        void dropToZeroQualityAfterTheConcert() {
            Item item = afterOneDay(BACKSTAGE_PASS, 0, 20);

            assertItem(item, -1, 0);
        }

        @Test
        void stayAtZeroQualityLongAfterTheConcert() {
            Item item = afterOneDay(BACKSTAGE_PASS, -3, 0);

            assertItem(item, -4, 0);
        }

        @Test
        void neverGoAboveFiftyQualityWhenTheConcertIsFarAway() {
            Item item = afterOneDay(BACKSTAGE_PASS, 15, 50);

            assertItem(item, 14, 50);
        }

        @Test
        void stopAtFiftyQualityWhenTheConcertIsTenDaysAway() {
            Item item = afterOneDay(BACKSTAGE_PASS, 10, 49);

            assertItem(item, 9, 50);
        }

        @Test
        void stopAtFiftyQualityWhenTheConcertIsFiveDaysAway() {
            Item item = afterOneDay(BACKSTAGE_PASS, 5, 48);

            assertItem(item, 4, 50);
        }

        @Test
        void stayAtFiftyQualityWhenTheConcertIsFiveDaysAway() {
            Item item = afterOneDay(BACKSTAGE_PASS, 5, 50);

            assertItem(item, 4, 50);
        }
    }

    @Nested
    class TheWholeInventory {

        @Test
        void namesMustMatchExactlyToGetSpecialRules() {
            Item item = afterOneDay("Aged brie", 10, 20);

            assertItem(item, 9, 19);
        }

        @Test
        void everyItemIsUpdatedInASingleCall() {
            Item vest = new Item(NORMAL_ITEM, 10, 20);
            Item brie = new Item(AGED_BRIE, 2, 0);
            Item sulfuras = new Item(SULFURAS, 0, 80);
            Item pass = new Item(BACKSTAGE_PASS, 5, 49);
            GildedRose inn = new GildedRose(new Item[] {vest, brie, sulfuras, pass});

            inn.updateQuality();

            assertItem(vest, 9, 19);
            assertItem(brie, 1, 1);
            assertItem(sulfuras, 0, 80);
            assertItem(pass, 4, 50);
        }

        @Test
        void anEmptyInventoryIsNotAProblem() {
            GildedRose inn = new GildedRose(new Item[0]);

            inn.updateQuality();

            assertEquals(0, inn.items.length);
        }
    }

    static Item afterOneDay(String name, int sellIn, int quality) {
        Item item = new Item(name, sellIn, quality);
        new GildedRose(new Item[] {item}).updateQuality();
        return item;
    }

    static void assertItem(Item item, int expectedSellIn, int expectedQuality) {
        assertEquals(expectedSellIn, item.sellIn, item.name + ": sellIn");
        assertEquals(expectedQuality, item.quality, item.name + ": quality");
    }
}
