package com.logan.techmod.client;

import com.logan.techmod.menu.ModMenus;
import net.minecraft.client.gui.screens.MenuScreens;

public final class ModMenuScreens {
    private ModMenuScreens() {}

    public static void register() {
        MenuScreens.register(ModMenus.CRUSHER.get(), MachineScreen::new);
        MenuScreens.register(ModMenus.ORE_WASHER.get(), MachineScreen::new);
        MenuScreens.register(ModMenus.MELTER.get(), MachineScreen::new);
        MenuScreens.register(ModMenus.CASTING_BASIN.get(), MachineScreen::new);
    }
}
