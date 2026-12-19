package com.example.examplemod.blocks;

import com.example.examplemod.ModBlocks;
import com.example.examplemod.ModFluids;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.registries.RegistryObject;

public class OilBlock extends LiquidBlock {

    public OilBlock() {
        super(ModFluids.OIL_STILL, BlockBehaviour.Properties.copy(Blocks.WATER));
    }

}
