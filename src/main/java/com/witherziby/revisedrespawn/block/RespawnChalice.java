package com.witherziby.revisedrespawn.block;

import com.witherziby.revisedrespawn.Config;
import com.witherziby.revisedrespawn.sound.ModSounds;
import com.witherziby.revisedrespawn.util.DimensionBlacklist;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class RespawnChalice extends Block {
    public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;
    private static final VoxelShape BASE = Block.box(5.0D, 0.0D, 5.0D, 11.0D, 1.0D, 11.0D);
    private static final VoxelShape HANDLE = Block.box(7.0D, 1.0D, 7.0D, 9.0D, 4.25D, 9.0D);
    private static final VoxelShape LOWER_HEAD = Block.box(5.0D, 4.25D, 5.0D, 11.0D, 6.75D, 11.0D);
    private static final VoxelShape UPPER_HEAD = Block.box(4.0D, 6.75D, 4.0D, 12.0D, 10.55D, 12.0D);

    private static final VoxelShape BODY = Shapes.or(BASE, HANDLE, LOWER_HEAD, UPPER_HEAD);

    public RespawnChalice(Properties pProperties) {
        super(pProperties);
        this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH));
    }

    public BlockState getStateForPlacement(BlockPlaceContext pContext) {
        return this.defaultBlockState().setValue(FACING, pContext.getHorizontalDirection().getClockWise());
    }

    public InteractionResult use(BlockState pState, Level pLevel, BlockPos pPos, Player pPlayer, InteractionHand pHand, BlockHitResult pHit) {

        if (DimensionBlacklist.isBlacklisted(pPlayer)) {
            if (!pLevel.isClientSide) {
                punish(pPlayer);
            }

            pLevel.playSeededSound(null, pPos.getX(), pPos.getY(), pPos.getZ(), ModSounds.CHALICE_BREAK.get(), SoundSource.BLOCKS, 1.0F, 2.0F, 0);

            return InteractionResult.sidedSuccess(pLevel.isClientSide);
        } else if (!pLevel.isClientSide && pHand == InteractionHand.MAIN_HAND) {
            ServerPlayer serverPlayer = (ServerPlayer) pPlayer;
            serverPlayer.setRespawnPosition(
                    pLevel.dimension(),
                    pPos,
                    0.0F,
                    false,
                    true);
        }

        pLevel.playSeededSound(null, pPos.getX(), pPos.getY(), pPos.getZ(), ModSounds.CHALICE_USE.get(), SoundSource.BLOCKS, 1.0F, 1.0F, 0);

        return InteractionResult.sidedSuccess(pLevel.isClientSide);
    }

    public VoxelShape getShape(BlockState pState, BlockGetter pLevel, BlockPos pPos, CollisionContext pContext) {
        return BODY;
    }

    @Override
    public BlockState rotate(BlockState pState, Rotation pRot) {
        return pState.setValue(FACING, pRot.rotate(pState.getValue(FACING)));
    }

    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> pBuilder) {
        pBuilder.add(FACING);
    }

    private void punish(Player pPlayer) {
        pPlayer.addEffect(new MobEffectInstance(MobEffects.POISON, 200, 1, false, false, true));
        pPlayer.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 200, 0, false, false, true));

        pPlayer.displayClientMessage(Component.literal("You cannot set your spawn point here!"), false);
    }

}
