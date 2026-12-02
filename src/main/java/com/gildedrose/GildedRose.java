package com.gildedrose;

class GildedRose 
{
    private static final String SULFURAS = "Sulfuras, Hand of Ragnaros";
    private static final String AGED_BRIE = "Aged Brie";
    private static final String BACKSTAGE_PASS = "Backstage passes to a TAFKAL80ETC concert";
    private static final int BACKSTAGE_TRIPLE_INCREASE_DAYS = 5;
    private static final int BACKSTAGE_DOUBLE_INCREASE_DAYS = 10;
    private static final int MIN_QUALITY = 0;
    private static final int MAX_QUALITY = 50;
    Item[] items;

    public GildedRose(Item[] items) 
    {
        this.items = items;
    }

    public void updateQuality() 
    {
        for (Item item : items) 
        {       
            if (IsLengendary(item)) continue;
            
            EndOfDay(item);
        }
    }

    private void EndOfDay(Item item)
    {
        if (item.name.equals(AGED_BRIE))
        {
            IncreaseQuality(item, HasPassedSellByDate(item) ? 2 : 1);
        }    
        else if (item.name.equals(BACKSTAGE_PASS))
        { 
            ChangeBackstageQuality(item);
        }
        else if (IsConjured(item))
        {
            DecreaseQuality(item, HasPassedSellByDate(item) ? 4 : 2);
        }
        else
        {
            DecreaseQuality(item, HasPassedSellByDate(item) ? 2 : 1);
        }
        
        LimitQuality(item);
        
        item.sellIn -= 1;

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
        if (item.sellIn <= BACKSTAGE_DOUBLE_INCREASE_DAYS) IncreaseQuality(item, 1);
        if (item.sellIn <= BACKSTAGE_TRIPLE_INCREASE_DAYS) IncreaseQuality(item, 1);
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
        return item.name.equals(SULFURAS);
    }
}