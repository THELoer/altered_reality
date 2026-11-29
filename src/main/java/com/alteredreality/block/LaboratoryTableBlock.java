package com.alteredreality.block;
import net.minecraft.world.level.block.CraftingTableBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
/** Dedicated crafting station for the mod's abstract laboratory progression. */
public class LaboratoryTableBlock extends CraftingTableBlock {
 public LaboratoryTableBlock(){super(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_GRAY).strength(2.5F).sound(SoundType.WOOD));}
}
