package com.gildedrose;

class GildedRose 
{
    private static final String AGED_BRIE = "Aged Brie";
    private static final String BACKSTAGE_PASS = "Backstage passes to a TAFKAL80ETC concert";
    private static final int BACKSTAGE_TRIPLE_INCREASE_DAYS = 6;
    private static final int BACKSTAGE_DOUBLE_INCREASE_DAYS = 11;
    private static final int MIN_QUALITY = 0;
    private static final int MAX_QUALITY = 50;
    Item[] items;

    public GildedRose(Item[] items) 
    {
        this.items = items;
    }

    public void EndOfDay() 
    {
        for (int i = 0; i < items.length; i++) 
        {       
            if (IsLengendary(items[i])) continue;
            
            UpdateQuality(items[i]);
            LimitQuality(items[i]);
            
            items[i].sellIn -= 1;
        }
    }

    private void UpdateQuality(Item item)
    {
        if (item.name.equals(AGED_BRIE))
        {
            IncreaseQuality(item, HasPassedSellByDate(item) ? 2 : 1);
            return;
        }    

        if (item.name.equals(BACKSTAGE_PASS))
        { 
            ChangeBackstageQuality(item);
            return;
        }

        if (IsConjured(item))
        {
            DecreaseQuality(item, HasPassedSellByDate(item) ? 4 : 2);
            return;
        }

        DecreaseQuality(item, HasPassedSellByDate(item) ? 2 : 1);
        return;
    }

    private void LimitQuality(Item item) 
    {
        if (item.quality < MIN_QUALITY) item.quality = MIN_QUALITY;
        if (item.quality > MAX_QUALITY) item.quality = MAX_QUALITY;
    }

    private void IncreaseQuality(Item item, int howMuch)
    {
        item.quality += howMuch;
    }
    
    private void DecreaseQuality(Item item, int howMuch)
    {
        item.quality -= howMuch;
    }

    private void ChangeBackstageQuality(Item item) 
    {
        IncreaseQuality(item, 1);
        if (item.sellIn < BACKSTAGE_DOUBLE_INCREASE_DAYS) IncreaseQuality(item, 1);
        if (item.sellIn < BACKSTAGE_TRIPLE_INCREASE_DAYS) IncreaseQuality(item, 1);
        if(HasPassedSellByDate(item)) item.quality = MIN_QUALITY;
    }

    private boolean IsConjured(Item item)
    {
        return item.name.startsWith("Conjured");
    }

    private boolean HasPassedSellByDate(Item item) 
    {
        return item.sellIn <= 0;
    }

    private boolean IsLengendary(Item item)
    {
        return item.name.equals("Sulfuras, Hand of Ragnaros");
    }
}