package com.logan.techmod.registry;

import com.logan.techmod.TechMod;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.material.Fluid;
import net.minecraftforge.client.extensions.common.IClientFluidTypeExtensions;
import net.minecraftforge.common.SoundActions;
import net.minecraftforge.fluids.FluidType;
import net.minecraftforge.fluids.ForgeFlowingFluid;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Consumer;

public final class ModFluids {
    public static final int INGOT_MB = 144;

    public static final DeferredRegister<Fluid> FLUIDS =
            DeferredRegister.create(ForgeRegistries.FLUIDS, TechMod.MODID);
    public static final DeferredRegister<FluidType> FLUID_TYPES =
            DeferredRegister.create(ForgeRegistries.Keys.FLUID_TYPES, TechMod.MODID);

    public static final RegistryObject<FluidType> MOLTEN_TIN_TYPE = FLUID_TYPES.register("molten_tin",
            () -> new FluidType(FluidType.Properties.create()
                    .density(3000)
                    .viscosity(6000)
                    .temperature(1200)
                    .lightLevel(12)
                    .sound(SoundActions.BUCKET_FILL, SoundEvents.BUCKET_FILL_LAVA)
                    .sound(SoundActions.BUCKET_EMPTY, SoundEvents.BUCKET_EMPTY_LAVA)) {
                @Override
                public void initializeClient(Consumer<IClientFluidTypeExtensions> consumer) {
                    consumer.accept(new IClientFluidTypeExtensions() {
                        private static final ResourceLocation STILL =
                                ResourceLocation.fromNamespaceAndPath(TechMod.MODID, "fluid/molten_tin_still");
                        private static final ResourceLocation FLOW =
                                ResourceLocation.fromNamespaceAndPath(TechMod.MODID, "fluid/molten_tin_flow");

                        @Override
                        public ResourceLocation getStillTexture() {
                            return STILL;
                        }

                        @Override
                        public ResourceLocation getFlowingTexture() {
                            return FLOW;
                        }
                    });
                }
            });

    public static final RegistryObject<ForgeFlowingFluid.Source> MOLTEN_TIN =
            FLUIDS.register("molten_tin", () -> new ForgeFlowingFluid.Source(moltentTinProperties()));
    public static final RegistryObject<ForgeFlowingFluid.Flowing> MOLTEN_TIN_FLOWING =
            FLUIDS.register("molten_tin_flowing", () -> new ForgeFlowingFluid.Flowing(moltentTinProperties()));

    private static ForgeFlowingFluid.Properties moltentTinProperties() {
        return new ForgeFlowingFluid.Properties(MOLTEN_TIN_TYPE, MOLTEN_TIN, MOLTEN_TIN_FLOWING)
                .bucket(ModItems.MOLTEN_TIN_BUCKET);
    }

    private ModFluids() {}
}
