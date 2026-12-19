
package com.example.examplemod;


import com.mojang.logging.LogUtils;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(Main.MOD_ID)
public class Main {

    public static final String MOD_ID = "first_mod";

    private static final Logger LOGGER = LogUtils.getLogger();

    public Main(FMLJavaModLoadingContext context) {
        System.out.println("Hello from sout!!!");
        LOGGER.info("Hello from LOGGER!!!");
        var modEventBus = context.getModEventBus();

        ModBlocks.BLOCKS_REGISTER.register(modEventBus);
        ModItems.ITEMS_REGISTER.register(modEventBus);

        ModFluids.FLUID_TYPES_REGISTER.register(modEventBus);
        ModFluids.FLUIDS_REGISTER.register(modEventBus);

        ModCreativeModeTabs.register(modEventBus);

    }
}