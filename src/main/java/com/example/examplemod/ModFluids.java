package com.example.examplemod;


import com.example.examplemod.fluids.OilFluidProperties;
import com.example.examplemod.fluids.OilFluidType;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.minecraftforge.fluids.FluidType;
import net.minecraftforge.fluids.ForgeFlowingFluid;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;

public class ModFluids {

    public static final DeferredRegister<FluidType> FLUID_TYPES_REGISTER =
            DeferredRegister.create(
                    ForgeRegistries.Keys.FLUID_TYPES,
                    Main.MOD_ID
            );

    public static final DeferredRegister<Fluid> FLUIDS_REGISTER =
            DeferredRegister.create(
                    ForgeRegistries.FLUIDS,
                    Main.MOD_ID
            );

    public static <T extends Fluid> RegistryObject<T> register(String name, Supplier<T> fluidConstructor){
        return FLUIDS_REGISTER.register(name, fluidConstructor);
    }

    public static final RegistryObject<FluidType> OIL_TYPE = FLUID_TYPES_REGISTER.register("oil", OilFluidType::new);

    public static final RegistryObject<FlowingFluid> OIL_STILL = register("oil", () -> new ForgeFlowingFluid.Source(OilFluidProperties.OIL_PROPERTIES));

    public static final RegistryObject<FlowingFluid> OIL_FLOWING = register("flowing_oil", () -> new ForgeFlowingFluid.Flowing(OilFluidProperties.OIL_PROPERTIES));
}
