package com.logan.techmod.registry;

import com.logan.techmod.TechMod;
import com.mojang.serialization.Codec;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public final class ModDataComponents {
    public static final DeferredRegister<DataComponentType<?>> DATA_COMPONENT_TYPES =
            DeferredRegister.create(Registries.DATA_COMPONENT_TYPE, TechMod.MODID);

    public static final RegistryObject<DataComponentType<Integer>> PURITY = DATA_COMPONENT_TYPES.register(
            "purity",
            () -> DataComponentType.<Integer>builder()
                    .persistent(Codec.intRange(0, 1000))
                    .networkSynchronized(ByteBufCodecs.VAR_INT)
                    .cacheEncoding()
                    .build());

    private ModDataComponents() {}
}
