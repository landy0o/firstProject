package com.example.examplemod.items;

import com.example.examplemod.ModFluids;
import com.example.examplemod.ModItems;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraftforge.registries.RegistryObject;

public class OilBucket extends BucketItem {

    public OilBucket() {
        super(ModFluids.OIL_STILL, new Item.Properties()
                .craftRemainder(Items.BUCKET)
                .stacksTo(1));
    }

}
