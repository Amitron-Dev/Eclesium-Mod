package net.amitron.eclesia.core.init;

import net.amitron.eclesia.EclesiaMod;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class BlockInit {
    public static final DeferredRegister<Block> BLOCKS = 
            DeferredRegister.create(ForgeRegistries.BLOCKS, EclesiaMod.MODID);

    
    public static final RegistryObject<Block> ECLESIUM_ORE = BLOCKS.register("eclesium_ore", 
        () -> new Block(BlockBehaviour.Properties.of()
                .mapColor(MapColor.STONE)
                .strength(3.0f, 6.0f)
                .requiresCorrectToolForDrops())
    );
    
    public static final RegistryObject<Block> SUPER_DIAMOND_BLOCK = BLOCKS.register("super_diamond_block", 
        () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.DIAMOND).strength(5.0f))
    );
}