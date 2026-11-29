package com.alteredreality.block;
import com.alteredreality.registry.ModBlockEntities;
import com.alteredreality.world.LaboratoryBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Containers;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.CraftingTableBlock;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraftforge.network.NetworkHooks;
public class LaboratoryTableBlock extends CraftingTableBlock implements EntityBlock {
 public LaboratoryTableBlock(){super(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_GRAY).strength(2.5F).sound(SoundType.WOOD));}
 @Override public BlockEntity newBlockEntity(BlockPos pos,BlockState state){return new LaboratoryBlockEntity(pos,state);}
 @Override public InteractionResult use(BlockState state,Level level,BlockPos pos,Player player,InteractionHand hand,BlockHitResult hit){
  if(!level.isClientSide&&player instanceof ServerPlayer serverPlayer&&level.getBlockEntity(pos) instanceof LaboratoryBlockEntity laboratory)NetworkHooks.openScreen(serverPlayer,laboratory,pos);
  return InteractionResult.sidedSuccess(level.isClientSide);
 }
 @Override public void onRemove(BlockState state,Level level,BlockPos pos,BlockState newState,boolean moving){
  if(!state.is(newState.getBlock())&&level.getBlockEntity(pos) instanceof LaboratoryBlockEntity laboratory){Containers.dropContents(level,pos,laboratory);level.removeBlockEntity(pos);}
  super.onRemove(state,level,pos,newState,moving);
 }
 @SuppressWarnings("unchecked")
 @Override public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level,BlockState state,BlockEntityType<T> type){
  if(level.isClientSide||type!=ModBlockEntities.LABORATORY.get())return null;
  return (BlockEntityTicker<T>)(BlockEntityTicker<LaboratoryBlockEntity>)LaboratoryBlockEntity::tick;
 }
}
