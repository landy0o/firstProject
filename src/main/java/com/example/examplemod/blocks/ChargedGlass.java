package com.example.examplemod.blocks;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;

public class ChargedGlass extends Block {

    public ChargedGlass() {
        super(BlockBehaviour.Properties.of()
                .mapColor(MapColor.COLOR_YELLOW)
                .strength(0.3F, 3.0F)
                .sound(SoundType.GLASS)
                .lightLevel(state -> 15)
        );
    }
}
