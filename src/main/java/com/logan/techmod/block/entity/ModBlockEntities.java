package com.logan.techmod.block.entity;

import com.logan.techmod.TechMod;
import com.logan.techmod.registry.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public final class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, TechMod.MODID);

    public static final RegistryObject<BlockEntityType<CrusherBlockEntity>> CRUSHER =
            BLOCK_ENTITIES.register("crusher", () -> BlockEntityType.Builder
                    .of(CrusherBlockEntity::new, ModBlocks.CRUSHER.get())
                    .build(null));

    public static final RegistryObject<BlockEntityType<WasherBlockEntity>> ORE_WASHER =
            BLOCK_ENTITIES.register("ore_washer", () -> BlockEntityType.Builder
                    .of(WasherBlockEntity::new, ModBlocks.ORE_WASHER.get())
                    .build(null));

    public static final RegistryObject<BlockEntityType<MelterBlockEntity>> MELTER =
            BLOCK_ENTITIES.register("melter", () -> BlockEntityType.Builder
                    .of(MelterBlockEntity::new, ModBlocks.MELTER.get())
                    .build(null));

    public static final RegistryObject<BlockEntityType<CastingBasinBlockEntity>> CASTING_BASIN =
            BLOCK_ENTITIES.register("casting_basin", () -> BlockEntityType.Builder
                    .of(CastingBasinBlockEntity::new, ModBlocks.CASTING_BASIN.get())
                    .build(null));

    private ModBlockEntities() {}
}
