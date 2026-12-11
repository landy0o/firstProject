package com.example.examplemod.blocks;


import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;

public class FirstBlock extends Block {

    public FirstBlock() {
        super(BlockBehaviour.Properties.of()
                .mapColor(MapColor.COLOR_YELLOW)
                .strength(3.0F, 6.0F) // 1 - сколько он будет копаться (твердость) | 2 - устойчивость к взрыву
                .sound(SoundType.STONE)
                .requiresCorrectToolForDrops());
    }
}
