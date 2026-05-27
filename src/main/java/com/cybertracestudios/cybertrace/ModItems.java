package com.cybertracestudios.cybertrace;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {

    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(Registries.ITEM, CyberTrace.MODID);

    public static final DeferredHolder<Item, Item> DEBUG_CHIP =
            ITEMS.register("debug_chip",
                    () -> new DebugChipItem(new Item.Properties()));

    public static final DeferredHolder<Item, Item> QUANTUM_CORE =
            ITEMS.register("quantum_core",
                    () -> new QuantumCoreItem(new Item.Properties()));

    public static void register(IEventBus bus) {
        ITEMS.register(bus);
    }
}