package com.logan.techmod.menu;

import com.logan.techmod.TechMod;
import net.minecraft.core.BlockPos;
import net.minecraft.world.inventory.MenuType;
import net.minecraftforge.common.extensions.IForgeMenuType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModMenus {
    public static final DeferredRegister<MenuType<?>> MENUS =
            DeferredRegister.create(ForgeRegistries.MENU_TYPES, TechMod.MODID);

    public static final RegistryObject<MenuType<CrusherMenu>> CRUSHER = MENUS.register("crusher",
            () -> IForgeMenuType.create((windowId, inv, buf) ->
                    new CrusherMenu(windowId, inv, buf.readBlockPos())));

    public static final RegistryObject<MenuType<WasherMenu>> ORE_WASHER = MENUS.register("ore_washer",
            () -> IForgeMenuType.create((windowId, inv, buf) ->
                    new WasherMenu(windowId, inv, buf.readBlockPos())));

    public static final RegistryObject<MenuType<MelterMenu>> MELTER = MENUS.register("melter",
            () -> IForgeMenuType.create((windowId, inv, buf) ->
                    new MelterMenu(windowId, inv, buf.readBlockPos())));

    public static final RegistryObject<MenuType<CastingBasinMenu>> CASTING_BASIN = MENUS.register("casting_basin",
            () -> IForgeMenuType.create((windowId, inv, buf) ->
                    new CastingBasinMenu(windowId, inv, buf.readBlockPos())));

    private ModMenus() {}
}
