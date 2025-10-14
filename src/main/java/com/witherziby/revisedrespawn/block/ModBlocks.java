package com.witherziby.revisedrespawn.block;

import com.witherziby.revisedrespawn.RevisedRespawn;
import com.witherziby.revisedrespawn.item.ModItems;
import com.witherziby.revisedrespawn.sound.ModSounds;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, RevisedRespawn.MODID);

    public static final RegistryObject<Block> RESPAWN_CHALICE = registerBlock("respawn_chalice",
            () -> new RespawnChalice(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_CYAN).requiresCorrectToolForDrops().instrument(NoteBlockInstrument.BASS).strength(10.0f, 1200.0f).sound(ModSounds.CHALICE_BLOCK_SOUNDS)));

    public static final RegistryObject<Block> FRAGILE_RESPAWN_CHALICE = registerBlock("fragile_respawn_chalice",
            () -> new RespawnChalice(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_YELLOW).noLootTable().instrument(NoteBlockInstrument.BASS).strength(10.0f, 1200.0f).sound(ModSounds.CHALICE_BLOCK_SOUNDS)));

    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block) {
        RegistryObject<T> blockRegistry = BLOCKS.register(name, block);
        registerBlockItem(name, blockRegistry);
        return blockRegistry;
    }

    private static <T extends Block> RegistryObject<Item> registerBlockItem(String name, RegistryObject<T> block) {
        return ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }

}
