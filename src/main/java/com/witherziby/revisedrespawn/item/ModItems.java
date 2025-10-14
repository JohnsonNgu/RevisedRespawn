package com.witherziby.revisedrespawn.item;

import com.witherziby.revisedrespawn.RevisedRespawn;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, RevisedRespawn.MODID);

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
