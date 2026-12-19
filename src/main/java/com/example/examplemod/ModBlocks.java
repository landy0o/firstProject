package com.example.examplemod;


import com.example.examplemod.blocks.*;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;

import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.ArrayList;
import java.util.function.Supplier;

public class ModBlocks {

    public static ArrayList<RegistryObject<? extends Block>> registered_blocks = new ArrayList<>();

    public static final DeferredRegister<Block> BLOCKS_REGISTER =
            DeferredRegister.create(
                    ForgeRegistries.BLOCKS,
                    Main.MOD_ID
            );

    public static <T extends Block> RegistryObject<T> register(String name, Supplier<T> blockConstructor) {
        var block = BLOCKS_REGISTER.register(name, blockConstructor);
        registered_blocks.add(block);
        return block;
    }

    public static final RegistryObject<Block> FIRST_BLOCK =
            register("first_block", FirstBlock::new);

    public static final RegistryObject<Block> RUBIN_ORE =
            register("rubin_ore", RubinOre::new);

    public static final RegistryObject<Block> CHARGED_GLASS =
            register("charged_glass", ChargedGlass::new);

    public static final RegistryObject<Block> DISCHARGED_GLASS =
            register("discharged_glass", DischargedGlass::new);

    public static final RegistryObject<LiquidBlock> OIL_BLOCK =
            register("oil", OilBlock::new);

}