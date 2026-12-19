package com.example.examplemod.fluids;

import com.example.examplemod.ModBlocks;
import com.example.examplemod.ModFluids;
import com.example.examplemod.ModItems;
import net.minecraftforge.fluids.ForgeFlowingFluid;

public class OilFluidProperties {

    // Свойства жидкости: ведём себя как лава — медленно течём и не создаём бесконечные источники
    public static final ForgeFlowingFluid.Properties OIL_PROPERTIES =
            new ForgeFlowingFluid.Properties(ModFluids.OIL_TYPE, ModFluids.OIL_STILL, ModFluids.OIL_FLOWING)
                    .block(ModBlocks.OIL_BLOCK)
                    .bucket(ModItems.OIL_BUCKET)
                    .slopeFindDistance(2)
                    .levelDecreasePerBlock(1)
                    .tickRate(30)
                    .explosionResistance(100.0F);

    private OilFluidProperties() {
    }
}
