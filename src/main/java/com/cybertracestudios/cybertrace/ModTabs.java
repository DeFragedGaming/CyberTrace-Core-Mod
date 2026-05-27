package com.cybertracestudios.cybertrace;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.Registries;

public class ModTabs {

    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, CyberTrace.MODID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> CYBERTRACE_TAB =
            TABS.register("cybertrace_tab", () ->
                    CreativeModeTab.builder()
                            .title(Component.literal("CyberTrace"))
                            .icon(() -> new ItemStack(ModItems.DEBUG_CHIP.get()))
                            .displayItems((params, output) -> {
                                output.accept(ModItems.DEBUG_CHIP.get());
                                output.accept(ModItems.QUANTUM_CORE.get());
                            })
                            .build()
            );

    public static void register(IEventBus bus) {
        TABS.register(bus);
    }
}