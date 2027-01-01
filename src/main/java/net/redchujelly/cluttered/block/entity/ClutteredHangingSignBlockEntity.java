package net.redchujelly.cluttered.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.HangingSignBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.redchujelly.cluttered.setup.TileEntityRegistration;

/** A real hanging sign, so the game opens the hanging sign screen for it and uses the narrower text lines. */
public class ClutteredHangingSignBlockEntity extends HangingSignBlockEntity {
    public ClutteredHangingSignBlockEntity(BlockPos pPos, BlockState pBlockState) {
        super(pPos, pBlockState);
    }

    @Override
    public BlockEntityType<?> getType() {
        return TileEntityRegistration.CLUTTERED_HANGING_SIGN_BE.get();
    }

    /** The vanilla constructor passes vanilla's own type, which only accepts vanilla's blocks. */
    @Override
    public boolean isValidBlockState(BlockState pBlockState) {
        return this.getType().isValid(pBlockState);
    }
}
