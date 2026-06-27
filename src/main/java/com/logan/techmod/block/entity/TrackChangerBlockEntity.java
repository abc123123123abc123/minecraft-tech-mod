package com.logan.techmod.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class TrackChangerBlockEntity extends BlockEntity {
    private static final int MIN_TRACK = 0;
    private static final int MAX_TRACK = 1;
    private int selectedTrack = MIN_TRACK;

    public TrackChangerBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.TRACK_CHANGER.get(), pos, state);
    }

    public int getSelectedTrack() {
        return selectedTrack;
    }

    public void setSelectedTrack(int selectedTrack) {
        this.selectedTrack = Mth.clamp(selectedTrack, MIN_TRACK, MAX_TRACK);
        setChanged();
    }

    public int cycleTrack() {
        setSelectedTrack(selectedTrack >= MAX_TRACK ? MIN_TRACK : selectedTrack + 1);
        return selectedTrack;
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        tag.putInt("SelectedTrack", selectedTrack);
        super.saveAdditional(tag, registries);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        selectedTrack = Mth.clamp(tag.getInt("SelectedTrack"), MIN_TRACK, MAX_TRACK);
        super.loadAdditional(tag, registries);
    }
}
