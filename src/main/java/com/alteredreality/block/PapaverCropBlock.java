package com.alteredreality.block;
import com.alteredreality.registry.ModItems;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.CropBlock;
public class PapaverCropBlock extends CropBlock {
 public PapaverCropBlock(Properties properties){super(properties);}
 @Override protected ItemLike getBaseSeedId(){return ModItems.PAPAVER_SEEDS.get();}
}
