package net.amitron.eclesia.core.init;

import net.amitron.eclesia.EclesiaMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class CreativeTabInit {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = 
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, EclesiaMod.MODID);

    public static final RegistryObject<CreativeModeTab> ECLESIA_TAB = CREATIVE_MODE_TABS.register("eclesia_tab", 
        () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.eclesia_tab"))
            .icon(() -> ItemInit.ECLESIUM_INGOT.get().getDefaultInstance())
            .displayItems((parameters, output) -> {
                
                output.accept(ItemInit.ECLESIUM_INGOT.get());
                output.accept(ItemInit.ECLESIUM_ORE_ITEM.get());
                output.accept(ItemInit.SUPER_DIAMOND_BLOCK_ITEM.get());
                
            }).build());
}