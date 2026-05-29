package com.logan.techmod;

import com.logan.techmod.block.entity.ModBlockEntities;
import com.logan.techmod.client.ModMenuScreens;
import com.logan.techmod.registry.ModBlocks;
import com.logan.techmod.registry.ModDataComponents;
import com.logan.techmod.registry.ModFluids;
import com.logan.techmod.registry.ModItems;
import com.logan.techmod.menu.ModMenus;
import com.mojang.logging.LogUtils;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(TechMod.MODID)
public class TechMod {
    public static final String MODID = "techmod";
    private static final Logger LOGGER = LogUtils.getLogger();

    public TechMod() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        modEventBus.addListener(this::commonSetup);

        ModBlocks.BLOCKS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        ModFluids.FLUID_TYPES.register(modEventBus);
        ModFluids.FLUIDS.register(modEventBus);
        ModBlockEntities.BLOCK_ENTITIES.register(modEventBus);
        ModMenus.MENUS.register(modEventBus);
        ModDataComponents.DATA_COMPONENT_TYPES.register(modEventBus);

        modEventBus.addListener(this::addCreative);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        LOGGER.info("Minecraft Tech Mod v0.1 — mechanical era metallurgy");
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.NATURAL_BLOCKS) {
            event.accept(ModBlocks.TIN_ORE);
            event.accept(ModBlocks.DEEPSLATE_TIN_ORE);
        }
        if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            event.accept(ModItems.RAW_TIN);
            event.accept(ModItems.CRUSHED_TIN);
            event.accept(ModItems.GANGUE);
            event.accept(ModItems.TIN_INGOT);
            event.accept(ModItems.TIN_NUGGET);
            event.accept(ModItems.PLATE_MOLD);
            event.accept(ModItems.PROSPECTOR_PICK);
            event.accept(ModItems.MOLTEN_TIN_BUCKET);
        }
        if (event.getTabKey() == CreativeModeTabs.FUNCTIONAL_BLOCKS) {
            event.accept(ModBlocks.CRUSHER);
            event.accept(ModBlocks.ORE_WASHER);
            event.accept(ModBlocks.MELTER);
            event.accept(ModBlocks.CASTING_BASIN);
        }
    }

    @Mod.EventBusSubscriber(modid = MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {
            event.enqueueWork(ModMenuScreens::register);
        }
    }
}
