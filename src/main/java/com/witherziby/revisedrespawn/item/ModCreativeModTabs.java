package com.witherziby.revisedrespawn.item;

import com.witherziby.revisedrespawn.RevisedRespawn;
import com.witherziby.revisedrespawn.block.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeModTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, RevisedRespawn.MODID);

    public static final RegistryObject<CreativeModeTab> RESPAWN_TAB = CREATIVE_MODE_TABS.register("respawn_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModBlocks.RESPAWN_CHALICE.get()))
                    .title(Component.translatable("creativetab.respawn_tab"))
                    .displayItems((pParameters, pOutput) -> {
                        pOutput.accept(ModBlocks.RESPAWN_CHALICE.get());
                        pOutput.accept(ModBlocks.FRAGILE_RESPAWN_CHALICE.get());
                    })
                    .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
