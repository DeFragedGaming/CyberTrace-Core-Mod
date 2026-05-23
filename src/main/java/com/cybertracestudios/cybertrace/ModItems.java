package com.cybertracestudios.cybertrace.registry;

import com.cybertracestudios.cybertrace.CyberTrace;
import net.minecraft.world.item.Item;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.bus.api.IEventBus;

public class ModItems {

    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(Registries.ITEM, CyberTrace.MODID);

    public static final DeferredHolder<Item, Item> DEBUG_CHIP =
            ITEMS.register("debug_chip",
                    () -> new Item(new Item.Properties().stacksTo(1)));

    public static void register(IEventBus bus) {
        ITEMS.register(bus);
    }
}