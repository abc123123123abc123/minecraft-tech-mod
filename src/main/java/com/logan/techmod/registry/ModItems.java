package com.logan.techmod.registry;

import com.logan.techmod.TechMod;
import com.logan.techmod.item.PurityItem;
import com.logan.techmod.item.ProspectorPickItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Tiers;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, TechMod.MODID);

    public static final RegistryObject<Item> TIN_ORE_ITEM = ITEMS.register("tin_ore",
            () -> new BlockItem(ModBlocks.TIN_ORE.get(), new Item.Properties()));
    public static final RegistryObject<Item> DEEPSLATE_TIN_ORE_ITEM = ITEMS.register("deepslate_tin_ore",
            () -> new BlockItem(ModBlocks.DEEPSLATE_TIN_ORE.get(), new Item.Properties()));
    public static final RegistryObject<Item> CRUSHER_ITEM = ITEMS.register("crusher",
            () -> new BlockItem(ModBlocks.CRUSHER.get(), new Item.Properties()));
    public static final RegistryObject<Item> ORE_WASHER_ITEM = ITEMS.register("ore_washer",
            () -> new BlockItem(ModBlocks.ORE_WASHER.get(), new Item.Properties()));
    public static final RegistryObject<Item> MELTER_ITEM = ITEMS.register("melter",
            () -> new BlockItem(ModBlocks.MELTER.get(), new Item.Properties()));
    public static final RegistryObject<Item> CASTING_BASIN_ITEM = ITEMS.register("casting_basin",
            () -> new BlockItem(ModBlocks.CASTING_BASIN.get(), new Item.Properties()));

    public static final RegistryObject<Item> RAW_TIN = ITEMS.register("raw_tin", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> CRUSHED_TIN = ITEMS.register("crushed_tin",
            () -> new PurityItem(new Item.Properties()));
    public static final RegistryObject<Item> GANGUE = ITEMS.register("gangue", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> TIN_INGOT = ITEMS.register("tin_ingot", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> TIN_NUGGET = ITEMS.register("tin_nugget", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> PLATE_MOLD = ITEMS.register("plate_mold", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> PROSPECTOR_PICK = ITEMS.register("prospector_pick",
            () -> new ProspectorPickItem(Tiers.IRON, new Item.Properties().durability(450)));

    public static final RegistryObject<Item> MOLTEN_TIN_BUCKET = ITEMS.register("molten_tin_bucket",
            () -> new BucketItem(ModFluids.MOLTEN_TIN.get(), new Item.Properties()
                    .craftRemainder(Items.BUCKET)
                    .stacksTo(1)));

    private ModItems() {}
}
