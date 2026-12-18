package com.example.examplemod;



import com.example.examplemod.items.ChargedFragment;
import com.example.examplemod.items.ChargedWand;
import com.example.examplemod.items.DischargedFragment;
import com.example.examplemod.items.Wand;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;

import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.ArrayList;
import java.util.function.Supplier;

public class ModItems {

    public static ArrayList<RegistryObject<Item>> registered_items = new ArrayList<>();

    public static final DeferredRegister<Item> ITEMS_REGISTER =
            DeferredRegister.create(
                    ForgeRegistries.ITEMS,
                    Main.MOD_ID
            );

    public static RegistryObject<Item> register(String name, Supplier<Item> itemConstructor){
        var item = ITEMS_REGISTER.register(name, itemConstructor);
        registered_items.add(item);
        return item;
    }

    public static RegistryObject<Item> register_base_on_block(RegistryObject<Block> block){
        return register(block.getId().getPath(), () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static final RegistryObject<Item> FIRST_BLOCK_ITEM = register_base_on_block(ModBlocks.FIRST_BLOCK);

    public static final RegistryObject<Item> RUBIN_ORE_ITEM = register_base_on_block(ModBlocks.RUBIN_ORE);

    public static final RegistryObject<Item> CHARGED_GLASS_ITEM = register_base_on_block(ModBlocks.CHARGED_GLASS);

    public static final RegistryObject<Item> DISCHARGED_GLASS_ITEM = register_base_on_block(ModBlocks.DISCHARGED_GLASS);

    public static final RegistryObject<Item> DISCHARGED_FRAGMENT_ITEM = register("discharged_fragment", DischargedFragment::new);

    public static final RegistryObject<Item> CHARGED_FRAGMENT_ITEM = register("charged_fragment", ChargedFragment::new);

    public static final RegistryObject<Item> WAND_ITEM = register("wand", Wand::new);

    public static final RegistryObject<Item> CHARGED_WAND_ITEM = register("charged_wand", ChargedWand::new);

}