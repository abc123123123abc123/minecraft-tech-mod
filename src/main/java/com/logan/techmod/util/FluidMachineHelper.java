package com.logan.techmod.util;

import com.logan.techmod.block.entity.CastingBasinBlockEntity;
import com.logan.techmod.block.entity.MelterBlockEntity;
import com.logan.techmod.registry.ModFluids;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.capability.IFluidHandler.FluidAction;

/** Shared fluid transfer helpers for crucible / casting basin. */
public final class FluidMachineHelper {
    private FluidMachineHelper() {}

    public static void transferFromMelter(MelterBlockEntity melter) {
        Level level = melter.getLevel();
        if (level == null || melter.getMetalTank().getFluid().isEmpty()) {
            return;
        }
        BlockPos origin = melter.getBlockPos();
        BlockPos below = origin.below();
        tryPour(melter.getMetalTank(), level, below);

        for (Direction direction : Direction.Plane.HORIZONTAL) {
            tryPour(melter.getMetalTank(), level, origin.relative(direction));
        }
    }

    private static void tryPour(FluidTankWrapper source, Level level, BlockPos targetPos) {
        BlockEntity target = level.getBlockEntity(targetPos);
        if (!(target instanceof CastingBasinBlockEntity basin)) {
            return;
        }
        moveFluid(source, basin.getMetalTank());
        basin.setChanged();
    }

    public static void moveFluid(IFluidHandler source, IFluidHandler dest) {
        FluidStack inSource = source.getFluidInTank(0);
        if (inSource.isEmpty() || !inSource.getFluid().isSame(ModFluids.MOLTEN_TIN.get())) {
            return;
        }
        int space = dest.getTankCapacity(0) - dest.getFluidInTank(0).getAmount();
        if (space <= 0) {
            return;
        }
        int amount = Math.min(space, inSource.getAmount());
        FluidStack simulated = source.drain(amount, FluidAction.SIMULATE);
        if (simulated.isEmpty()) {
            return;
        }
        int accepted = dest.fill(simulated, FluidAction.EXECUTE);
        if (accepted > 0) {
            source.drain(accepted, FluidAction.EXECUTE);
        }
    }

    public static boolean interactWithFluidTank(Player player, InteractionHand hand, Level level, BlockPos pos,
            IFluidHandler handler) {
        return net.minecraftforge.fluids.FluidUtil.interactWithFluidHandler(player, hand, level, pos, null);
    }
}
