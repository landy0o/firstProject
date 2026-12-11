package com.example.examplemod;


import com.example.examplemod.blocks.ChargedGlass;
import com.example.examplemod.blocks.DischargedGlass;
import com.example.examplemod.blocks.FirstBlock;
import com.example.examplemod.blocks.RubinOre;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;

import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.ArrayList;
import java.util.function.Supplier;

public class ModBlocks {

    public static ArrayList<RegistryObject<Block>> registered_blocks = new ArrayList<>();

    public static RegistryObject<Block> register(String name, Supplier<Block> blockConstructor){
        var block = BLOCKS_REGISTER.register(name, blockConstructor);
        registered_blocks.add(block);
        return block;
    }

    public static final DeferredRegister<Block> BLOCKS_REGISTER =
            DeferredRegister.create(
                    ForgeRegistries.BLOCKS,
                    Main.MOD_ID
            );

    public static final RegistryObject<Block> FIRST_BLOCK =
            register("first_block", FirstBlock::new);

    public static final RegistryObject<Block> RUBIN_ORE =
            register("rubin_ore", RubinOre::new);

    public static final RegistryObject<Block> CHARGED_GLASS =
            register("charged_glass", ChargedGlass::new);

    public static final RegistryObject<Block> DISCHARGED_GLASS =
            register("discharged_glass", DischargedGlass::new);

}