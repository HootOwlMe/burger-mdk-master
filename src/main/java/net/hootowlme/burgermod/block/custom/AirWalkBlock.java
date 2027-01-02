//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package net.hootowlme.burgermod.block.custom;

import net.minecraft.core.BlockPos;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.ticks.TickPriority;


public class AirWalkBlock extends Block {

    public AirWalkBlock(BlockBehaviour.Properties pProperties) {
        super(pProperties);
    }

    @Override
    public void onPlace(BlockState pState, Level pLevel, BlockPos pPos, BlockState pOldState, boolean pIsMoving) {
        // Expiry is server-authoritative: scheduled block ticks only fire on the server,
        // and the removal packet from tick() is what clears the block on clients.
        // Scheduling on the client would never fire and would only mask the real expiry.
        if (!pLevel.isClientSide()) {
            pLevel.scheduleTick(pPos, this, 80, TickPriority.VERY_HIGH);
        }
    }


    @Override
    public void tick(BlockState pState, ServerLevel pLevel, BlockPos pPos, RandomSource pRandom) {
        // Block.tick() is only ever called on the server (note the ServerLevel parameter),
        // so this removal is the single source of truth: removeBlock() broadcasts the
        // change to clients, which is what makes the block disappear for them.
        pLevel.removeBlock(pPos, true);
    }

}
