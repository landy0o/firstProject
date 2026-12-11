package com.example.examplemod.blocks;


import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.levelgen.feature.GlowstoneFeature;
import net.minecraft.world.level.material.MapColor;

public class RubinOre extends LightningRodBlock { // LightningRodBlock / Block

    public RubinOre() {
        super(BlockBehaviour.Properties.of()
                .mapColor(MapColor.COLOR_YELLOW)
                .strength(5.0F, 3.0F)
                .sound(SoundType.STONE)
                .requiresCorrectToolForDrops() // можно добавить: .lightLevel(state -> 15) для добавления уровня освещения блока
        );
    }
}