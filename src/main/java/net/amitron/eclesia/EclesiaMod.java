package net.amitron.eclesia;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.amitron.eclesia.core.init.BlockInit;
import net.amitron.eclesia.core.init.CreativeTabInit;
import net.amitron.eclesia.core.init.ItemInit;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(EclesiaMod.MODID)
public class EclesiaMod {
    public static final String MODID = "eclesiamod";
    private static final Logger LOGGER = LogUtils.getLogger();

    public EclesiaMod() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        BlockInit.BLOCKS.register(modEventBus);
        ItemInit.ITEMS.register(modEventBus);
        CreativeTabInit.CREATIVE_MODE_TABS.register(modEventBus);

        MinecraftForge.EVENT_BUS.register(this);
        
        LOGGER.info("EclesiaMod est correctement initialisé et structuré !");
    }
}