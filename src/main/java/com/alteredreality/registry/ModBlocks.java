package com.alteredreality.registry;
import com.alteredreality.AlteredReality;
import com.alteredreality.block.PapaverCropBlock;
import com.alteredreality.block.LaboratoryTableBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
public final class ModBlocks {
 public static final DeferredRegister<Block> BLOCKS=DeferredRegister.create(ForgeRegistries.BLOCKS,AlteredReality.MOD_ID);
 public static final RegistryObject<Block> LABORATORY_TABLE=BLOCKS.register("laboratory_table",LaboratoryTableBlock::new);
 public static final RegistryObject<Block> PAPAVER_CROP=BLOCKS.register("papaver_crop",()->new PapaverCropBlock(BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).noCollission().randomTicks().instabreak().sound(SoundType.CROP)));
 private ModBlocks(){}
}
