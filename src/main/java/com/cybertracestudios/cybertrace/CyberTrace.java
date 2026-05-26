package com.cybertracestudios.cybertrace;

import com.cybertracestudios.cybertrace.core.boot.CTOSBootManager;
import com.cybertracestudios.cybertrace.core.module.*;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

import java.util.Collections;

@Mod(CyberTrace.MODID)
public class CyberTrace {

    public static final String MODID = "cybertrace";

    public CyberTrace(IEventBus modEventBus) {



        ModItems.register(modEventBus);
        ModTabs.register(modEventBus);

        CTOSModuleRegistry.get().register(
                new CTOSModule(
                        new CTOSModuleId("core"),
                        "CTOS Core",
                        Collections.emptySet()
                )
        );

        registerBootSteps();
    }

    private void registerBootSteps() {
        CTOSBootManager.get().addStep(ctx -> ctx.log("Booting CyberTrace OS..."));
        CTOSBootManager.get().addStep(ctx -> ctx.log("Detecting Minecraft world environment..."));
        CTOSBootManager.get().addStep(ctx -> ctx.log("Scanning internal data strands..."));
        CTOSBootManager.get().addStep(ctx -> ctx.log("Loading chunk interface..."));
        CTOSBootManager.get().addStep(ctx -> ctx.log("Initializing block registry..."));
        CTOSBootManager.get().addStep(ctx -> ctx.log("Synchronizing energy grid..."));
        CTOSBootManager.get().addStep(ctx -> ctx.log("Mounting player interface..."));
        CTOSBootManager.get().addStep(ctx -> ctx.log("Loading command shell..."));
        CTOSBootManager.get().addStep(ctx -> ctx.log("Connecting to world server..."));
        CTOSBootManager.get().addStep(ctx -> ctx.log("Verifying machine registry..."));
        CTOSBootManager.get().addStep(ctx -> ctx.log("Finalizing system integrity checks..."));
        CTOSBootManager.get().addStep(ctx -> ctx.log("SYSTEM ONLINE"));
    }
}