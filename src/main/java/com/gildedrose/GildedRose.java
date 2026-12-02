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

    public void updateQuality() 
    {
        for (int i = 0; i < items.length; i++) 
        {
            if (IsLengendary(items[i])) continue;

            if (items[i].name.equals(AGED_BRIE))
            {
                IncreaseQuality(items[i], HasPassedSellByDate(items[i]) ? 2 : 1);
            }                
            else if (items[i].name.equals(BACKSTAGE_PASS))
            { 
                ChangeBackstageQuality(items[i]);
            }
            else if (IsConjured(items[i]))
            {
                DecreaseQuality(items[i], HasPassedSellByDate(items[i]) ? 4 : 2);
            }
            else
            {
                DecreaseQuality(items[i], HasPassedSellByDate(items[i]) ? 2 : 1);
            }
            
            items[i].sellIn -= 1;
            
            if (items[i].quality < MIN_QUALITY)
            {
                items[i].quality = MIN_QUALITY;
            }

            if (items[i].quality > MAX_QUALITY)
            {
                items[i].quality = MAX_QUALITY;
            }
        }
    }

    private void ChangeBackstageQuality(Item item) 
    {
        IncreaseQuality(item, 1);
        if (item.sellIn < BACKSTAGE_DOUBLE_INCREASE_DAYS) IncreaseQuality(item, 1);
        if (item.sellIn < BACKSTAGE_TRIPLE_INCREASE_DAYS) IncreaseQuality(item, 1);
        if(HasPassedSellByDate(item)) item.quality = MIN_QUALITY;
    }

    public void IncreaseQuality(Item item, int howMuch)
    {
        item.quality += howMuch;
    }
    
    public void DecreaseQuality(Item item, int howMuch)
    {
        item.quality -= howMuch;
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