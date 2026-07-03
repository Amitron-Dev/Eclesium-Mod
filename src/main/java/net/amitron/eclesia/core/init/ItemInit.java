package net.amitron.eclesia.core.init;

import net.amitron.eclesia.EclesiaMod;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ItemInit {
    public static final DeferredRegister<Item> ITEMS = 
            DeferredRegister.create(ForgeRegistries.ITEMS, EclesiaMod.MODID);

    // items
    
    public static final RegistryObject<Item> ECLESIUM_INGOT = ITEMS.register("eclesium_ingot", 
        () -> new Item(new Item.Properties())
    );

    // items des blocks
    
    public static final RegistryObject<Item> ECLESIUM_ORE_ITEM = ITEMS.register("eclesium_ore", 
        () -> new BlockItem(BlockInit.ECLESIUM_ORE.get(), new Item.Properties())
    );
    
    public static final RegistryObject<Item> SUPER_DIAMOND_BLOCK_ITEM = ITEMS.register("super_diamond_block", 
        () -> new BlockItem(BlockInit.SUPER_DIAMOND_BLOCK.get(), new Item.Properties())
    );
}