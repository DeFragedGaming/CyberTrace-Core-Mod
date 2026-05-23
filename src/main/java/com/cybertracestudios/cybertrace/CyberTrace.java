package com.cybertracestudios.cybertrace;

import com.cybertracestudios.cybertrace.registry.ModItems;
import com.cybertracestudios.cybertrace.registry.ModTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModLoadingContext;

@Mod(CyberTrace.MODID)
public class CyberTrace {

    public static final String MODID = "cybertrace";

    public CyberTrace() {
        IEventBus bus = ModLoadingContext.get()
                .getActiveContainer()
                .getEventBus();

        ModItems.register(bus);
        ModTabs.register(bus);
    }
}